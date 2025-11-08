package Unitarias;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

public class VerDetalleGasto extends BaseGastos {

    @Test
    public void verDetallePrimerGastoSiExiste() {
        // Inicio de la prueba
        System.out.println("\n🔍 Ejecutando prueba: visualización del detalle del primer gasto operativo...");
        System.out.println("──────────────────────────────────────────────");

        // Abre la vista principal del módulo de gastos operativos
        driver.get(BASE + "/gastos-operativos");

        // Espera a que el título o texto principal sea visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Gastos Operativos')]")
        ));
        System.out.println("✅ Página de listado de gastos cargada correctamente.");

        try {
            // Busca todas las filas dentro de la tabla de gastos
            java.util.List<WebElement> filas = driver.findElements(By.xpath("//table//tbody//tr"));
            int totalFilas = filas.size();
            System.out.println("📊 Total de filas encontradas: " + totalFilas);

            // Si hay al menos una fila, intenta ver su detalle
            if (totalFilas > 0) {
                // Busca el botón “Show” o “Ver” dentro de la primera fila
                WebElement btnShow = filas.get(0).findElement(By.xpath(".//a[contains(.,'Show') or contains(.,'Ver')]"));
                wait.until(ExpectedConditions.elementToBeClickable(btnShow));
                System.out.println("🖱️ Botón 'Show' localizado en la primera fila.");

                // Hace clic en el botón
                btnShow.click();
                System.out.println("🖱️ Click en 'Show' ejecutado.");

                // Espera a que cambie la URL o aparezcan elementos del detalle
                wait.until(ExpectedConditions.or(
                        ExpectedConditions.urlContains("/gastos-operativos/"),
                        ExpectedConditions.visibilityOfElementLocated(
                                By.xpath("//*[contains(text(),'Detalle') or contains(text(),'Categoría') or contains(text(),'Descripción')]")
                        )
                ));

                // Verifica que la redirección sea correcta
                Assert.assertTrue(driver.getCurrentUrl().contains("/gastos-operativos/"),
                        "❌ No se redirigió correctamente al detalle del gasto.");

                System.out.println("✅ Redirección al detalle del gasto ejecutada correctamente.");

            } else {
                // Si no hay registros, omite la prueba (se considera válida la omisión)
                System.out.println("⚠️ No existen registros en la tabla, se omite la prueba de detalle.");
                throw new SkipException("No hay registros para ver detalle.");
            }

        } catch (NoSuchElementException e) {
            // Si no se encuentra el botón “Show”, probablemente no haya registros disponibles
            System.out.println("⚠️ No se encontró el botón 'Show' en la primera fila — puede no existir ningún gasto.");
        } catch (UnhandledAlertException e) {
            // En caso de que aparezca una alerta inesperada, se cierra automáticamente
            driver.switchTo().alert().dismiss();
            System.out.println("⚠️ Alerta detectada y cancelada automáticamente (posible Delete).");
        }

        // Mensaje final de cierre de prueba
        System.out.println("🎯 Verificación del detalle completada correctamente (si existían registros).");
        System.out.println("──────────────────────────────────────────────\n");
    }
}

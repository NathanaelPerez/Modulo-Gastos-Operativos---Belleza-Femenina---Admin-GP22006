package Unitarias;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

public class VolverAlListadoDesdeDetalle extends BaseGastos {

    @Test
    public void volverAlListadoDesdeDetalle() {
        // Inicio de la prueba
        System.out.println("\n🔍 Ejecutando prueba: retorno al listado desde el detalle del gasto...");
        System.out.println("──────────────────────────────────────────────");

        // Entra al listado principal de gastos operativos
        driver.get(BASE + "/gastos-operativos");

        // Espera a que se cargue correctamente el listado
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Gastos Operativos')]")
        ));
        System.out.println("✅ Listado de gastos cargado correctamente.");

        // Obtiene todas las filas de la tabla
        java.util.List<WebElement> filas = driver.findElements(By.xpath("//table//tbody//tr"));

        // Verifica si hay registros en la tabla
        if (filas.size() > 0) {
            System.out.println("📋 Registros disponibles: " + filas.size());
            System.out.println("📌 Seleccionando el primer registro para ver su detalle...");

            // Localiza el botón “Show” o “Ver” de la primera fila
            WebElement btnShow = filas.get(0).findElement(By.xpath(".//a[contains(.,'Show') or contains(.,'Ver')]"));

            // Asegura que el botón sea visible antes de hacer clic
            wait.until(ExpectedConditions.elementToBeClickable(btnShow));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btnShow);

            // Clic en el botón “Show” del primer gasto
            btnShow.click();
            System.out.println("🖱️ Click en 'Show' ejecutado para el primer gasto.");

            // Espera a que se muestre la vista de detalle
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//a[contains(text(),'Back')]")
            ));
            System.out.println("✅ Vista de detalle cargada correctamente.");
            
            //Pausa de 2 segundos para mantener la vista del detalle abierta
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // Localiza el botón “Back” o “Volver” dentro del detalle
            WebElement btnBack = driver.findElement(By.xpath("//a[contains(text(),'Back')]"));

            // Clic en el botón para volver al listado
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btnBack);
            btnBack.click();
            System.out.println("🖱️ Click en 'Back' ejecutado.");

            // Espera hasta que redirija nuevamente al listado principal
            wait.until(ExpectedConditions.urlContains("/gastos-operativos"));
            Assert.assertTrue(driver.getCurrentUrl().contains("/gastos-operativos"),
                    "❌ No se redirigió correctamente al listado de gastos tras presionar Back.");

            System.out.println("✅ Redirección al listado de gastos operativos exitosa.");

        } else {
            // Si no hay registros, omite la prueba y deja constancia en consola
            System.out.println("⚠️ No existen registros de gastos, se omite la prueba del botón Back.");
            throw new SkipException("No hay registros para probar el botón Back.");
        }

        // Fin de la prueba
        System.out.println("🎯 Prueba de retorno al listado completada correctamente.");
        System.out.println("──────────────────────────────────────────────\n");
    }
}

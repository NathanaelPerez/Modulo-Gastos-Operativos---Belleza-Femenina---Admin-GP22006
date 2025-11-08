package Unitarias;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

public class AbrirFormularioEdicion extends BaseGastos {

    @Test
    public void abrirFormularioEdicionPrimerGasto() {
        // Inicio de la prueba
        System.out.println("\n🔍 Ejecutando prueba: apertura del formulario de edición del primer gasto operativo...");
        System.out.println("──────────────────────────────────────────────");

        // Abre la página principal del módulo de gastos
        driver.get(BASE + "/gastos-operativos");

        // Espera a que la tabla o el texto principal esté visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Gastos Operativos')]")
        ));
        System.out.println("✅ Página de listado de gastos cargada correctamente.");

        // Busca todas las filas del listado
        java.util.List<WebElement> filas = driver.findElements(By.xpath("//table//tbody//tr"));
        int totalFilas = filas.size();
        System.out.println("📊 Total de filas encontradas: " + totalFilas);

        // Verifica si hay al menos un registro disponible
        if (totalFilas > 0) {
            System.out.println("📌 Seleccionando la primera fila para editar...");

            // Busca el botón “Edit” o “Editar” dentro de la primera fila
            WebElement btnEdit = filas.get(0).findElement(By.xpath(".//a[contains(.,'Edit') or contains(.,'Editar')]"));

            // Verifica que el botón esté visible
            Assert.assertTrue(btnEdit.isDisplayed(), "❌ No se encontró el botón 'Edit' en la primera fila.");
            System.out.println("🖱️ Botón 'Edit' localizado correctamente en la primera fila.");

            // Hace scroll hasta el botón por si no está a la vista
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btnEdit);

            // Realiza clic en el botón de edición
            btnEdit.click();
            System.out.println("🖱️ Click en 'Edit' ejecutado para el primer gasto.");

            // Espera a que se cargue el formulario de edición
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("/edit"),
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//form[@method='POST']"))
            ));
            System.out.println("✅ Formulario de edición cargado correctamente.");

            // Localiza los campos principales del formulario
            WebElement categoria = driver.findElement(By.name("categoria"));
            WebElement descripcion = driver.findElement(By.name("descripcion"));
            WebElement monto = driver.findElement(By.name("monto"));
            WebElement metodoPago = driver.findElement(By.name("metodoPago"));
            WebElement observaciones = driver.findElement(By.name("observaciones"));

            // Verifica que todos los campos estén visibles
            Assert.assertTrue(categoria.isDisplayed(), "❌ Campo categoría no visible.");
            Assert.assertTrue(descripcion.isDisplayed(), "❌ Campo descripción no visible.");
            Assert.assertTrue(monto.isDisplayed(), "❌ Campo monto no visible.");
            Assert.assertTrue(metodoPago.isDisplayed(), "❌ Campo método de pago no visible.");
            Assert.assertTrue(observaciones.isDisplayed(), "❌ Campo observaciones no visible.");

            System.out.println("✅ Todos los campos visibles en el formulario de edición.");

            // Pausa breve para visualizar el formulario cargado
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        } else {
            // Si no hay registros, omite la prueba
            System.out.println("⚠️ No existen registros de gastos para editar. Prueba omitida.");
            throw new SkipException("No hay registros para probar la edición.");
        }

        // Fin de la prueba
        System.out.println("🎯 Verificación de apertura del formulario de edición completada correctamente.");
        System.out.println("──────────────────────────────────────────────\n");
    }
}

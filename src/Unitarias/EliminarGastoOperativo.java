package Unitarias;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

public class EliminarGastoOperativo extends BaseGastos {

    @Test
    public void eliminarPrimerGastoOperativo() throws InterruptedException {
        // Inicio de la prueba
        System.out.println("\n🔍 Ejecutando prueba: eliminación del primer gasto operativo...");
        System.out.println("──────────────────────────────────────────────");

        // Abre la página principal del listado de gastos
        driver.get(BASE + "/gastos-operativos");

        // Espera a que el listado esté visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Gastos Operativos')]")
        ));
        System.out.println("✅ Página de listado de gastos cargada correctamente.");

        // Obtiene todas las filas de la tabla
        java.util.List<WebElement> filas = driver.findElements(By.xpath("//table//tbody//tr"));
        int totalFilasAntes = filas.size();
        System.out.println("📊 Total de registros antes de eliminar: " + totalFilasAntes);

        // Verifica si hay al menos un registro
        if (totalFilasAntes > 0) {
            // Toma la primera fila del listado
            WebElement primeraFila = filas.get(0);
            String descripcionGasto = "";

            // Intenta obtener el texto descriptivo del gasto
            try {
                descripcionGasto = primeraFila.findElement(By.xpath(".//td[3]")).getText().trim();
            } catch (Exception e) {
                descripcionGasto = "(sin descripción visible)";
            }

            System.out.println("🧾 Gasto seleccionado para eliminar: " + descripcionGasto);

            // Busca el botón Delete (generalmente con clase btn-danger)
            WebElement btnDelete = primeraFila.findElement(By.xpath(".//button[contains(@class,'btn-danger')]"));

            // Verifica que el botón esté visible
            Assert.assertTrue(btnDelete.isDisplayed(), "❌ No se encontró el botón 'Delete' en la primera fila.");
            System.out.println("🖱️ Botón 'Delete' localizado correctamente.");

            // Realiza clic en el botón eliminar
            btnDelete.click();
            System.out.println("🖱️ Click en 'Delete' ejecutado.");

            // Si el sistema muestra una alerta nativa, la acepta automáticamente
            try {
                Alert alerta = wait.until(ExpectedConditions.alertIsPresent());
                System.out.println("⚠️ Alerta detectada: " + alerta.getText());
                alerta.accept();
                System.out.println("✅ Confirmación de eliminación aceptada.");
            } catch (TimeoutException e) {
                // Si no aparece alerta, asume que el sistema maneja confirmaciones inline
                System.out.println("⚠️ No apareció una alerta nativa, probablemente se manejó con confirm() inline.");
            }

            // Espera breve para permitir la actualización
            Thread.sleep(2500);

            // Refresca la página y espera que cargue de nuevo
            driver.navigate().refresh();
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(text(),'Gastos Operativos')]")
            ));

            // Obtiene nuevamente las filas del listado
            java.util.List<WebElement> filasDespues = driver.findElements(By.xpath("//table//tbody//tr"));
            int totalFilasDespues = filasDespues.size();

            System.out.println("📉 Total de registros después de eliminar: " + totalFilasDespues);

            // Verifica que el número de registros haya disminuido
            Assert.assertTrue(totalFilasDespues < totalFilasAntes,
                    "❌ El número de registros no disminuyó tras la eliminación.");

            System.out.println("✅ Registro eliminado correctamente. " +
                    "Filas antes: " + totalFilasAntes + " → después: " + totalFilasDespues);

        } else {
            // Si no hay registros, omite la prueba
            System.out.println("⚠️ No hay registros de gastos para eliminar. Prueba omitida.");
            throw new SkipException("No hay registros para probar la eliminación.");
        }

        // Fin de la prueba
        System.out.println("🎯 Prueba de eliminación de gasto operativo completada correctamente.");
        System.out.println("──────────────────────────────────────────────\n");
    }
}

package Unitarias;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

public class EditarYActualizarGasto extends BaseGastos {

    @Test(priority = 12)
    public void editarYActualizarPrimerGasto() throws InterruptedException {
        // Inicio de la prueba
        System.out.println("\n🔍 Ejecutando prueba: edición y actualización del primer gasto operativo...");
        System.out.println("──────────────────────────────────────────────");

        // Abre la página principal del módulo de gastos
        driver.get(BASE + "/gastos-operativos");

        // Espera a que el listado esté visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Gastos Operativos')]")
        ));
        System.out.println("✅ Página de listado de gastos cargada correctamente.");

        // Obtiene todas las filas de la tabla
        java.util.List<WebElement> filas = driver.findElements(By.xpath("//table//tbody//tr"));
        int totalFilas = filas.size();
        System.out.println("📊 Total de filas encontradas: " + totalFilas);

        // Verifica si existen registros para editar
        if (totalFilas > 0) {
            // Toma la primera fila para editar
            WebElement primeraFila = filas.get(0);
            String descripcionOriginal = "";

            // Intenta obtener la descripción actual del gasto
            try {
                descripcionOriginal = primeraFila.findElement(By.xpath(".//td[3]")).getText().trim();
            } catch (Exception e) {
                descripcionOriginal = "(sin descripción visible)";
            }

            System.out.println("🧾 Gasto seleccionado para edición: " + descripcionOriginal);

            // Busca el botón "Edit" o "Editar" dentro de la primera fila
            WebElement btnEdit = primeraFila.findElement(By.xpath(".//a[contains(.,'Edit') or contains(.,'Editar')]"));

            // Verifica que el botón esté visible
            Assert.assertTrue(btnEdit.isDisplayed(), "❌ No se encontró el botón 'Edit' en la primera fila.");
            System.out.println("🖱️ Botón 'Edit' localizado correctamente.");

            // Hace scroll hasta el botón por si no está visible
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btnEdit);
            Thread.sleep(500);

            // Realiza clic en el botón de edición
            btnEdit.click();
            System.out.println("🖱️ Click en 'Edit' ejecutado.");

            // Espera a que se cargue el formulario de edición
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("/edit"),
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//form[@method='POST']"))
            ));
            System.out.println("✅ Formulario de edición cargado correctamente.");

            // Localiza los campos principales del formulario
            WebElement descripcion = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("descripcion")));
            WebElement monto = driver.findElement(By.name("monto"));
            WebElement observaciones = driver.findElement(By.name("observaciones"));

            // Guarda los valores antes de editar
            String descAntes = descripcion.getAttribute("value");
            String montoAntes = monto.getAttribute("value");
            String obsAntes = observaciones.getAttribute("value");

            System.out.println("🧩 Valores antes de editar:");
            System.out.println("   Descripción: " + descAntes);
            System.out.println("   Monto: " + montoAntes);
            System.out.println("   Observaciones: " + obsAntes);

            // Modifica los campos con nuevos valores
            descripcion.clear();
            descripcion.sendKeys(descAntes + " (actualizado)");
            monto.clear();
            monto.sendKeys("199.99");
            observaciones.clear();
            observaciones.sendKeys("Actualizado automáticamente el " + java.time.LocalDate.now());

            System.out.println("✏️ Campos modificados:");
            System.out.println("   Descripción: " + descAntes + " → " + descAntes + " (actualizado)");
            System.out.println("   Monto: " + montoAntes + " → 199.99");
            System.out.println("   Observaciones: " + obsAntes + " → Actualizado automáticamente el " + java.time.LocalDate.now());

            // Hace clic en el botón de guardar cambios
            WebElement btnSubmit = driver.findElement(By.xpath("//button[@type='submit' and (contains(.,'Submit') or contains(.,'Update'))]"));
            btnSubmit.click();
            System.out.println("🖱️ Click en 'Submit/Update' ejecutado.");

            // Espera a que redirija nuevamente al listado principal
            wait.until(ExpectedConditions.urlContains("/gastos-operativos"));
            System.out.println("🔁 Redirección al listado detectada tras actualizar el gasto.");

            // Verifica que los cambios aparezcan reflejados en la tabla
            boolean actualizado = driver.getPageSource().contains(descAntes + " (actualizado)")
                    || driver.getPageSource().contains("199.99");

            Assert.assertTrue(actualizado, "❌ No se reflejó la actualización del gasto en el listado.");
            System.out.println("✅ Gasto operativo actualizado y visible en el listado correctamente.");

            // Pausa corta para observar los resultados en pantalla
            Thread.sleep(2000);

        } else {
            // Si no hay registros, se omite la prueba
            System.out.println("⚠️ No existen registros de gastos para editar. Prueba omitida.");
            throw new SkipException("No hay registros para probar la edición y actualización.");
        }

        // Fin de la prueba
        System.out.println("🎯 Prueba de edición y actualización completada correctamente.");
        System.out.println("──────────────────────────────────────────────\n");
    }
}

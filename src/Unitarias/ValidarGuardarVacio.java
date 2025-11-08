package Unitarias;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ValidarGuardarVacio extends BaseGastos {

    @Test
    public void validarGuardarGastoVacio() {
        // Inicio de la prueba
        System.out.println("\n🔍 Ejecutando prueba: validación de formulario vacío en gastos operativos...");
        System.out.println("──────────────────────────────────────────────");

        // Abre directamente el formulario para crear un gasto
        driver.get(BASE + "/gastos-operativos/create");

        // Espera que el formulario esté visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//form[@method='POST']")
        ));
        System.out.println("✅ Formulario de creación cargado correctamente.");

        // Busca el botón de guardar (submit)
        WebElement btnSubmit = driver.findElement(By.xpath("//button[@type='submit' and contains(.,'Submit')]"));

        // Da clic sin llenar ningún campo
        btnSubmit.click();
        System.out.println("🖱️ Click en 'Submit' sin llenar campos ejecutado.");

        // Pausa corta para dejar que se procese la acción
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Verifica que la página no haya redirigido (es decir, que el backend validó bien)
        Assert.assertTrue(driver.getCurrentUrl().contains("/gastos-operativos/create"),
                "❌ El formulario permitió guardar con campos vacíos (redirección inesperada).");

        // Mensaje final de éxito
        System.out.println("✅ El formulario no permitió guardar sin completar los campos obligatorios.");
        System.out.println("──────────────────────────────────────────────\n");
    }
}

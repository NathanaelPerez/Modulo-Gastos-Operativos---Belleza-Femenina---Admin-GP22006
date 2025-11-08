package Unitarias;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AbrirFormulario extends BaseGastos {

    @Test
    public void abrirFormularioCrearGasto() {
        System.out.println("🔍 Ejecutando prueba: abrir formulario de creación de gasto operativo...");

        // Ir a la página principal del módulo
        driver.get(BASE + "/gastos-operativos");

        //Esperar el botón “Create New”
        WebElement btnNuevo = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(.,'Create New')]")
        ));

        //Clic en el botón
        btnNuevo.click();
        System.out.println("🖱️ Click en 'Create New' ejecutado");

        // Esperar redirección al formulario
        wait.until(ExpectedConditions.urlContains("/gastos-operativos/create"));

        // Validar la URL actual
        Assert.assertTrue(driver.getCurrentUrl().contains("/gastos-operativos/create"),
                "❌ No redirigió correctamente al formulario de creación de gasto.");

        System.out.println("✅ Redirección al formulario de creación exitosa.");
    }
}

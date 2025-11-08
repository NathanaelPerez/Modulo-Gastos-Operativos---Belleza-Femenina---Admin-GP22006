package Unitarias;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class loginYIrAGastosOperativos extends BaseGastos {

    @Test
    public void loginYIrAGastosOperativos2() {
        // ✅ Asume que el login ya fue hecho en BaseGastos.setUp()
        System.out.println("🔍 Ejecutando prueba: acceso al módulo Gastos Operativos...");

        // Ir al módulo de Gastos Operativos
        driver.get(BASE + "/gastos-operativos");

        // Esperar que cargue el título o encabezado de la página
        WebElement titulo = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//*[contains(text(),'Gastos Operativos')]")
        ));

        // Validar la carga de la página
        Assert.assertTrue(titulo.isDisplayed(), "❌ No se cargó correctamente el módulo de Gastos Operativos.");
        Assert.assertTrue(driver.getCurrentUrl().contains("/gastos-operativos"),
                "❌ La URL no corresponde al módulo de gastos.");

        System.out.println("✅ Página de Gastos Operativos cargada correctamente.");
    }
}

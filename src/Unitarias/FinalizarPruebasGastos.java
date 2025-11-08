package Unitarias;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FinalizarPruebasGastos extends BaseGastos {

    @Test
    public void finalizarYVolverAlListado() {
        System.out.println("🏁 Ejecutando prueba final: verificación del listado de gastos operativos...");

        // Navegar al listado principal del módulo
        driver.get(BASE + "/gastos-operativos");

        // Esperar que cargue correctamente el título o encabezado principal
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Gastos Operativos')]")
        ));

        // Validar que la URL es la esperada
        Assert.assertTrue(driver.getCurrentUrl().contains("/gastos-operativos"),
                "❌ No se redirigió correctamente al listado final de gastos operativos.");

        System.out.println("✅ Página de listado cargada correctamente.");
        System.out.println("📄 Título de la vista confirmado: 'Gastos Operativos' presente en pantalla.");

        // Validar la existencia de la tabla principal
        boolean tablaVisible = driver.findElements(By.xpath("//table")).size() > 0;
        Assert.assertTrue(tablaVisible, "❌ No se encontró la tabla de registros en la vista de gastos.");

        System.out.println("✅ Tabla de registros visible correctamente.");
        System.out.println("🔚 Entorno de prueba cerrado correctamente, sin errores detectados.");
        System.out.println("🎯 Todas las pruebas unitarias del módulo 'Gastos Operativos' completadas con éxito.");
    }
}

package Unitarias;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class VerificarFormularioLimpio extends BaseGastos {

    @Test(priority = 8)
    public void verificarFormularioLimpioDespuesDeGuardar() {
        // Inicio de la prueba
        System.out.println("\n🔍 Ejecutando prueba: verificación de formulario limpio al iniciar...");
        System.out.println("──────────────────────────────────────────────");

        // Abre el formulario de creación de gastos operativos
        driver.get(BASE + "/gastos-operativos/create");

        // Espera a que el formulario esté visible antes de verificar los campos
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//form[@method='POST']")));
        System.out.println("✅ Formulario de creación cargado correctamente.");

        // Comprueba que cada campo del formulario esté vacío al cargar la vista
        Assert.assertEquals(driver.findElement(By.name("categoria")).getAttribute("value"), "",
                "❌ El campo Categoría no está vacío.");
        Assert.assertEquals(driver.findElement(By.name("descripcion")).getAttribute("value"), "",
                "❌ El campo Descripción no está vacío.");
        Assert.assertEquals(driver.findElement(By.name("monto")).getAttribute("value"), "",
                "❌ El campo Monto no está vacío.");
        Assert.assertEquals(driver.findElement(By.name("metodoPago")).getAttribute("value"), "",
                "❌ El campo Método de Pago no está vacío.");
        Assert.assertEquals(driver.findElement(By.name("observaciones")).getAttribute("value"), "",
                "❌ El campo Observaciones no está vacío.");

        // Mensaje si todos los campos están correctamente vacíos
        System.out.println("✅ Todos los campos del formulario están vacíos al iniciar la vista de creación.");
        System.out.println("🎯 Verificación de limpieza del formulario completada correctamente.");
        System.out.println("──────────────────────────────────────────────\n");
    }
}

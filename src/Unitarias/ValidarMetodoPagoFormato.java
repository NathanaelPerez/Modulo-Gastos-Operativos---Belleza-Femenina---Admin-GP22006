package Unitarias;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ValidarMetodoPagoFormato extends BaseGastos {

    @Test
    public void validarMetodoPagoFormato() throws InterruptedException {
        // Inicio de la prueba
        System.out.println("\n🔍 Ejecutando prueba: validación de formato del campo 'Método de Pago'...");
        System.out.println("──────────────────────────────────────────────");

        // Abre el formulario de creación de gastos operativos
        driver.get(BASE + "/gastos-operativos/create");

        // Espera que el formulario esté disponible antes de continuar
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//form[@method='POST']")));
        System.out.println("✅ Formulario cargado correctamente.");

        // Coloca la fecha actual en el campo correspondiente
        String fechaActual = java.time.LocalDate.now().toString();
        WebElement fecha = driver.findElement(By.name("fecha"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1];", fecha, fechaActual);

        // Llena los demás campos con datos válidos
        driver.findElement(By.name("categoria")).sendKeys("Validación texto");
        driver.findElement(By.name("descripcion")).sendKeys("Método de pago inválido");
        driver.findElement(By.name("monto")).sendKeys("100.00");
        new Select(driver.findElement(By.name("idEmpleado"))).selectByIndex(1);
        driver.findElement(By.name("observaciones")).sendKeys("Texto de prueba");

        // Lista de métodos de pago inválidos que se probarán
        String[] metodosInvalidos = {"12345", "@@!!", "efec12"};

        // Recorre cada valor inválido y valida que no sea aceptado
        for (String metodo : metodosInvalidos) {
            System.out.println("\n🧪 Probando método de pago inválido: " + metodo);

            // Limpia el campo y escribe el valor de prueba
            WebElement metodoPago = driver.findElement(By.name("metodoPago"));
            metodoPago.clear();
            metodoPago.sendKeys(metodo);

            // Intenta guardar el formulario con el valor inválido
            driver.findElement(By.xpath("//button[@type='submit' and contains(.,'Submit')]")).click();
            Thread.sleep(1000);

            // Comprueba que siga en la misma página (lo que indica validación correcta)
            Assert.assertTrue(driver.getCurrentUrl().contains("/gastos-operativos/create"),
                    "❌ El formulario permitió guardar con método de pago inválido: " + metodo);

            System.out.println("✅ Validación correcta: el método de pago '" + metodo + "' fue rechazado.");
        }

        // Mensaje final cuando termina la validación
        System.out.println("\n🎯 Validación de formato del campo 'Método de Pago' completada correctamente.");
        System.out.println("──────────────────────────────────────────────\n");
    }
}

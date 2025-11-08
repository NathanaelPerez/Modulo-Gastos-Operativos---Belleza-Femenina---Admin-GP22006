package Unitarias;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ValidarCamposRequeridos extends BaseGastos {

    @Test
    public void validarCamposRequeridosIndividuales() throws InterruptedException {
        // Inicio de la prueba
        System.out.println("\n🔍 Ejecutando prueba: validación de campos obligatorios individuales...");
        System.out.println("──────────────────────────────────────────────");

        // Lista de campos que se validarán uno por uno dejando vacío cada uno
        String[] campos = {"categoria", "descripcion", "monto", "metodoPago", "idEmpleado", "observaciones"};

        // Recorre cada campo y realiza la validación
        for (String campo : campos) {
            // Abre el formulario de creación de gastos operativos
            driver.get(BASE + "/gastos-operativos/create");

            // Espera que el formulario esté visible
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//form[@method='POST']")));

            System.out.println("\n🧪 Probando envío con campo vacío: " + campo);

            // Coloca la fecha actual de forma automática
            String fechaActual = java.time.LocalDate.now().toString();
            WebElement fecha = driver.findElement(By.name("fecha"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1];", fecha, fechaActual);

            // Completa todos los campos excepto el que se está validando
            if (!campo.equals("categoria")) driver.findElement(By.name("categoria")).sendKeys("PruebaCampo");
            if (!campo.equals("descripcion")) driver.findElement(By.name("descripcion")).sendKeys("Validación de campo vacío");
            if (!campo.equals("monto")) driver.findElement(By.name("monto")).sendKeys("50.00");
            if (!campo.equals("metodoPago")) driver.findElement(By.name("metodoPago")).sendKeys("Efectivo");
            if (!campo.equals("idEmpleado")) new Select(driver.findElement(By.name("idEmpleado"))).selectByIndex(1);
            if (!campo.equals("observaciones")) driver.findElement(By.name("observaciones")).sendKeys("Observación de prueba");

            // Da clic en el botón de enviar sin llenar el campo que se está probando
            WebElement btnSubmit = driver.findElement(By.xpath("//button[@type='submit' and contains(.,'Submit')]"));
            btnSubmit.click();
            Thread.sleep(1000);

            // Verifica que no haya redirigido (significa que el campo vacío fue validado)
            Assert.assertTrue(driver.getCurrentUrl().contains("/gastos-operativos/create"),
                    "❌ El formulario permitió guardar con el campo vacío: " + campo);

            System.out.println("✅ Validación correcta: el campo '" + campo + "' es obligatorio.");
        }

        // Mensaje final cuando todos los campos fueron verificados
        System.out.println("\n🎯 Todos los campos obligatorios fueron verificados correctamente.");
        System.out.println("──────────────────────────────────────────────\n");
    }
}

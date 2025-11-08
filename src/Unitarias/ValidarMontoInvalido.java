package Unitarias;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ValidarMontoInvalido extends BaseGastos {

    @Test
    public void validarMontoNegativoOCero() throws InterruptedException {
        // Inicio de la prueba
        System.out.println("\n🔍 Ejecutando prueba: validación de montos negativos o cero...");
        System.out.println("──────────────────────────────────────────────");

        // Abre el formulario de gastos operativos
        driver.get(BASE + "/gastos-operativos/create");

        // Espera que el formulario esté disponible
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//form[@method='POST']")));
        System.out.println("✅ Formulario cargado correctamente.");

        // Asigna la fecha actual al campo correspondiente
        String fechaActual = java.time.LocalDate.now().toString();
        WebElement fecha = driver.findElement(By.name("fecha"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1];", fecha, fechaActual);

        // Llena los demás campos con datos válidos
        driver.findElement(By.name("categoria")).sendKeys("Montos");
        driver.findElement(By.name("descripcion")).sendKeys("Prueba de monto inválido");
        driver.findElement(By.name("metodoPago")).sendKeys("Tarjeta");

        // Selecciona el primer empleado disponible
        new Select(driver.findElement(By.name("idEmpleado"))).selectByIndex(1);

        driver.findElement(By.name("observaciones")).sendKeys("Monto no permitido");

        // Lista de montos inválidos que se van a probar
        String[] montosInvalidos = {"-10", "0"};

        // Recorre cada monto inválido y verifica la validación
        for (String montoInvalido : montosInvalidos) {
            System.out.println("\n🧪 Probando monto inválido: " + montoInvalido);

            // Limpia el campo monto y coloca el valor de prueba
            WebElement monto = driver.findElement(By.name("monto"));
            monto.clear();
            monto.sendKeys(montoInvalido);

            // Envía el formulario con el monto inválido
            driver.findElement(By.xpath("//button[@type='submit' and contains(.,'Submit')]")).click();
            Thread.sleep(1000);

            // Comprueba que no se haya redirigido (es decir, el sistema rechazó el valor)
            Assert.assertTrue(driver.getCurrentUrl().contains("/gastos-operativos/create"),
                    "❌ El formulario permitió guardar con monto inválido: " + montoInvalido);

            System.out.println("✅ Validación correcta: el monto '" + montoInvalido + "' fue rechazado.");
        }

        // Mensaje final de cierre
        System.out.println("\n🎯 Validación de montos negativos o cero completada correctamente.");
        System.out.println("──────────────────────────────────────────────\n");
    }
}

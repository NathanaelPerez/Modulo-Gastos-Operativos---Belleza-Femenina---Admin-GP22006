package Unitarias;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class CrearNuevoGasto extends BaseGastos {

    @Test
    public void crearNuevoGastoOperativo() {
        // Inicio de la prueba
        System.out.println("\n🔍 Ejecutando prueba: creación de nuevo gasto operativo...");
        System.out.println("──────────────────────────────────────────────");

        // 1️⃣ Entra al formulario de creación de gastos operativos
        driver.get(BASE + "/gastos-operativos/create");

        // Espera a que el formulario esté visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//form[@method='POST']")
        ));
        System.out.println("✅ Formulario de creación cargado correctamente.");

        // 2️⃣ Coloca la fecha actual (de forma automática)
        String fechaActual = java.time.LocalDate.now().toString();
        WebElement fecha = driver.findElement(By.name("fecha"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1];", fecha, fechaActual);
        System.out.println("📅 Fecha actual usada en el formulario: " + fechaActual);

        // 3️⃣ Completa los demás campos requeridos
        driver.findElement(By.name("categoria")).sendKeys("Mantenimiento");
        driver.findElement(By.name("descripcion")).sendKeys("Compra de herramientas básicas");
        driver.findElement(By.name("monto")).sendKeys("125.50");
        driver.findElement(By.name("metodoPago")).sendKeys("Efectivo");

        // Selecciona el primer empleado disponible en el combo
        Select empleado = new Select(driver.findElement(By.name("idEmpleado")));
        empleado.selectByIndex(1);

        // Campo de observaciones
        driver.findElement(By.name("observaciones")).sendKeys("Gasto generado por mantenimiento general.");

        System.out.println("🧾 Todos los campos del formulario completados correctamente.");

        // 4️⃣ Envía el formulario
        WebElement btnSubmit = driver.findElement(By.xpath("//button[@type='submit' and contains(.,'Submit')]"));
        btnSubmit.click();
        System.out.println("🖱️ Click en 'Submit' ejecutado.");

        // 5️⃣ Espera a que redirija al listado principal
        wait.until(ExpectedConditions.urlContains("/gastos-operativos"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Gastos Operativos')]")
        ));
        System.out.println("📋 Redirección al listado de gastos operativos completada.");

        // 6️⃣ Obtiene el número de registros antes del refresh
        int filasAntes = driver.findElements(By.cssSelector("table tbody tr")).size();

        // Espera a que aparezca el nuevo registro o cambie el número de filas
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(d -> {
            d.navigate().refresh();
            try {
                new WebDriverWait(d, Duration.ofSeconds(3))
                        .until(ExpectedConditions.visibilityOfElementLocated(
                                By.xpath("//*[contains(text(),'Gastos Operativos')]")
                        ));
            } catch (Exception ignored) {}
            int filasDespues = d.findElements(By.cssSelector("table tbody tr")).size();
            String html = d.getPageSource().toLowerCase();
            boolean textoClave = html.contains("mantenimiento") || html.contains("herramientas") || html.contains("125.50");
            return filasDespues > filasAntes || textoClave;
        });

        // 7️⃣ Valida que el nuevo gasto aparezca en el listado
        String contenido = driver.getPageSource().toLowerCase();
        boolean registroVisible = contenido.contains("mantenimiento")
                || contenido.contains("herramientas")
                || contenido.contains("125.50")
                || driver.findElements(By.cssSelector("table tbody tr")).size() > filasAntes;

        Assert.assertTrue(registroVisible, "❌ El nuevo gasto no aparece en el listado después del guardado.");
        System.out.println("✅ Gasto operativo creado y visible en el listado correctamente.");
        System.out.println("──────────────────────────────────────────────\n");
    }
}

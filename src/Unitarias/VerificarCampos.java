package Unitarias;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class VerificarCampos extends BaseGastos {

    @Test
    public void verificarCamposYPropiedadesFormularioGasto() {
        System.out.println("🔍 Ejecutando prueba: verificación de campos y propiedades del formulario...");

        // Ir directamente al formulario
        driver.get(BASE + "/gastos-operativos/create");

        // Esperar que el formulario esté presente
        WebElement form = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//form[@method='POST']")
        ));
        Assert.assertTrue(form.isDisplayed(), "❌ El formulario no está visible.");
        System.out.println("✅ Formulario cargado correctamente.");

        //  Campo Fecha
        WebElement fecha = driver.findElement(By.name("fecha"));
        Assert.assertTrue(fecha.isDisplayed(), "❌ Campo Fecha no visible.");
        Assert.assertEquals(fecha.getAttribute("type"), "date");
        System.out.println("✔️ Campo Fecha verificado correctamente.");

        //  Campo Categoría
        WebElement categoria = driver.findElement(By.name("categoria"));
        Assert.assertTrue(categoria.isDisplayed(), "❌ Campo Categoría no visible.");
        Assert.assertEquals(categoria.getAttribute("type"), "text");
        Assert.assertEquals(categoria.getAttribute("placeholder"), "Categoria");
        System.out.println("✔️ Campo Categoría verificado correctamente.");

        //  Campo Descripción
        WebElement descripcion = driver.findElement(By.name("descripcion"));
        Assert.assertTrue(descripcion.isDisplayed(), "❌ Campo Descripción no visible.");
        Assert.assertEquals(descripcion.getAttribute("type"), "text");
        Assert.assertEquals(descripcion.getAttribute("placeholder"), "Descripcion");
        System.out.println("✔️ Campo Descripción verificado correctamente.");

        // Campo Monto
        WebElement monto = driver.findElement(By.name("monto"));
        Assert.assertTrue(monto.isDisplayed(), "❌ Campo Monto no visible.");
        Assert.assertEquals(monto.getAttribute("type"), "number");
        Assert.assertEquals(monto.getAttribute("step"), "0.01");
        Assert.assertEquals(monto.getAttribute("placeholder"), "Monto");
        System.out.println("✔️ Campo Monto verificado correctamente.");

        //  Campo Método de Pago
        WebElement metodoPago = driver.findElement(By.name("metodoPago"));
        Assert.assertTrue(metodoPago.isDisplayed(), "❌ Campo Método de Pago no visible.");
        Assert.assertEquals(metodoPago.getAttribute("type"), "text");
        Assert.assertEquals(metodoPago.getAttribute("placeholder"), "Metodo Pago");
        System.out.println("✔️ Campo Método de Pago verificado correctamente.");

        //  Campo Empleado Responsable
        WebElement empleado = driver.findElement(By.name("idEmpleado"));
        Assert.assertTrue(empleado.isDisplayed(), "❌ Campo Empleado Responsable no visible.");
        Assert.assertEquals(empleado.getTagName(), "select");
        System.out.println("✔️ Campo Empleado Responsable verificado correctamente.");

        // Campo Observaciones
        WebElement observaciones = driver.findElement(By.name("observaciones"));
        Assert.assertTrue(observaciones.isDisplayed(), "❌ Campo Observaciones no visible.");
        Assert.assertEquals(observaciones.getAttribute("type"), "text");
        Assert.assertEquals(observaciones.getAttribute("placeholder"), "Observaciones");
        System.out.println("✔️ Campo Observaciones verificado correctamente.");

        // Botón Submit
        WebElement btnSubmit = driver.findElement(By.xpath("//button[@type='submit' and contains(.,'Submit')]"));
        Assert.assertTrue(btnSubmit.isDisplayed(), "❌ Botón Submit no visible.");
        Assert.assertTrue(btnSubmit.getText().trim().equalsIgnoreCase("Submit"),
                "❌ Texto del botón incorrecto.");
        System.out.println("✔️ Botón Submit verificado correctamente.");

        System.out.println("✅ Todos los campos y propiedades del formulario fueron verificados exitosamente.");
    }
}

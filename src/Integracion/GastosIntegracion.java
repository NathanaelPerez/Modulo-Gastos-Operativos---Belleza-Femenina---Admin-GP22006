package Integracion;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;
import java.time.Duration;
import java.time.LocalDate;

public class GastosIntegracion {

    // Driver del navegador y variable de espera
    WebDriver driver;
    WebDriverWait wait;

    // URL base del sistema desplegado
    final String BASE = "https://belleza-femenina-system-admin-production.up.railway.app";


    // -------------------------------------------------------------------------
    // CONFIGURACIÓN INICIAL DEL ENTORNO
    // -------------------------------------------------------------------------
    @BeforeClass
    public void setUp() {
        // Inicializa el navegador Chrome y lo maximiza
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Configura un tiempo de espera máximo para encontrar elementos
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        System.out.println("\n══════════════════════════════════════════════════════════════");
        System.out.println("🧩 ENTORNO DE INTEGRACIÓN INICIALIZADO CORRECTAMENTE");
        System.out.println("══════════════════════════════════════════════════════════════\n");
    }


    // -------------------------------------------------------------------------
    // CIERRE DEL NAVEGADOR (OPCIONAL)
    // -------------------------------------------------------------------------
    @AfterClass
    public void tearDown() {
        // Se deja comentado para mantener el navegador abierto y revisar manualmente
        // driver.quit();
        System.out.println("\n══════════════════════════════════════════════════════════════");
        System.out.println("✅ NAVEGADOR QUEDA ABIERTO PARA REVISIÓN MANUAL");
        System.out.println("══════════════════════════════════════════════════════════════\n");
    }



    // -------------------------------------------------------------------------
    // PRUEBA 1: INICIO DE SESIÓN Y ACCESO AL MÓDULO DE GASTOS
    // -------------------------------------------------------------------------
    @Test(priority = 0)
    public void loginYIrAListadoGastos() {
        System.out.println("\n\n==============================================================");
        System.out.println("🔍 PRUEBA 1: INICIANDO SESIÓN E INGRESANDO AL MÓDULO DE GASTOS");
        System.out.println("==============================================================");

        // Abre la página principal del sistema
        driver.get(BASE);

        // Llena el formulario de login
        WebElement usuario = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("usuario")));
        usuario.clear();
        usuario.sendKeys("rp123");

        WebElement contrasenia = driver.findElement(By.name("contrasenia"));
        contrasenia.clear();
        contrasenia.sendKeys("beto123");

        // Click en el botón de acceso
        driver.findElement(By.cssSelector("button.btnFeminine")).click();

        // Espera hasta que el sistema redirija al panel principal
        wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("/inicio"),
                ExpectedConditions.urlContains("/panel"),
                ExpectedConditions.urlContains("/dashboard")
        ));

        System.out.println("✅ Sesión iniciada correctamente con el usuario rp123.");

        // Entra al módulo de gastos operativos
        driver.get(BASE + "/gastos-operativos");
        wait.until(ExpectedConditions.urlContains("/gastos-operativos"));

        System.out.println("✅ Página de Gastos Operativos cargada correctamente.");

        // Hace clic en “Nuevo Gasto”
        WebElement btnNuevo = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(.,'Create New') or contains(.,'Nuevo Gasto')]")
        ));
        btnNuevo.click();

        System.out.println("🖱️ Click en 'Create New' ejecutado correctamente.");
        System.out.println("==============================================================\n\n");
    }



    // -------------------------------------------------------------------------
    // PRUEBA 2: REGISTRAR UN NUEVO GASTO OPERATIVO
    // -------------------------------------------------------------------------
    @Test(priority = 1, dependsOnMethods = "loginYIrAListadoGastos")
    public void registrarNuevoGasto() {
        System.out.println("\n\n==============================================================");
        System.out.println("🧾 PRUEBA 2: REGISTRANDO UN NUEVO GASTO OPERATIVO");
        System.out.println("==============================================================");

        // Espera que se muestre el formulario de creación
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//form[@method='POST']")));

        // Ingresa la fecha actual (se fuerza con JavaScript por compatibilidad)
        String fechaActual = LocalDate.now().toString();
        WebElement campoFecha = driver.findElement(By.name("fecha"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1];", campoFecha, fechaActual);
        System.out.println("📅 Fecha establecida: " + fechaActual);

        // Completa los campos requeridos
        driver.findElement(By.name("categoria")).sendKeys("Integración");
        driver.findElement(By.name("descripcion")).sendKeys("Compra de insumos para prueba integración Selenium");
        driver.findElement(By.name("monto")).sendKeys("200.00");
        driver.findElement(By.name("metodoPago")).sendKeys("Efectivo");
        new Select(driver.findElement(By.name("idEmpleado"))).selectByIndex(1);
        driver.findElement(By.name("observaciones")).sendKeys("Creado automáticamente en prueba de integración.");

        System.out.println("✔️ Todos los campos del formulario fueron completados.");

        // Envía el formulario
        driver.findElement(By.xpath("//button[@type='submit' and contains(.,'Submit')]")).click();
        System.out.println("💾 Click en 'Submit' ejecutado.");

        // Espera la redirección o la confirmación de que se guardó
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("/gastos-operativos"),
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Gastos Operativos')]"))
            ));
            System.out.println("✅ Redirección al listado de gastos detectada correctamente.");
        } catch (TimeoutException e) {
            System.out.println("⚠️ Redirección no detectada, se recarga manualmente el listado...");
            driver.get(BASE + "/gastos-operativos");
        }

        // Confirma que el nuevo gasto aparece en la tabla
        WebElement tabla = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("table")));
        Assert.assertTrue(tabla.getText().contains("Compra de insumos") || tabla.getText().contains("Integración"),
                "❌ El nuevo gasto no aparece en el listado.");
        System.out.println("✅ Nuevo gasto visible en la tabla.");
        System.out.println("==============================================================\n\n");
    }



    // -------------------------------------------------------------------------
    // PRUEBA 3: VISUALIZAR DETALLE Y VOLVER AL LISTADO
    // -------------------------------------------------------------------------
    @Test(priority = 2, dependsOnMethods = "registrarNuevoGasto")
    public void verDetalleYVolverAlListado() {
        System.out.println("\n\n==============================================================");
        System.out.println("🔍 PRUEBA 3: VISUALIZAR DETALLE DEL GASTO Y VOLVER AL LISTADO");
        System.out.println("==============================================================");

        // Abre el listado
        driver.get(BASE + "/gastos-operativos");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("table")));

        // Obtiene la última fila (último gasto registrado)
        java.util.List<WebElement> filas = driver.findElements(By.cssSelector("table tbody tr"));
        Assert.assertTrue(filas.size() > 0, "❌ No hay registros para ver detalle.");
        WebElement ultimaFila = filas.get(filas.size() - 1);

        // Da clic en “Show”
        WebElement btnShow = ultimaFila.findElement(By.xpath(".//a[contains(.,'Show') or contains(.,'Ver')]"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnShow);
        System.out.println("🖱️ Click en 'Show' ejecutado correctamente.");

        // Espera que cargue la vista de detalle
        wait.until(ExpectedConditions.or(
                ExpectedConditions.urlMatches(".*/gastos-operativos/\\d+"),
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Categoría') or contains(text(),'Monto')]"))
        ));
        System.out.println("✅ Vista de detalle cargada correctamente.");

        // Retorna al listado
        WebElement btnBack = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(.,'Back')]")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnBack);
        wait.until(ExpectedConditions.urlContains("/gastos-operativos"));
        System.out.println("↩️ Retorno exitoso al listado principal.");
        System.out.println("==============================================================\n\n");
    }



    // -------------------------------------------------------------------------
    // PRUEBA 4: EDITAR EL ÚLTIMO GASTO REGISTRADO
    // -------------------------------------------------------------------------
    @Test(priority = 3, dependsOnMethods = "verDetalleYVolverAlListado")
    public void editarYActualizarUltimoGasto() {
        System.out.println("\n\n==============================================================");
        System.out.println("✏️ PRUEBA 4: EDITAR Y ACTUALIZAR EL ÚLTIMO GASTO REGISTRADO");
        System.out.println("==============================================================");

        // Carga el listado
        driver.get(BASE + "/gastos-operativos");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("table")));

        // Toma el último registro de la tabla
        java.util.List<WebElement> filas = driver.findElements(By.cssSelector("table tbody tr"));
        Assert.assertTrue(filas.size() > 0, "❌ No hay registros para editar.");
        WebElement ultimaFila = filas.get(filas.size() - 1);

        // Hace clic en “Edit”
        WebElement btnEdit = ultimaFila.findElement(By.xpath(".//a[contains(.,'Edit') or contains(.,'Editar')]"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnEdit);
        System.out.println("🖱️ Click en 'Edit' ejecutado correctamente.");

        // Espera la carga del formulario de edición
        wait.until(ExpectedConditions.urlContains("/edit"));
        System.out.println("✅ Formulario de edición cargado correctamente.");

        // Modifica los valores
        WebElement descripcion = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("descripcion")));
        WebElement monto = driver.findElement(By.name("monto"));
        WebElement observaciones = driver.findElement(By.name("observaciones"));

        String descAntes = descripcion.getAttribute("value");
        descripcion.clear();
        descripcion.sendKeys(descAntes + " (actualizado)");
        monto.clear();
        monto.sendKeys("350.00");
        observaciones.clear();
        observaciones.sendKeys("Actualizado automáticamente el " + LocalDate.now());

        System.out.println("🧩 Campos editados correctamente.");

        // Guarda los cambios
        WebElement btnSubmit = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and (contains(.,'Submit') or contains(.,'Update'))]")
        ));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnSubmit);

        // Espera la redirección
        wait.until(ExpectedConditions.urlContains("/gastos-operativos"));
        System.out.println("✅ Redirección al listado confirmada.");

        // Verifica la actualización
        WebElement tabla = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("table")));
        Assert.assertTrue(tabla.getText().contains("(actualizado)") || tabla.getText().contains("350.00"),
                "❌ Los cambios no se reflejan en el listado.");
        System.out.println("✅ Gasto actualizado correctamente.");
        System.out.println("==============================================================\n\n");
    }



    // -------------------------------------------------------------------------
    // PRUEBA 5: ELIMINAR EL ÚLTIMO GASTO
    // -------------------------------------------------------------------------
    @Test(priority = 4, dependsOnMethods = "editarYActualizarUltimoGasto")
    public void eliminarUltimoGastoOperativo() throws InterruptedException {
        System.out.println("\n\n==============================================================");
        System.out.println("🗑️ PRUEBA 5: ELIMINANDO EL ÚLTIMO GASTO REGISTRADO");
        System.out.println("==============================================================");

        // Carga el listado
        driver.get(BASE + "/gastos-operativos");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("table")));

        // Cuenta las filas antes de eliminar
        java.util.List<WebElement> filasAntes = driver.findElements(By.cssSelector("table tbody tr"));
        int totalAntes = filasAntes.size();
        Assert.assertTrue(totalAntes > 0, "❌ No hay registros para eliminar.");

        // Selecciona la última fila y hace clic en “Delete”
        WebElement ultimaFila = filasAntes.get(filasAntes.size() - 1);
        WebElement btnDelete = ultimaFila.findElement(By.xpath(".//button[contains(.,'Delete') or contains(.,'Eliminar')]"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnDelete);
        System.out.println("🖱️ Click en 'Delete' ejecutado.");

        // Acepta la alerta si aparece
        try {
            Alert alerta = wait.until(ExpectedConditions.alertIsPresent());
            alerta.accept();
            System.out.println("⚠️ Confirmación de eliminación aceptada.");
        } catch (Exception e) {
            System.out.println("ℹ️ No apareció alerta, continuando...");
        }

        // Espera un momento y recarga
        Thread.sleep(1500);
        driver.navigate().refresh();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("table")));

        // Compara el total de registros
        java.util.List<WebElement> filasDespues = driver.findElements(By.cssSelector("table tbody tr"));
        Assert.assertTrue(filasDespues.size() < totalAntes, "❌ El gasto no se eliminó correctamente.");
        System.out.println("✅ Gasto eliminado correctamente.");
        System.out.println("==============================================================\n\n");
    }



    // -------------------------------------------------------------------------
    // PRUEBA 6: VERIFICAR LISTADO FINAL TRAS TODO EL FLUJO
    // -------------------------------------------------------------------------
    @Test(priority = 5, dependsOnMethods = "eliminarUltimoGastoOperativo")
    public void redirigirYVerificarListadoFinal() {
        System.out.println("\n\n==============================================================");
        System.out.println("🔁 PRUEBA 6: VERIFICANDO EL LISTADO FINAL DE GASTOS");
        System.out.println("==============================================================");

        // Regresa al listado final de gastos
        driver.get(BASE + "/gastos-operativos");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("table")));

        // Verifica que la página sea correcta
        boolean paginaCorrecta = driver.getTitle().contains("Gastos")
                || driver.getPageSource().contains("Gastos Operativos");
        Assert.assertTrue(paginaCorrecta, "❌ La página del listado no se cargó correctamente.");

        System.out.println("✅ Página final verificada correctamente.");

        // Muestra el número actual de registros
        java.util.List<WebElement> filas = driver.findElements(By.cssSelector("table tbody tr"));
        System.out.println("📊 Registros actualmente en la tabla: " + filas.size());
        System.out.println("🎯 Flujo completo de integración finalizado con éxito.");
        System.out.println("==============================================================\n\n");
    }
}

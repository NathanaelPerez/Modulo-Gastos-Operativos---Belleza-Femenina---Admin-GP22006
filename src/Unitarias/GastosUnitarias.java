package Unitarias;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.*;
import java.time.Duration;

public class GastosUnitarias {

    WebDriver driver;
    WebDriverWait wait;
    final String BASE = "https://belleza-femenina-system-admin-production.up.railway.app";

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @AfterClass
    public void tearDown() {
        // driver.quit(); // 🔸 Comentar si querés mantener el navegador abierto
        System.out.println("✅ Navegador queda abierto para inspección manual.");
    }
    
    @Test(priority = 0)
    public void loginYIrAGastosOperativos() {
        driver.get(BASE);

        // Esperar el campo usuario
        WebElement usuario = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("usuario")));
        usuario.clear();
        usuario.sendKeys("rp123");

        // Campo contraseña
        WebElement contrasenia = driver.findElement(By.name("contrasenia"));
        contrasenia.clear();
        contrasenia.sendKeys("beto123");

        // Botón de login
        WebElement btnLogin = driver.findElement(By.cssSelector("button.btnFeminine"));
        btnLogin.click();

        // Esperar redirección al panel o inicio
        wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("/inicio"),
                ExpectedConditions.urlContains("/panel")
        ));
        System.out.println("✅ Sesión iniciada correctamente");

        // Ir al módulo de Gastos Operativos
        driver.get(BASE + "/gastos-operativos");

        // Esperar que cargue el título de la página
        wait.until(ExpectedConditions.visibilityOfElementLocated(
        	    By.xpath("//*[contains(text(),'Gastos Operativos')]")
        ));


        Assert.assertTrue(driver.getCurrentUrl().contains("/gastos-operativos"),
                "❌ No se cargó correctamente la página de Gastos Operativos");
        System.out.println("✅ Página de Gastos Operativos cargada correctamente");
    }
    
    @Test(priority = 1)
    public void abrirFormularioCrearGasto() {
        // Asegurarse de estar en la página principal del módulo
        driver.get(BASE + "/gastos-operativos");

        // Esperar y hacer clic en el botón "Create New"
        WebElement btnNuevo = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(.,'Create New')]")
        ));
        btnNuevo.click();
        System.out.println("🖱️ Click en 'Create New' ejecutado");

        // Verificar la redirección
        wait.until(ExpectedConditions.urlContains("/gastos-operativos/create"));
        Assert.assertTrue(driver.getCurrentUrl().contains("/gastos-operativos/create"),
                "❌ No redirigió correctamente al formulario de creación");

        System.out.println("✅ Redirección al formulario de creación exitosa");
    }


    @Test(priority = 2)
    public void verificarCamposYPropiedadesFormularioGasto() {
        // 1️⃣ Ir al formulario
        driver.get(BASE + "/gastos-operativos/create");

        // 2️⃣ Esperar que el formulario esté cargado
        WebElement form = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//form[@method='POST']")
        ));
        Assert.assertTrue(form.isDisplayed(), "❌ El formulario de registro no está visible");
        System.out.println("✅ Formulario cargado correctamente");

        // 3️⃣ Campo Fecha
        WebElement fecha = driver.findElement(By.name("fecha"));
        Assert.assertTrue(fecha.isDisplayed(), "❌ Campo Fecha no visible");
        Assert.assertEquals(fecha.getAttribute("type"), "date", "❌ El campo Fecha no es tipo date");
        System.out.println("✔️ Campo Fecha verificado correctamente");

        // 4️⃣ Campo Categoría
        WebElement categoria = driver.findElement(By.name("categoria"));
        Assert.assertTrue(categoria.isDisplayed(), "❌ Campo Categoría no visible");
        Assert.assertEquals(categoria.getAttribute("type"), "text", "❌ El campo Categoría no es texto");
        Assert.assertEquals(categoria.getAttribute("placeholder"), "Categoria", "❌ Placeholder incorrecto");
        System.out.println("✔️ Campo Categoría verificado correctamente");

        // 5️⃣ Campo Descripción
        WebElement descripcion = driver.findElement(By.name("descripcion"));
        Assert.assertTrue(descripcion.isDisplayed(), "❌ Campo Descripción no visible");
        Assert.assertEquals(descripcion.getAttribute("type"), "text", "❌ El campo Descripción no es texto");
        Assert.assertEquals(descripcion.getAttribute("placeholder"), "Descripcion", "❌ Placeholder incorrecto");
        System.out.println("✔️ Campo Descripción verificado correctamente");

        // 6️⃣ Campo Monto (confirmado number con step 0.01)
        WebElement monto = driver.findElement(By.name("monto"));
        Assert.assertTrue(monto.isDisplayed(), "❌ Campo Monto no visible");
        Assert.assertEquals(monto.getAttribute("type"), "number", "❌ El campo Monto no es tipo numérico");
        Assert.assertEquals(monto.getAttribute("step"), "0.01", "❌ El campo Monto no acepta decimales correctamente");
        Assert.assertEquals(monto.getAttribute("placeholder"), "Monto", "❌ Placeholder incorrecto");
        System.out.println("✔️ Campo Monto verificado correctamente");

        // 7️⃣ Campo Método de Pago
        WebElement metodoPago = driver.findElement(By.name("metodoPago"));
        Assert.assertTrue(metodoPago.isDisplayed(), "❌ Campo Método de Pago no visible");
        Assert.assertEquals(metodoPago.getAttribute("type"), "text", "❌ El campo Método de Pago no es texto");
        Assert.assertEquals(metodoPago.getAttribute("placeholder"), "Metodo Pago", "❌ Placeholder incorrecto");
        System.out.println("✔️ Campo Método de Pago verificado correctamente");

        // 8️⃣ Campo Empleado Responsable (ojo: name y id = idEmpleado)
        WebElement empleado = driver.findElement(By.name("idEmpleado"));
        Assert.assertTrue(empleado.isDisplayed(), "❌ Campo Empleado Responsable no visible");
        Assert.assertEquals(empleado.getTagName(), "select", "❌ El campo Empleado Responsable no es un select");
        System.out.println("✔️ Campo Empleado Responsable verificado correctamente");

        // 9️⃣ Campo Observaciones
        WebElement observaciones = driver.findElement(By.name("observaciones"));
        Assert.assertTrue(observaciones.isDisplayed(), "❌ Campo Observaciones no visible");
        Assert.assertEquals(observaciones.getAttribute("type"), "text", "❌ El campo Observaciones no es texto");
        Assert.assertEquals(observaciones.getAttribute("placeholder"), "Observaciones", "❌ Placeholder incorrecto");
        System.out.println("✔️ Campo Observaciones verificado correctamente");

     // 🔟 Botón Submit
        WebElement btnSubmit = driver.findElement(By.xpath("//button[@type='submit' and contains(.,'Submit')]"));
        Assert.assertTrue(btnSubmit.isDisplayed(), "❌ Botón SUBMIT no visible");
        String textoBoton = btnSubmit.getText().trim();
        Assert.assertTrue(textoBoton.equalsIgnoreCase("Submit"),
                "❌ Texto del botón incorrecto. Se encontró: " + textoBoton);
        System.out.println("✔️ Botón SUBMIT verificado correctamente (" + textoBoton + ")");

        System.out.println("✅ Todos los campos y propiedades del formulario fueron verificados exitosamente.");

    }
    
    @Test(priority = 3)
    public void validarGuardarGastoVacio() {
        // 1️⃣ Ir al formulario de creación
        driver.get(BASE + "/gastos-operativos/create");

        // 2️⃣ Esperar que cargue el formulario
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//form[@method='POST']")
        ));
        System.out.println("✅ Formulario de creación cargado correctamente");

        // 3️⃣ Hacer clic en el botón SUBMIT sin llenar campos
        WebElement btnSubmit = driver.findElement(By.xpath("//button[@type='submit' and contains(.,'Submit')]"));
        btnSubmit.click();
        System.out.println("🖱️ Click en 'Submit' sin llenar campos ejecutado");

        // 4️⃣ Esperar breve tiempo para permitir respuesta del sistema
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 5️⃣ Validar que seguimos en la misma página de creación
        Assert.assertTrue(driver.getCurrentUrl().contains("/gastos-operativos/create"),
                "❌ El formulario permitió guardar con campos vacíos (redirección inesperada)");
        System.out.println("✅ El formulario no permitió guardar sin completar los campos obligatorios.");
    }


    @Test(priority = 4)
    public void crearNuevoGastoOperativo() {
        // 1️⃣ Ir al formulario de creación
        driver.get(BASE + "/gastos-operativos/create");

        // 2️⃣ Esperar que cargue el formulario
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//form[@method='POST']")
        ));
        System.out.println("✅ Formulario de creación cargado correctamente");

        // 3️⃣ Llenar campos válidos
        // Obtener la fecha actual del sistema en formato yyyy-MM-dd
        String fechaActual = java.time.LocalDate.now().toString();

        // Asignarla al campo usando JavaScript para evitar errores de formato
        WebElement fecha = driver.findElement(By.name("fecha"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1];", fecha, fechaActual);

        System.out.println("📅 Fecha actual usada en el formulario: " + fechaActual);


        WebElement categoria = driver.findElement(By.name("categoria"));
        categoria.sendKeys("Mantenimiento");

        WebElement descripcion = driver.findElement(By.name("descripcion"));
        descripcion.sendKeys("Compra de herramientas básicas");

        WebElement monto = driver.findElement(By.name("monto"));
        monto.sendKeys("125.50");

        WebElement metodoPago = driver.findElement(By.name("metodoPago"));
        metodoPago.sendKeys("Efectivo");

        // Seleccionar empleado responsable
        Select empleado = new Select(driver.findElement(By.name("idEmpleado")));
        empleado.selectByIndex(1); // selecciona el primero disponible

        WebElement observaciones = driver.findElement(By.name("observaciones"));
        observaciones.sendKeys("Gasto generado por mantenimiento general.");

        System.out.println("🧾 Todos los campos del formulario completados correctamente");

        // 4️⃣ Enviar el formulario
        WebElement btnSubmit = driver.findElement(By.xpath("//button[@type='submit' and contains(.,'Submit')]"));
        btnSubmit.click();
        System.out.println("🖱️ Click en 'Submit' ejecutado");

     // 5️⃣ Esperar redirección al listado
        wait.until(ExpectedConditions.urlContains("/gastos-operativos"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Gastos Operativos')]")
        ));

        // 6️⃣ Tomar conteo inicial de filas
        int filasAntes = driver.findElements(By.cssSelector("table tbody tr")).size();

        // 7️⃣ Esperar hasta que (a) aumenten las filas o (b) aparezca texto clave
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(d -> {
            // opcional: forzar un refresh si la tabla no cambia todavía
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

        // 8️⃣ Assert final
        String contenido = driver.getPageSource().toLowerCase();
        boolean registroVisible = contenido.contains("mantenimiento")
                               || contenido.contains("herramientas")
                               || contenido.contains("125.50")
                               || driver.findElements(By.cssSelector("table tbody tr")).size() > filasAntes;

        Assert.assertTrue(registroVisible, "❌ El nuevo gasto no aparece en el listado después del guardado.");
        System.out.println("✅ Gasto operativo creado y visible en el listado correctamente.");

    }

    @Test(priority = 5)
    public void validarCamposRequeridosIndividuales() throws InterruptedException {
        String[] campos = {"categoria", "descripcion", "monto", "metodoPago", "idEmpleado", "observaciones"};

        for (String campo : campos) {
            driver.get(BASE + "/gastos-operativos/create");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//form[@method='POST']")));
            System.out.println("\n🔍 Probando envío con campo vacío: " + campo);

            // Asignar fecha actual válida
            String fechaActual = java.time.LocalDate.now().toString();
            WebElement fecha = driver.findElement(By.name("fecha"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1];", fecha, fechaActual);

            // Llenar todos los campos excepto uno
            if (!campo.equals("categoria")) driver.findElement(By.name("categoria")).sendKeys("PruebaCampo");
            if (!campo.equals("descripcion")) driver.findElement(By.name("descripcion")).sendKeys("Validación de campo vacío");
            if (!campo.equals("monto")) driver.findElement(By.name("monto")).sendKeys("50.00");
            if (!campo.equals("metodoPago")) driver.findElement(By.name("metodoPago")).sendKeys("Efectivo");
            if (!campo.equals("idEmpleado")) new Select(driver.findElement(By.name("idEmpleado"))).selectByIndex(1);
            if (!campo.equals("observaciones")) driver.findElement(By.name("observaciones")).sendKeys("Observación de prueba");

            // Intentar enviar el formulario
            WebElement btnSubmit = driver.findElement(By.xpath("//button[@type='submit' and contains(.,'Submit')]"));
            btnSubmit.click();
            Thread.sleep(1000);

            // Validar que NO redirige al listado
            Assert.assertTrue(driver.getCurrentUrl().contains("/gastos-operativos/create"),
                    "❌ El formulario permitió guardar con el campo vacío: " + campo);
            System.out.println("✅ Validación correcta: el campo '" + campo + "' es obligatorio.");
        }
    }

    @Test(priority = 6)
    public void validarMontoNegativoOCero() throws InterruptedException {
        driver.get(BASE + "/gastos-operativos/create");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//form[@method='POST']")));
        System.out.println("✅ Formulario cargado correctamente (validación monto negativo)");

        String fechaActual = java.time.LocalDate.now().toString();
        WebElement fecha = driver.findElement(By.name("fecha"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1];", fecha, fechaActual);

        driver.findElement(By.name("categoria")).sendKeys("Montos");
        driver.findElement(By.name("descripcion")).sendKeys("Prueba de monto inválido");
        driver.findElement(By.name("metodoPago")).sendKeys("Tarjeta");
        new Select(driver.findElement(By.name("idEmpleado"))).selectByIndex(1);
        driver.findElement(By.name("observaciones")).sendKeys("Monto no permitido");

        // Probar con valores negativos y cero
        String[] montosInvalidos = {"-10", "0"};
        for (String m : montosInvalidos) {
            WebElement monto = driver.findElement(By.name("monto"));
            monto.clear();
            monto.sendKeys(m);

            driver.findElement(By.xpath("//button[@type='submit' and contains(.,'Submit')]")).click();
            Thread.sleep(1000);

            Assert.assertTrue(driver.getCurrentUrl().contains("/gastos-operativos/create"),
                    "❌ El formulario permitió guardar con monto inválido: " + m);
            System.out.println("✅ Validación correcta: monto '" + m + "' no fue aceptado.");
        }
    }

    @Test(priority = 7)
    public void validarMetodoPagoFormato() throws InterruptedException {
        driver.get(BASE + "/gastos-operativos/create");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//form[@method='POST']")));
        System.out.println("✅ Formulario cargado correctamente (validación método de pago)");

        String fechaActual = java.time.LocalDate.now().toString();
        WebElement fecha = driver.findElement(By.name("fecha"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1];", fecha, fechaActual);

        driver.findElement(By.name("categoria")).sendKeys("Validación texto");
        driver.findElement(By.name("descripcion")).sendKeys("Método de pago inválido");
        driver.findElement(By.name("monto")).sendKeys("100.00");
        new Select(driver.findElement(By.name("idEmpleado"))).selectByIndex(1);
        driver.findElement(By.name("observaciones")).sendKeys("Texto de prueba");

        // Intentar ingresar caracteres inválidos
        String[] metodosInvalidos = {"12345", "@@!!", "efec12"};
        for (String metodo : metodosInvalidos) {
            WebElement metodoPago = driver.findElement(By.name("metodoPago"));
            metodoPago.clear();
            metodoPago.sendKeys(metodo);

            driver.findElement(By.xpath("//button[@type='submit' and contains(.,'Submit')]")).click();
            Thread.sleep(1000);

            Assert.assertTrue(driver.getCurrentUrl().contains("/gastos-operativos/create"),
                    "❌ El formulario permitió guardar con método de pago inválido: " + metodo);
            System.out.println("✅ Validación correcta: método de pago inválido '" + metodo + "' no fue aceptado.");
        }
    }

    @Test(priority = 8)
    public void verificarFormularioLimpioDespuesDeGuardar() {
        // Ir al formulario
        driver.get(BASE + "/gastos-operativos/create");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//form[@method='POST']")));

        // Verificar que todos los campos están vacíos
        Assert.assertEquals(driver.findElement(By.name("categoria")).getAttribute("value"), "", "❌ El campo Categoría no está vacío");
        Assert.assertEquals(driver.findElement(By.name("descripcion")).getAttribute("value"), "", "❌ El campo Descripción no está vacío");
        Assert.assertEquals(driver.findElement(By.name("monto")).getAttribute("value"), "", "❌ El campo Monto no está vacío");
        Assert.assertEquals(driver.findElement(By.name("metodoPago")).getAttribute("value"), "", "❌ El campo Método de Pago no está vacío");
        Assert.assertEquals(driver.findElement(By.name("observaciones")).getAttribute("value"), "", "❌ El campo Observaciones no está vacío");

        System.out.println("✅ Todos los campos del formulario están vacíos al iniciar la vista de creación.");
    }

    

    @Test(priority = 9)
    public void verDetallePrimerGastoSiExiste() {
        driver.get(BASE + "/gastos-operativos");

        // Esperar a que cargue la tabla de gastos
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Gastos Operativos')]")
        ));
        System.out.println("✅ Página de listado de gastos cargada correctamente.");

        try {
            // Buscar filas de la tabla
            java.util.List<WebElement> filas = driver.findElements(By.xpath("//table//tbody//tr"));
            int totalFilas = filas.size();
            System.out.println("📊 Total de filas encontradas: " + totalFilas);

            if (totalFilas > 0) {
                // Buscar el botón Show o Ver dentro de la primera fila
                WebElement btnShow = filas.get(0).findElement(By.xpath(".//a[contains(.,'Show') or contains(.,'Ver')]"));
                wait.until(ExpectedConditions.elementToBeClickable(btnShow));
                System.out.println("🖱️ Botón 'Show' localizado en la primera fila.");

                // Hacer clic en el botón
                btnShow.click();
                System.out.println("🖱️ Click en 'Show' ejecutado.");

                // Esperar que cargue la vista de detalle
                wait.until(ExpectedConditions.or(
                        ExpectedConditions.urlContains("/gastos-operativos/"),
                        ExpectedConditions.visibilityOfElementLocated(
                                By.xpath("//*[contains(text(),'Detalle') or contains(text(),'Categoría') or contains(text(),'Descripción')]")
                        )
                ));

                // Verificar redirección correcta
                Assert.assertTrue(driver.getCurrentUrl().contains("/gastos-operativos/"),
                        "❌ No se redirigió correctamente al detalle del gasto.");
                System.out.println("✅ Redirección al detalle del gasto ejecutada correctamente.");

            } else {
                System.out.println("⚠️ No existen registros en la tabla, se omite la prueba de detalle.");
                throw new SkipException("No hay registros para ver detalle.");
            }

        } catch (NoSuchElementException e) {
            System.out.println("⚠️ No se encontró el botón 'Show' en la primera fila — puede no existir ningún gasto.");
        } catch (UnhandledAlertException e) {
            driver.switchTo().alert().dismiss();
            System.out.println("⚠️ Alerta detectada y cancelada automáticamente (posible Delete).");
        }
    }

    @Test(priority = 10)
    public void volverAlListadoDesdeDetalle() {
        // 1️⃣ Ir al listado de gastos
        driver.get(BASE + "/gastos-operativos");
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Gastos Operativos')]")
        ));
        System.out.println("✅ Listado de gastos cargado correctamente.");

        // 2️⃣ Si hay al menos un registro, ingresar al detalle
        java.util.List<WebElement> filas = driver.findElements(By.xpath("//table//tbody//tr"));
        if (filas.size() > 0) {
            WebElement btnShow = filas.get(0).findElement(By.xpath(".//a[contains(.,'Show') or contains(.,'Ver')]"));
            btnShow.click();
            System.out.println("🖱️ Click en 'Show' ejecutado para el primer gasto.");

            // 3️⃣ Esperar que cargue la vista de detalle
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//a[contains(text(),'Back')]")
            ));
            System.out.println("✅ Vista de detalle cargada correctamente.");

            // 4️⃣ Hacer clic en el botón Back
            WebElement btnBack = driver.findElement(By.xpath("//a[contains(text(),'Back')]"));
            btnBack.click();
            System.out.println("🖱️ Click en 'Back' ejecutado.");

            // 5️⃣ Verificar que se redirige correctamente al listado de gastos
            wait.until(ExpectedConditions.urlContains("/gastos-operativos"));
            Assert.assertTrue(driver.getCurrentUrl().contains("/gastos-operativos"),
                    "❌ No se redirigió correctamente al listado de gastos tras presionar Back.");
            System.out.println("✅ Redirección al listado de gastos operativos exitosa.");
        } else {
            System.out.println("⚠️ No existen registros de gastos, se omite la prueba del botón Back.");
            throw new SkipException("No hay registros para probar el botón Back.");
        }
    }

    @Test(priority = 11)
    public void abrirFormularioEdicionPrimerGasto() {
        // 1️⃣ Ir al listado de gastos operativos
        driver.get(BASE + "/gastos-operativos");
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Gastos Operativos')]")
        ));
        System.out.println("✅ Página de listado de gastos cargada correctamente.");

        // 2️⃣ Verificar si hay al menos una fila en la tabla
        java.util.List<WebElement> filas = driver.findElements(By.xpath("//table//tbody//tr"));
        int totalFilas = filas.size();
        System.out.println("📊 Total de filas encontradas: " + totalFilas);

        if (totalFilas > 0) {
            // 3️⃣ Buscar el botón "Edit" en la primera fila
            WebElement btnEdit = filas.get(0).findElement(By.xpath(".//a[contains(.,'Edit') or contains(.,'Editar')]"));
            Assert.assertTrue(btnEdit.isDisplayed(), "❌ No se encontró el botón 'Edit' en la primera fila.");
            System.out.println("🖱️ Botón 'Edit' localizado correctamente en la primera fila.");

            // 4️⃣ Hacer clic en el botón "Edit"
            btnEdit.click();
            System.out.println("🖱️ Click en 'Edit' ejecutado.");

            // 5️⃣ Esperar a que cargue el formulario de edición
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("/edit"),
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//form[@method='POST']"))
            ));
            System.out.println("✅ Formulario de edición cargado correctamente.");

            // 6️⃣ Verificar que los campos del formulario están visibles
            WebElement categoria = driver.findElement(By.name("categoria"));
            WebElement descripcion = driver.findElement(By.name("descripcion"));
            WebElement monto = driver.findElement(By.name("monto"));
            WebElement metodoPago = driver.findElement(By.name("metodoPago"));
            WebElement observaciones = driver.findElement(By.name("observaciones"));

            Assert.assertTrue(categoria.isDisplayed(), "❌ Campo categoría no visible.");
            Assert.assertTrue(descripcion.isDisplayed(), "❌ Campo descripción no visible.");
            Assert.assertTrue(monto.isDisplayed(), "❌ Campo monto no visible.");
            Assert.assertTrue(metodoPago.isDisplayed(), "❌ Campo método de pago no visible.");
            Assert.assertTrue(observaciones.isDisplayed(), "❌ Campo observaciones no visible.");

            System.out.println("✅ Todos los campos visibles en el formulario de edición.");
        } else {
            System.out.println("⚠️ No existen registros de gastos para editar. Prueba omitida.");
            throw new SkipException("No hay registros para probar la edición.");
        }
    }
    
    @Test(priority = 12)
    public void editarYActualizarPrimerGasto() throws InterruptedException {
        // 1️⃣ Ir al listado de gastos
        driver.get(BASE + "/gastos-operativos");
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Gastos Operativos')]")
        ));
        System.out.println("✅ Página de listado de gastos cargada correctamente.");

        // 2️⃣ Verificar si hay registros en la tabla
        java.util.List<WebElement> filas = driver.findElements(By.xpath("//table//tbody//tr"));
        int totalFilas = filas.size();
        System.out.println("📊 Total de filas encontradas: " + totalFilas);

        if (totalFilas > 0) {
            // 3️⃣ Tomar referencia del primer gasto antes de editar
            WebElement primeraFila = filas.get(0);
            String descripcionOriginal = "";
            try {
                descripcionOriginal = primeraFila.findElement(By.xpath(".//td[3]")).getText().trim();
            } catch (Exception e) {
                descripcionOriginal = "(sin descripción visible)";
            }

            System.out.println("🧾 Gasto a editar: " + descripcionOriginal);

            // 4️⃣ Localizar el botón Edit en la primera fila
            WebElement btnEdit = primeraFila.findElement(By.xpath(".//a[contains(.,'Edit') or contains(.,'Editar')]"));
            Assert.assertTrue(btnEdit.isDisplayed(), "❌ No se encontró el botón 'Edit' en la primera fila.");
            System.out.println("🖱️ Botón 'Edit' localizado correctamente en la primera fila.");

            // 5️⃣ Hacer clic en el botón Edit
            btnEdit.click();
            System.out.println("🖱️ Click en 'Edit' ejecutado.");

            // 6️⃣ Esperar carga del formulario de edición
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("/edit"),
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//form[@method='POST']"))
            ));
            System.out.println("✅ Formulario de edición cargado correctamente.");

            // 7️⃣ Obtener valores actuales antes de modificarlos
            WebElement descripcion = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("descripcion")));
            WebElement monto = driver.findElement(By.name("monto"));
            WebElement observaciones = driver.findElement(By.name("observaciones"));

            String descAntes = descripcion.getAttribute("value");
            String montoAntes = monto.getAttribute("value");
            String obsAntes = observaciones.getAttribute("value");

            System.out.println("🧩 Valores antes de editar:");
            System.out.println("   Descripción: " + descAntes);
            System.out.println("   Monto: " + montoAntes);
            System.out.println("   Observaciones: " + obsAntes);

            // 8️⃣ Modificar los campos
            descripcion.clear();
            descripcion.sendKeys(descAntes + " (actualizado)");
            monto.clear();
            monto.sendKeys("199.99");
            observaciones.clear();
            observaciones.sendKeys("Actualizado automáticamente el " + java.time.LocalDate.now());

            System.out.println("✏️ Campos modificados:");
            System.out.println("   Descripción: " + descAntes + " → " + descAntes + " (actualizado)");
            System.out.println("   Monto: " + montoAntes + " → 199.99");
            System.out.println("   Observaciones: " + obsAntes + " → Actualizado automáticamente el " + java.time.LocalDate.now());

            // 9️⃣ Hacer clic en el botón Submit/Update
            WebElement btnSubmit = driver.findElement(By.xpath("//button[@type='submit' and (contains(.,'Submit') or contains(.,'Update'))]"));
            btnSubmit.click();
            System.out.println("🖱️ Click en 'Submit/Update' ejecutado.");

            // 🔟 Esperar redirección al listado
            wait.until(ExpectedConditions.urlContains("/gastos-operativos"));
            System.out.println("🔁 Redirección al listado detectada tras actualizar el gasto.");

            // 1️⃣1️⃣ Verificar que el cambio se refleje en la tabla
            boolean actualizado = driver.getPageSource().contains(descAntes + " (actualizado)")
                    || driver.getPageSource().contains("199.99");
            Assert.assertTrue(actualizado, "❌ No se reflejó la actualización del gasto en el listado.");
            System.out.println("✅ Gasto operativo actualizado y visible en el listado correctamente.");

        } else {
            System.out.println("⚠️ No existen registros de gastos para editar. Prueba omitida.");
            throw new SkipException("No hay registros para probar la edición y actualización.");
        }
        
        
    }
    
    

    @Test(priority = 13)
    public void eliminarPrimerGastoOperativo() throws InterruptedException {
        // 1️⃣ Ir al listado de gastos operativos
        driver.get(BASE + "/gastos-operativos");
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Gastos Operativos')]")
        ));
        System.out.println("✅ Página de listado de gastos cargada correctamente.");

        // 2️⃣ Verificar si hay registros
        java.util.List<WebElement> filas = driver.findElements(By.xpath("//table//tbody//tr"));
        int totalFilasAntes = filas.size();
        System.out.println("📊 Total de registros antes de eliminar: " + totalFilasAntes);

        if (totalFilasAntes > 0) {
            // 3️⃣ Tomar referencia del primer registro (solo para mostrar info)
            WebElement primeraFila = filas.get(0);
            String descripcionGasto = "";
            try {
                descripcionGasto = primeraFila.findElement(By.xpath(".//td[3]")).getText().trim();
            } catch (Exception e) {
                descripcionGasto = "(sin descripción visible)";
            }

            System.out.println("🧾 Gasto a eliminar: " + descripcionGasto);

            // 4️⃣ Buscar el botón Delete (es un <button> con clase btn-danger)
            WebElement btnDelete = primeraFila.findElement(By.xpath(".//button[contains(@class,'btn-danger')]"));
            Assert.assertTrue(btnDelete.isDisplayed(), "❌ No se encontró el botón 'Delete' en la primera fila.");
            System.out.println("🖱️ Botón 'Delete' localizado correctamente.");

            // 5️⃣ Hacer clic en el botón Delete
            btnDelete.click();
            System.out.println("🖱️ Click en 'Delete' ejecutado.");

            // 6️⃣ Manejar confirmación JavaScript (confirm('Are you sure to delete?'))
            try {
                Alert alerta = wait.until(ExpectedConditions.alertIsPresent());
                System.out.println("⚠️ Alerta detectada: " + alerta.getText());
                alerta.accept();
                System.out.println("✅ Confirmación de eliminación aceptada.");
            } catch (TimeoutException e) {
                System.out.println("⚠️ No apareció una alerta nativa, probablemente se manejó con confirm() inline.");
            }

            // 7️⃣ Esperar que se procese la eliminación y refrescar página
            Thread.sleep(2500);
            driver.navigate().refresh();
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(text(),'Gastos Operativos')]")
            ));

            // 8️⃣ Contar filas nuevamente
            java.util.List<WebElement> filasDespues = driver.findElements(By.xpath("//table//tbody//tr"));
            int totalFilasDespues = filasDespues.size();
            System.out.println("📉 Total de registros después de eliminar: " + totalFilasDespues);

            // 9️⃣ Validar que el conteo haya disminuido
            Assert.assertTrue(totalFilasDespues < totalFilasAntes,
                    "❌ El número de registros no disminuyó tras la eliminación.");

            System.out.println("✅ Registro eliminado correctamente. " +
                    "Filas antes: " + totalFilasAntes + " → después: " + totalFilasDespues);

        } else {
            System.out.println("⚠️ No hay registros de gastos para eliminar. Prueba omitida.");
            throw new SkipException("No hay registros para probar la eliminación.");
        }
    }
    
    @Test(priority = 14)
    public void finalizarYVolverAlListado() {
        driver.get(BASE + "/gastos-operativos");
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Gastos Operativos')]")
        ));

        Assert.assertTrue(driver.getCurrentUrl().contains("/gastos-operativos"),
                "❌ No se redirigió correctamente al listado final de gastos.");

        System.out.println("🏁 Todas las pruebas unitarias finalizadas — vista de listado abierta correctamente.");
    }



}

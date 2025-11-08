package Unitarias;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.annotations.*;
import java.time.Duration;

public class BaseGastos {

    // Driver general para controlar el navegador
    protected WebDriver driver;
    // Espera explícita para manejar los tiempos de carga
    protected WebDriverWait wait;
    // URL principal del sistema
    protected final String BASE = "https://belleza-femenina-system-admin-production.up.railway.app";

    @BeforeClass
    public void setUp() {
        // Este bloque se ejecuta antes de todas las pruebas
        // y se encarga de abrir el navegador e iniciar sesión

        if (driver == null) { // Solo entra si el navegador no está abierto
            // Abre una nueva ventana de Chrome
            driver = new ChromeDriver();

            // Maximiza la ventana para evitar errores de visibilidad
            driver.manage().window().maximize();

            // Define una espera máxima de 15 segundos para los elementos
            wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            // Entra a la página principal del sistema
            driver.get(BASE);
            System.out.println("\n🌐 Abriendo sistema en: " + BASE);

            // Espera a que aparezca el campo usuario
            WebElement usuario = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("usuario")));

            // Limpia el campo (por si hay texto anterior)
            usuario.clear();
            // Ingresa el usuario de prueba
            usuario.sendKeys("rp123");
            System.out.println("👤 Usuario ingresado correctamente.");

            // Busca el campo de contraseña
            WebElement contrasenia = driver.findElement(By.name("contrasenia"));
            contrasenia.clear();
            contrasenia.sendKeys("beto123");
            System.out.println("🔒 Contraseña ingresada correctamente.");

            // Busca el botón de inicio de sesión y hace clic
            WebElement btnLogin = driver.findElement(By.cssSelector("button.btnFeminine"));
            btnLogin.click();
            System.out.println("🖱️ Click en 'Iniciar Sesión' realizado.");

            // Espera hasta que se redirija al panel o inicio del sistema
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("/inicio"),
                    ExpectedConditions.urlContains("/panel"),
                    ExpectedConditions.urlContains("/dashboard")
            ));

            // Muestra confirmación en consola
            System.out.println("✅ Sesión iniciada correctamente.");
            System.out.println("──────────────────────────────────────────────");
        } else {
            // Si ya hay una sesión abierta, la reutiliza
            System.out.println("⚙️ Sesión ya iniciada, se reutilizará el mismo navegador.");
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        // Este bloque se ejecuta al final de todas las pruebas
        // Sirve para cerrar o dejar disponible la sesión abierta

        // driver.quit(); //Descomentar si se quiere cerrar el navegador al finalizar
        System.out.println("🟢 Sesión disponible para próximas pruebas o revisión manual.");
        System.out.println("──────────────────────────────────────────────");
    }
}

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.DisabledIfEnvironmentVariable;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.assertTrue;

@DisabledIfEnvironmentVariable(named = "CI", matches = "true")
public class AutomationTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void setUp() {

        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void testAutomation() throws InterruptedException {
        driver.get("https://vitimex.com.vn/");

        WebElement bamVaoAoNam = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"nav-menu\"]/ul/li[2]/a/span")));
        bamVaoAoNam.click();

        WebElement bamVaoAo = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"nav-menu\"]/ul/li[2]/a/span")));
        bamVaoAo.click();

        WebElement chonThuocTinh = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"collection-page\"]/div[1]/div[7]/div/div/div/div[1]/div/div[2]/div/div[1]/a")));
        chonThuocTinh.click();

        WebElement bamThem = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"variant-swatch-2\"]/div[2]/div[1]/label")));
        bamThem.click();

        WebElement bamChon = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"variant-swatch-2\"]/div[2]/div[1]/label")));
        bamChon.click();

        WebElement themGioHang = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"btn-addtocart\"]/span")));
        themGioHang.click();

        WebElement ketThuc = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"vtmAdded\"]/div[2]/div[4]/a[1]")));
        ketThuc.click();

        Thread.sleep(3000);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }


    // =========================================================================
    // 4 HAM DUNG SAN - KHONG CAN SUA KHI DI THI
    // =========================================================================
    private void bam(String xpath) {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("")));
        el.click();
    }

    private void goChu(String xpath, String noiDung) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.xpath("")));
        el.clear();
        el.sendKeys(noiDung);
    }

    private void goVaEnter(String xpath, String tuKhoa) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("")));
        el.clear();
        el.sendKeys(tuKhoa);
        el.sendKeys(Keys.ENTER);
    }

    private void kiemTraHienThi(String xpath, String loiNhanNeuFail) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("")));
        assertTrue(el.isDisplayed(), loiNhanNeuFail);
    }
}



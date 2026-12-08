package tr.edu.sakarya.bil002.ui.support;

import org.openqa.selenium.WebDriver;

import tr.edu.sakarya.bil002.ui.pages.CartPage;
import tr.edu.sakarya.bil002.ui.pages.CheckoutPage;
import tr.edu.sakarya.bil002.ui.pages.InventoryPage;
import tr.edu.sakarya.bil002.ui.pages.LoginPage;
import tr.edu.sakarya.bil002.ui.pages.ProductDetailPage;

/**
 * Bir senaryo boyunca paylaşılan durum: tarayıcı + sayfa nesneleri.
 *
 * PicoContainer her senaryo için bu sınıftan TEK bir nesne üretir ve bunu adım sınıflarına ve kancalara
 * (constructor üzerinden) verir. Böylece farklı adım sınıfları (giriş, sepet, ödeme) aynı tarayıcı oturumunu
 * kullanır; senaryo bitince Hooks sınıfı tarayıcıyı kapatır.
 */
public class TestContext {

    private final WebDriver driver;
    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;
    private ProductDetailPage productDetailPage;

    public TestContext() {
        this.driver = DriverFactory.olustur();
    }

    public WebDriver driver() {
        return driver;
    }

    // Sayfa nesneleri ilk kullanıldığında oluşturulur (lazy), sonra aynı nesne döner.
    public LoginPage giris() {
        if (loginPage == null) {
            loginPage = new LoginPage(driver);
        }
        return loginPage;
    }

    public InventoryPage urunler() {
        if (inventoryPage == null) {
            inventoryPage = new InventoryPage(driver);
        }
        return inventoryPage;
    }

    public CartPage sepet() {
        if (cartPage == null) {
            cartPage = new CartPage(driver);
        }
        return cartPage;
    }

    public CheckoutPage odeme() {
        if (checkoutPage == null) {
            checkoutPage = new CheckoutPage(driver);
        }
        return checkoutPage;
    }

    public ProductDetailPage urunDetay() {
        if (productDetailPage == null) {
            productDetailPage = new ProductDetailPage(driver);
        }
        return productDetailPage;
    }

    /** Tarayıcıyı kapatır. */
    public void kapat() {
        driver.quit();
    }
}

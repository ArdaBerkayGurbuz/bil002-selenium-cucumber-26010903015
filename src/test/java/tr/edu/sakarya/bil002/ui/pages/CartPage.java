package tr.edu.sakarya.bil002.ui.pages;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Sepet sayfası: sepetteki ürünleri listeleme, ürün çıkarma ve ödeme adımına geçme.
 */
public class CartPage extends BasePage {

    private static final By URUN_ADLARI = By.cssSelector("[data-test='inventory-item-name']");
    private static final By SEPET_URUNLERI = By.cssSelector("[data-test='inventory-item']");
    private static final By ODEME_BUTONU = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    /** Sepet sayfasının yüklendiğini (URL) doğrular. */
    public void yuklenmesiniBekle() {
        urlBekle("cart.html");
    }

    /** Sepetteki ürünlerin adlarını döndürür (en az bir ürün yüklenene kadar bekler). */
    public List<String> urunAdlari() {
        return hepsiniBekle(URUN_ADLARI).stream().map(WebElement::getText).collect(Collectors.toList());
    }

    /** Ürün adına göre "Remove" düğmesine basar: "Sauce Labs Onesie" -> "remove-sauce-labs-onesie". */
    public void urunuCikar(String urunAdi) {
        tikla(By.id("remove-" + InventoryPage.kisaAd(urunAdi)));
    }

    /** Sepette hiç ürün kalmadıysa true döner. */
    public boolean sepetBosMu() {
        return kaybolduMu(SEPET_URUNLERI);
    }

    /** Ödeme (Checkout) adımına geçer. */
    public void odemeyeGec() {
        tikla(ODEME_BUTONU);
        urlBekle("checkout-step-one.html");
    }
}

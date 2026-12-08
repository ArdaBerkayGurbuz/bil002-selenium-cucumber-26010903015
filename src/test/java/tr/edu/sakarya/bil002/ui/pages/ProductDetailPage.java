package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Ürün detay sayfası: tek ürünün adı, fiyatı ve "Back to products" bağlantısı.
 */
public class ProductDetailPage extends BasePage {

    private static final By URUN_ADI = By.cssSelector("[data-test='inventory-item-name']");
    private static final By URUN_FIYATI = By.cssSelector("[data-test='inventory-item-price']");
    private static final By GERI_DUGMESI = By.cssSelector("[data-test='back-to-products']");

    public ProductDetailPage(WebDriver driver) {
        super(driver);
    }

    /** Detay sayfasının açıldığını (URL) doğrular ve ürün adını döndürür. */
    public String urunAdiniAl() {
        urlBekle("inventory-item.html");
        return metinAl(URUN_ADI);
    }

    /** Detay sayfasındaki fiyatı ("$9.99" gibi) döndürür. */
    public String fiyatiAl() {
        return metinAl(URUN_FIYATI);
    }

    /** "Back to products" ile ürün listesine döner. */
    public void listeyeDon() {
        tikla(GERI_DUGMESI);
        urlBekle("inventory.html");
    }
}

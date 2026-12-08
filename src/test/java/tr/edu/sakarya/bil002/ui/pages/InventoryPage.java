package tr.edu.sakarya.bil002.ui.pages;

import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Ürünler sayfası (giriş sonrası açılan envanter ekranı): ürün listeleme, sepete ekleme, sepet rozeti, çıkış.
 */
public class InventoryPage extends BasePage {

    private static final By SAYFA_BASLIGI = By.cssSelector("[data-test='title']");
    private static final By SEPET_ROZETI = By.cssSelector("[data-test='shopping-cart-badge']");
    private static final By SEPET_LINKI = By.cssSelector("[data-test='shopping-cart-link']");
    private static final By MENU_DUGMESI = By.id("react-burger-menu-btn");
    private static final By CIKIS_LINKI = By.id("logout_sidebar_link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    /** URL inventory sayfasına dönene kadar bekler; başlık "Products" ise sayfa yüklenmiş demektir. */
    public boolean yuklendiMi() {
        urlBekle("inventory.html");
        return "Products".equals(metinAl(SAYFA_BASLIGI));
    }

    /**
     * Ürün adına göre sepete ekle düğmesine basar.
     * Sitedeki düğme kimliği ürün adından türetilir: "Sauce Labs Backpack" -> "add-to-cart-sauce-labs-backpack".
     */
    public void urunuSepeteEkle(String urunAdi) {
        tikla(By.id("add-to-cart-" + kisaAd(urunAdi)));
    }

    /** Sepet rozetindeki sayıyı döndürür (rozet görünene kadar bekler). */
    public int sepetRozetiSayisi() {
        return Integer.parseInt(metinAl(SEPET_ROZETI));
    }

    /** Sepet rozetinin kaybolmasını (sepetin boşalmasını) bekler. */
    public boolean sepetRozetiGizlendiMi() {
        return kaybolduMu(SEPET_ROZETI);
    }

    /** Sepet simgesine tıklar ve sepet sayfasının açılmasını bekler. */
    public void sepeteGit() {
        tikla(SEPET_LINKI);
        urlBekle("cart.html");
    }

    /** Yan menüyü açıp çıkış yapar. */
    public void cikisYap() {
        tikla(MENU_DUGMESI);
        tikla(CIKIS_LINKI);
    }

    /** Ürün listesinde verilen ürünün fiyatını ("$9.99" gibi) döndürür. */
    public String listeFiyati(String urunAdi) {
        return metinAl(By.xpath("//div[@data-test='inventory-item'][.//div[@data-test='inventory-item-name'"
                + " and normalize-space()='" + urunAdi + "']]//div[@data-test='inventory-item-price']"));
    }

    /** Ürün adına tıklayarak ürün detay sayfasını açar. */
    public void urunDetayinaGit(String urunAdi) {
        tikla(By.xpath("//a[.//div[@data-test='inventory-item-name' and normalize-space()='" + urunAdi + "']]"));
    }

    /** Ürün adını sitenin kimlik biçimine çevirir (küçük harf, boşluk yerine tire). */
    static String kisaAd(String urunAdi) {
        return urunAdi.toLowerCase(Locale.ENGLISH).replace(' ', '-');
    }
}

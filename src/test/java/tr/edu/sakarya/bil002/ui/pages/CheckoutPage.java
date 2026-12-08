package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Ödeme akışı: (1) müşteri bilgileri formu, (2) sipariş özeti ve onay, (3) "sipariş tamamlandı" ekranı.
 * Demo sitede gerçek ödeme yoktur; yalnızca formu doldurup siparişi tamamlıyoruz.
 */
public class CheckoutPage extends BasePage {

    private static final By AD = By.id("first-name");
    private static final By SOYAD = By.id("last-name");
    private static final By POSTA_KODU = By.id("postal-code");
    private static final By DEVAM_BUTONU = By.id("continue");
    private static final By BITIR_BUTONU = By.id("finish");
    private static final By TAMAMLANDI_BASLIGI = By.cssSelector("[data-test='complete-header']");
    private static final By HATA_MESAJI = By.cssSelector("[data-test='error']");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    /** Bilgi formunu doldurup "Continue" düğmesine basar (alanlar boş bırakılabilir: negatif senaryolar için). */
    public void bilgileriGir(String ad, String soyad, String postaKodu) {
        yaz(AD, ad);
        yaz(SOYAD, soyad);
        yaz(POSTA_KODU, postaKodu);
        tikla(DEVAM_BUTONU);
    }

    /** Sipariş özeti ekranında "Finish" düğmesine basarak siparişi tamamlar. */
    public void siparisiOnayla() {
        urlBekle("checkout-step-two.html");
        tikla(BITIR_BUTONU);
    }

    /** "Thank you for your order!" gibi sipariş tamamlandı başlığının metnini döndürür. */
    public String tamamlandiMesajiniAl() {
        urlBekle("checkout-complete.html");
        return metinAl(TAMAMLANDI_BASLIGI);
    }

    /** Form doğrulama hata mesajını döndürür (ör. "Error: First Name is required"). */
    public String hataMesajiniAl() {
        return metinAl(HATA_MESAJI);
    }
}

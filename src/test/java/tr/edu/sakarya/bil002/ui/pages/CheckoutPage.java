package tr.edu.sakarya.bil002.ui.pages;

import java.math.BigDecimal;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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
    private static final By IPTAL_BUTONU = By.id("cancel");
    private static final By OZET_URUN_FIYATLARI = By.cssSelector("[data-test='inventory-item-price']");
    private static final By ARA_TOPLAM = By.cssSelector("[data-test='subtotal-label']");
    private static final By VERGI = By.cssSelector("[data-test='tax-label']");
    private static final By TOPLAM = By.cssSelector("[data-test='total-label']");
    private static final Pattern TUTAR = Pattern.compile("\\$([0-9]+(?:\\.[0-9]+)?)");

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

    /** Müşteri bilgileri sayfasının açıldığını (URL) doğrular. */
    public void bilgiSayfasiniBekle() {
        urlBekle("checkout-step-one.html");
    }

    /** Bilgi sayfasında "Cancel" düğmesine basar (site sepet sayfasına döner). */
    public void iptalEt() {
        tikla(IPTAL_BUTONU);
    }

    /** Sipariş özetindeki ürün fiyatlarının toplamını hesaplar (sayfadaki her ürün satırı okunur). */
    public BigDecimal ozetUrunFiyatlarininToplami() {
        urlBekle("checkout-step-two.html");
        List<String> fiyatlar = metinleriAl(OZET_URUN_FIYATLARI);
        BigDecimal toplam = BigDecimal.ZERO;
        for (String fiyat : fiyatlar) {
            toplam = toplam.add(tutarCoz(fiyat));
        }
        return toplam;
    }

    /** "Item total: $29.99" etiketindeki ara toplamı döndürür. */
    public BigDecimal ozetAraToplam() {
        urlBekle("checkout-step-two.html");
        return tutarCoz(metinAl(ARA_TOPLAM));
    }

    /** "Tax: $2.40" etiketindeki vergiyi döndürür. */
    public BigDecimal ozetVergi() {
        return tutarCoz(metinAl(VERGI));
    }

    /** "Total: $32.39" etiketindeki genel toplamı döndürür. */
    public BigDecimal ozetToplam() {
        return tutarCoz(metinAl(TOPLAM));
    }

    /** "Item total: $29.99" gibi bir metindeki dolar tutarını BigDecimal olarak çözer. */
    static BigDecimal tutarCoz(String metin) {
        Matcher eslesme = TUTAR.matcher(metin);
        if (!eslesme.find()) {
            throw new IllegalStateException("Metinde tutar bulunamadı: '" + metin + "'");
        }
        return new BigDecimal(eslesme.group(1));
    }
}

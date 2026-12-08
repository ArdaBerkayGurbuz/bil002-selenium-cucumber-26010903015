package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.ui.support.TestContext;

/**
 * odeme.feature için adım tanımları: ödeme bilgileri formu, sipariş onayı ve doğrulama mesajları.
 * Locator yok; yalnızca CartPage ve CheckoutPage metotları çağrılır.
 */
public class OdemeAdimlari {

    private final TestContext baglam;

    public OdemeAdimlari(TestContext baglam) {
        this.baglam = baglam;
    }

    // Sepetten ödeme adımına geçer ve müşteri bilgilerini girer (boş değerler negatif senaryolar içindir).
    @When("ödeme adımına geçip {string} adı, {string} soyadı ve {string} posta kodu ile bilgileri girerim")
    public void odemeBilgileriniGirerim(String ad, String soyad, String postaKodu) {
        baglam.sepet().odemeyeGec();
        baglam.odeme().bilgileriGir(ad, soyad, postaKodu);
    }

    @When("siparişi onaylarım")
    public void siparisiOnaylarim() {
        baglam.odeme().siparisiOnayla();
    }

    @Then("{string} sipariş tamamlandı mesajını görmeliyim")
    public void siparisTamamlandiMesajiniGormeliyim(String beklenenMesaj) {
        assertEquals(beklenenMesaj, baglam.odeme().tamamlandiMesajiniAl(), "Sipariş tamamlandı başlığı");
    }

    @Then("{string} ödeme hata mesajını görmeliyim")
    public void odemeHataMesajiniGormeliyim(String beklenenMesaj) {
        String gercek = baglam.odeme().hataMesajiniAl();
        assertTrue(gercek.contains(beklenenMesaj),
                "Hata mesajı '" + beklenenMesaj + "' içermeliydi ama şuydu: '" + gercek + "'");
    }
}

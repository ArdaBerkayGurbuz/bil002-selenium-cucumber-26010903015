package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.ui.support.TestContext;

/**
 * detay.feature için adım tanımları: ürün detay sayfasının listedeki bilgilerle tutarlılığı.
 * Locator yok; yalnızca InventoryPage ve ProductDetailPage metotları çağrılır.
 */
public class DetayAdimlari {

    private final TestContext baglam;
    private String listedekiFiyat;

    public DetayAdimlari(TestContext baglam) {
        this.baglam = baglam;
    }

    // Listedeki fiyat, detaya geçmeden önce okunur; sonraki adımda karşılaştırılır.
    @When("{string} ürününün adına tıklarım")
    public void urununAdinaTiklarim(String urunAdi) {
        listedekiFiyat = baglam.urunler().listeFiyati(urunAdi);
        baglam.urunler().urunDetayinaGit(urunAdi);
    }

    @Then("detay sayfasında ürün adı {string} ve fiyatı listedeki fiyatla aynı olmalı")
    public void detayAdiVeFiyatiAyniOlmali(String beklenenAd) {
        assertEquals(beklenenAd, baglam.urunDetay().urunAdiniAl(), "Detay sayfasındaki ürün adı");
        assertEquals(listedekiFiyat, baglam.urunDetay().fiyatiAl(), "Detay fiyatı listedeki fiyatla aynı olmalı");
    }

    @Then("ürünler sayfasına geri dönebilmeliyim")
    public void urunlerSayfasinaGeriDonebilmeliyim() {
        baglam.urunDetay().listeyeDon();
        assertTrue(baglam.urunler().yuklendiMi(), "Geri dönünce ürünler sayfası açılmalıydı");
    }
}

package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.ui.support.TestContext;

/**
 * sepet.feature ve odeme.feature için ortak sepet adımları (ürün ekleme, sepet sayfası, ürün çıkarma).
 * Locator yok; yalnızca InventoryPage ve CartPage metotları çağrılır.
 */
public class SepetAdimlari {

    private final TestContext baglam;

    public SepetAdimlari(TestContext baglam) {
        this.baglam = baglam;
    }

    // Ön koşul biçimi ("eklemişim") ve eylem biçimi ("eklerim") aynı sayfa eylemini çağırır.
    @Given("{string} ürününü sepete eklemişim")
    public void urunuSepeteEklemisim(String urunAdi) {
        baglam.urunler().urunuSepeteEkle(urunAdi);
    }

    @Given("sepet sayfasındayım")
    public void sepetSayfasindayim() {
        baglam.urunler().sepeteGit();
        baglam.sepet().yuklenmesiniBekle();
    }

    @When("{string} ürününü sepete eklerim")
    public void urunuSepeteEklerim(String urunAdi) {
        baglam.urunler().urunuSepeteEkle(urunAdi);
    }

    @When("sepet sayfasına giderim")
    public void sepetSayfasinaGiderim() {
        baglam.urunler().sepeteGit();
        baglam.sepet().yuklenmesiniBekle();
    }

    @When("{string} ürününü sepetten çıkarırım")
    public void urunuSepettenCikaririm(String urunAdi) {
        baglam.sepet().urunuCikar(urunAdi);
    }

    @Then("sepet rozetinde {int} ürün görünmeli")
    public void sepetRozetindeUrunGorunmeli(int beklenenSayi) {
        assertEquals(beklenenSayi, baglam.urunler().sepetRozetiSayisi(), "Sepet rozetindeki ürün sayısı");
    }

    @Then("sepet sayfasında {string} ürünü listelenmeli")
    public void sepetteUrunListelenmeli(String urunAdi) {
        List<String> adlar = baglam.sepet().urunAdlari();
        assertTrue(adlar.contains(urunAdi), "Sepette '" + urunAdi + "' olmalıydı; sepet: " + adlar);
    }

    @Then("sepet sayfasında {int} ürün listelenmeli")
    public void sepetteUrunSayisiOlmali(int beklenenSayi) {
        assertEquals(beklenenSayi, baglam.sepet().urunAdlari().size(), "Sepetteki ürün sayısı");
    }

    @Then("sepet boş olmalı")
    public void sepetBosOlmali() {
        assertTrue(baglam.sepet().sepetBosMu(), "Ürün çıkarıldıktan sonra sepet boş olmalıydı");
    }
}

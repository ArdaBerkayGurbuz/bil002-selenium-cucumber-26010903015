package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.ui.support.TestContext;

/**
 * giris.feature için adım tanımları. Bu sınıf tarayıcıyı doğrudan sürmez ve locator içermez;
 * her şeyi sayfa nesnelerinin (LoginPage, InventoryPage) metotları üzerinden yapar (Page Object Model).
 * "kullanıcısı ile giriş yapmış durumdayım" adımı sepet ve ödeme senaryolarında da ortak kullanılır.
 */
public class GirisAdimlari {

    // Demo sitenin herkese açık ortak şifresi (https://www.saucedemo.com giriş sayfasında yazar).
    private static final String DEMO_SIFRE = "secret_sauce";

    private final TestContext baglam;

    public GirisAdimlari(TestContext baglam) {
        this.baglam = baglam;
    }

    @Given("giriş sayfasındayım")
    public void girisSayfasindayim() {
        baglam.giris().ac();
    }

    // Ortak ön koşul: giriş sayfasını açar, giriş yapar ve ürünler sayfasının geldiğini doğrular.
    @Given("{string} kullanıcısı ile giriş yapmış durumdayım")
    public void girisYapmisDurumdayim(String kullaniciAdi) {
        baglam.giris().ac();
        baglam.giris().girisYap(kullaniciAdi, DEMO_SIFRE);
        assertTrue(baglam.urunler().yuklendiMi(), "Giriş sonrası ürünler sayfası açılmalıydı");
    }

    @When("{string} kullanıcı adı ve {string} şifresi ile giriş yaparım")
    public void girisYaparim(String kullaniciAdi, String sifre) {
        baglam.giris().girisYap(kullaniciAdi, sifre);
    }

    @When("menüden çıkış yaparım")
    public void cikisYaparim() {
        baglam.urunler().cikisYap();
    }

    @Then("ürünler sayfasını görmeliyim")
    public void urunlerSayfasiniGormeliyim() {
        assertTrue(baglam.urunler().yuklendiMi(), "Ürünler sayfası (Products) görünmeliydi");
    }

    @Then("{string} hata mesajını görmeliyim")
    public void hataMesajiniGormeliyim(String beklenenMesaj) {
        String gercek = baglam.giris().hataMesajiniAl();
        assertTrue(gercek.contains(beklenenMesaj),
                "Hata mesajı '" + beklenenMesaj + "' içermeliydi ama şuydu: '" + gercek + "'");
    }

    @Then("giriş sayfasına dönmeliyim")
    public void girisSayfasinaDonmeliyim() {
        assertTrue(baglam.giris().girisFormuGorunuyorMu(), "Çıkıştan sonra giriş formu görünmeliydi");
    }
}

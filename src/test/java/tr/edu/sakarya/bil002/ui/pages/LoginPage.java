package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Giriş sayfası (https://www.saucedemo.com/). Bu sayfanın öğeleri ve eylemleri yalnızca burada tanımlıdır;
 * adım tanımları (stepdefs) bu sınıfın metotlarını çağırır, doğrudan locator kullanmaz.
 */
public class LoginPage extends BasePage {

    private static final String ADRES = "https://www.saucedemo.com/";

    // Locator'lar: sitenin sabit id ve data-test özniteliklerine dayanır (CSS sınıflarından daha kararlıdır).
    private static final By KULLANICI_ADI = By.id("user-name");
    private static final By SIFRE = By.id("password");
    private static final By GIRIS_BUTONU = By.id("login-button");
    private static final By HATA_MESAJI = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    /** Giriş sayfasını açar ve form alanının yüklenmesini bekler. */
    public void ac() {
        driver.get(ADRES);
        gorunurBekle(KULLANICI_ADI);
    }

    /** Kullanıcı adı ve şifreyi yazıp giriş düğmesine basar. */
    public void girisYap(String kullaniciAdi, String sifre) {
        yaz(KULLANICI_ADI, kullaniciAdi);
        yaz(SIFRE, sifre);
        tikla(GIRIS_BUTONU);
    }

    /** Ekranda görünen hata mesajının metnini döndürür. */
    public String hataMesajiniAl() {
        return metinAl(HATA_MESAJI);
    }

    /** Giriş formu görünüyorsa (yani kullanıcı giriş sayfasındaysa) true döner. */
    public boolean girisFormuGorunuyorMu() {
        return gorunurMu(GIRIS_BUTONU);
    }
}

package tr.edu.sakarya.bil002.ui.pages;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Tüm sayfa sınıflarının atası. Bekleme (wait) mantığı BURADA toplanır:
 * Thread.sleep KULLANILMAZ; her etkileşimden önce WebDriverWait + ExpectedConditions ile öğenin
 * hazır olması beklenir. Böylece testler hem hızlı (gereksiz bekleme yok) hem kararlı (erken tıklama yok) olur.
 */
public abstract class BasePage {

    private static final Duration BEKLEME_SURESI = Duration.ofSeconds(10);

    protected final WebDriver driver;
    protected final WebDriverWait bekle;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.bekle = new WebDriverWait(driver, BEKLEME_SURESI);
    }

    /** Öğe sayfada görünür olana kadar bekler ve öğeyi döndürür. */
    protected WebElement gorunurBekle(By konum) {
        return bekle.until(ExpectedConditions.visibilityOfElementLocated(konum));
    }

    /** Öğe tıklanabilir olana kadar bekler ve tıklar. */
    protected void tikla(By konum) {
        bekle.until(ExpectedConditions.elementToBeClickable(konum)).click();
    }

    /** Alanı temizleyip metni yazar (boş metin verilirse alan boş bırakılır). */
    protected void yaz(By konum, String metin) {
        WebElement alan = gorunurBekle(konum);
        alan.clear();
        if (metin != null && !metin.isEmpty()) {
            alan.sendKeys(metin);
        }
    }

    /** Öğe görünür olana kadar bekler ve metnini döndürür. */
    protected String metinAl(By konum) {
        return gorunurBekle(konum).getText();
    }

    /** Birden fazla öğenin en az biri yüklenene kadar bekler ve hepsini döndürür. */
    protected List<WebElement> hepsiniBekle(By konum) {
        return bekle.until(ExpectedConditions.presenceOfAllElementsLocatedBy(konum));
    }

    /**
     * Eşleşen tüm öğelerin metinlerini döndürür. Sayfa o sırada yeniden çizilirse (stale element) okuma
     * baştan denenir; böylece öğe referansı bayatlasa bile test kararlı kalır.
     */
    protected List<String> metinleriAl(By konum) {
        return bekle.ignoring(StaleElementReferenceException.class).until(d -> {
            List<WebElement> ogeler = d.findElements(konum);
            if (ogeler.isEmpty()) {
                return null;
            }
            return ogeler.stream().map(WebElement::getText).collect(Collectors.toList());
        });
    }

    /** Öğe görünür hale gelirse true, süre dolarsa false döner (öğenin yokluğu beklenen durumlar için). */
    protected boolean gorunurMu(By konum) {
        try {
            gorunurBekle(konum);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /** Öğe kaybolana (veya hiç yoksa) true döner; sepet rozeti gibi "yok olmasını" beklediğimiz öğeler için. */
    protected boolean kaybolduMu(By konum) {
        return bekle.until(ExpectedConditions.invisibilityOfElementLocated(konum));
    }

    /** Adres çubuğundaki URL belirtilen metni içerene kadar bekler. */
    protected void urlBekle(String parca) {
        bekle.until(ExpectedConditions.urlContains(parca));
    }
}

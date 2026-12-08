package tr.edu.sakarya.bil002.ui.support;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Chrome tarayıcısını oluşturan fabrika sınıfı.
 * Sürücü (chromedriver) dosyasını Selenium Manager kendiliğinden indirir; elle indirmeye gerek yoktur.
 */
public final class DriverFactory {

    private DriverFactory() {
    }

    /** Yeni bir Chrome oturumu açar. -Dheadless=true verilirse pencere göstermeden (CI için) çalışır. */
    public static WebDriver olustur() {
        ChromeOptions secenekler = new ChromeOptions();

        // Headless (pencerisiz) mod: GitHub Actions gibi ekranı olmayan ortamlar için.
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            secenekler.addArguments("--headless=new");
        }
        secenekler.addArguments("--window-size=1920,1080", "--incognito", "--disable-notifications",
                "--disable-dev-shm-usage", "--no-sandbox");

        // Chrome'un "şifrenizi kaydedin / şifre sızdı" açılır pencereleri testleri bozmasın diye kapatılır.
        Map<String, Object> tercihler = new HashMap<>();
        tercihler.put("credentials_enable_service", false);
        tercihler.put("profile.password_manager_enabled", false);
        tercihler.put("profile.password_manager_leak_detection", false);
        secenekler.setExperimentalOption("prefs", tercihler);

        return new ChromeDriver(secenekler);
    }
}

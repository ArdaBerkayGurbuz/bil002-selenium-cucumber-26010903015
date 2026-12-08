package tr.edu.sakarya.bil002.ui.hooks;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import tr.edu.sakarya.bil002.ui.support.TestContext;

/**
 * Cucumber kancaları (hooks): her senaryodan SONRA çalışır.
 *  - Senaryo başarısızsa ekran görüntüsü alır (rapora eklenir + target/screenshots altına kaydedilir),
 *  - Her durumda tarayıcıyı kapatır (bir senaryonun artığı sonrakini etkilemesin).
 * Tarayıcının açılması TestContext'in oluşturulmasıyla (senaryo başında) otomatik olur.
 */
public class Hooks {

    private final TestContext baglam;

    // PicoContainer, senaryoya özel TestContext nesnesini buraya verir.
    public Hooks(TestContext baglam) {
        this.baglam = baglam;
    }

    @After
    public void senaryoSonrasi(Scenario senaryo) {
        try {
            if (senaryo.isFailed()) {
                ekranGoruntusuAl(senaryo);
            }
        } finally {
            baglam.kapat();
        }
    }

    private void ekranGoruntusuAl(Scenario senaryo) {
        byte[] png = ((TakesScreenshot) baglam.driver()).getScreenshotAs(OutputType.BYTES);
        // Cucumber HTML raporuna görüntüyü ekler.
        senaryo.attach(png, "image/png", senaryo.getName());
        // Aynı görüntüyü diske de kaydeder (dosya adında geçersiz karakterler temizlenir).
        String dosyaAdi = senaryo.getName().replaceAll("[^a-zA-Z0-9ğüşıöçĞÜŞİÖÇ._-]", "_") + ".png";
        try {
            Path klasor = Paths.get("target", "screenshots");
            Files.createDirectories(klasor);
            Files.write(klasor.resolve(dosyaAdi), png);
        } catch (IOException e) {
            System.err.println("Ekran görüntüsü kaydedilemedi: " + e.getMessage());
        }
    }
}

# BIL 002 — Kısım 2: Selenium + Cucumber ile Web Otomasyonu

[![UI Testleri](https://github.com/ArdaBerkayGurbuz/bil002-selenium-cucumber-26010903015/actions/workflows/ci.yml/badge.svg)](https://github.com/ArdaBerkayGurbuz/bil002-selenium-cucumber-26010903015/actions/workflows/ci.yml)

Sakarya Uygulamalı Bilimler Üniversitesi — BIL 002 Yazılım Doğrulama ve Sınama dönem projesi, Kısım 2.
Öğrenci: Arda Berkay Gürbüz — 26010903015. (Kısım 1 deposu: `bil002-bankaccount--26010903015-`.)

## Seçilen site ve neden

**https://www.saucedemo.com** — otomasyon eğitimi için tasarlanmış, herkese açık ve kararlı bir demo mağaza.
Giriş, ürün listeleme, sepet ve ödeme akışı sunduğu için tek sitede birden fazla sayfa ve işlev sınanabiliyor.
Yalnızca sitenin yayımladığı demo hesaplar kullanılır (`standard_user`, `locked_out_user`); gerçek kişisel
hesap, CAPTCHA veya gerçek ödeme yoktur. Siteye yük bindirilmez: toplam 19 kısa senaryo çalışır.

## Test edilen akışlar

| Akış | Sayfalar | Feature dosyası |
|------|----------|-----------------|
| Kullanıcı girişi ve çıkışı | Giriş sayfası → Ürünler sayfası | `giris.feature` |
| Ürünleri sepete ekleme/çıkarma | Ürünler sayfası → Sepet sayfası | `sepet.feature` |
| Ödeme akışı ve vazgeçme | Sepet → Ödeme bilgileri → Sipariş özeti → Tamamlandı / İptal | `odeme.feature` |
| Sipariş özeti tutar hesabı | Sepet → Ödeme bilgileri → Sipariş özeti | `odeme_ozeti.feature` |
| Ürün detay sayfası | Ürünler sayfası → Ürün detayı → Ürünler sayfası | `detay.feature` |

## Yapı (Page Object Model)

```
src/test/java/tr/edu/sakarya/bil002/ui/
├── pages/      BasePage (tüm WebDriverWait/ExpectedConditions mantığı), LoginPage, InventoryPage, ProductDetailPage, CartPage, CheckoutPage
├── stepdefs/   GirisAdimlari, SepetAdimlari, OdemeAdimlari, DetayAdimlari (locator içermez; yalnızca page metotlarını çağırır)
├── hooks/      Hooks (senaryo sonrası: hata varsa ekran görüntüsü + tarayıcıyı kapat)
├── support/    DriverFactory (Chrome seçenekleri, -Dheadless), TestContext (senaryo boyunca paylaşılan tarayıcı)
└── runner/     CucumberTestRunner (@Suite + @SelectClasspathResource("features"))
src/test/resources/features/   giris.feature, sepet.feature, odeme.feature, odeme_ozeti.feature, detay.feature
```

Bekleme stratejisi: `Thread.sleep` hiç kullanılmaz. Her etkileşim `BasePage` içindeki `WebDriverWait` +
`ExpectedConditions` (görünürlük, tıklanabilirlik, URL, kaybolma) ile korunur.

## Çalıştırma

Gereksinimler: Java 17, Maven 3.8+, Chrome. (Sürücüyü Selenium Manager kendisi indirir.)

```bash
mvn test                      # tarayıcı penceresi açılır
mvn test -Dheadless=true      # pencere açmadan (CI) çalışır
```

Çıktılar: konsolda `pretty` biçiminde senaryo adımları; `target/cucumber.html` (HTML rapor);
başarısız senaryolarda `target/screenshots/*.png` ekran görüntüsü.

## Senaryolar

| Feature | Senaryo | Pozitif/Negatif | Scenario Outline |
|---------|---------|-----------------|------------------|
| giris.feature | 6 (1 + 4 örnek + 1) | pozitif 2, negatif 4 | Evet (4 örnek) |
| sepet.feature | 6 (1 + 3 örnek + 2) | pozitif 5, karşıt akış 1 | Evet (3 örnek) |
| odeme.feature | 5 (1 + 3 örnek + 1) | pozitif 1, negatif 3, alternatif akış 1 | Evet (3 örnek) |
| odeme_ozeti.feature | 1 | pozitif 1 (tutar hesabı) | Hayır |
| detay.feature | 1 | pozitif 1 (tutarlılık) | Hayır |

Toplam: 5 feature dosyası, 19 senaryo (Scenario Outline örnekleri ayrı sayılarak).

# Akış: ürün listesi -> ürün detay sayfası -> listeye dönüş
# Sayfa nesneleri: InventoryPage, ProductDetailPage | Adımlar: GirisAdimlari.java, DetayAdimlari.java

Feature: Ürün Detay Sayfası
  Mağaza müşterisi olarak bir ürünün detayına bakınca listedeki bilgilerin aynısını görmek istiyorum.

  # Tutarlılık: listedeki ad ve fiyat, detay sayfasında değişmeden görünür; geri düğmesi listeye döner.
  Scenario: Ürün detay sayfası listedeki ad ve fiyatla aynıdır
    Given "standard_user" kullanıcısı ile giriş yapmış durumdayım
    When "Sauce Labs Bike Light" ürününün adına tıklarım
    Then detay sayfasında ürün adı "Sauce Labs Bike Light" ve fiyatı listedeki fiyatla aynı olmalı
    And ürünler sayfasına geri dönebilmeliyim

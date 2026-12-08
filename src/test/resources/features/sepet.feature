# Akış: ürünler sayfası -> sepet sayfası (iki farklı sayfa/işlev)
# Sayfa nesneleri: InventoryPage, CartPage | Adımlar: GirisAdimlari.java, SepetAdimlari.java

Feature: Alışveriş Sepeti
  Mağaza müşterisi olarak ürünleri sepete ekleyip çıkarabilmek istiyorum.

  Background:
    Given "standard_user" kullanıcısı ile giriş yapmış durumdayım

  # Pozitif: tek ürün eklenir, rozet güncellenir ve ürün sepet sayfasında listelenir.
  Scenario: Ürün sepete eklenir
    When "Sauce Labs Backpack" ürününü sepete eklerim
    Then sepet rozetinde 1 ürün görünmeli
    When sepet sayfasına giderim
    Then sepet sayfasında "Sauce Labs Backpack" ürünü listelenmeli

  # Pozitif ve veri güdümlü: farklı ürünler aynı şablonla sepete eklenir.
  Scenario Outline: Farklı ürünler sepete eklenir
    When "<urun>" ürününü sepete eklerim
    And sepet sayfasına giderim
    Then sepet sayfasında "<urun>" ürünü listelenmeli

    Examples:
      | urun                    |
      | Sauce Labs Bike Light   |
      | Sauce Labs Bolt T-Shirt |
      | Sauce Labs Onesie       |

  # Pozitif: iki ürün eklenince rozet 2 gösterir ve sepette 2 ürün vardır.
  Scenario: Birden fazla ürün sepete eklenir
    When "Sauce Labs Backpack" ürününü sepete eklerim
    And "Sauce Labs Bike Light" ürününü sepete eklerim
    Then sepet rozetinde 2 ürün görünmeli
    When sepet sayfasına giderim
    Then sepet sayfasında 2 ürün listelenmeli

  # Negatif/karşıt akış: eklenen ürün sepetten çıkarılınca sepet boşalır.
  Scenario: Sepetten ürün çıkarılır
    Given "Sauce Labs Onesie" ürününü sepete eklemişim
    When sepet sayfasına giderim
    And "Sauce Labs Onesie" ürününü sepetten çıkarırım
    Then sepet boş olmalı

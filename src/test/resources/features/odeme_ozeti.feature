# Akış: iki ürünlü sepet -> ödeme bilgileri -> sipariş özeti (tutar hesabı doğrulanır, sipariş tamamlanmaz)
# Sayfa nesneleri: InventoryPage, CartPage, CheckoutPage | Adımlar: SepetAdimlari.java, OdemeAdimlari.java

Feature: Sipariş Özeti Tutarları
  Mağaza müşterisi olarak sipariş özetindeki tutarların doğru hesaplandığından emin olmak istiyorum.

  Background:
    Given "standard_user" kullanıcısı ile giriş yapmış durumdayım
    And "Sauce Labs Backpack" ürününü sepete eklemişim
    And "Sauce Labs Bike Light" ürününü sepete eklemişim
    And sepet sayfasındayım

  # Hesaplama doğrulaması: beklenen tutarlar sabit yazılmaz, sayfadaki fiyatlardan kodda hesaplanır.
  Scenario: Sipariş özetinde ara toplam ve vergi toplamı doğru hesaplanır
    When ödeme adımına geçip "Arda" adı, "Gürbüz" soyadı ve "54000" posta kodu ile bilgileri girerim
    Then sipariş özetinde ara toplam ürün fiyatlarının toplamına eşit olmalı
    And sipariş özetinde toplam tutar ara toplam ile verginin toplamına eşit olmalı

# Akış: sepet sayfası -> ödeme bilgileri -> sipariş özeti -> sipariş tamamlandı (gerçek ödeme yok, demo site)
# Sayfa nesneleri: CartPage, CheckoutPage | Adımlar: SepetAdimlari.java, OdemeAdimlari.java

Feature: Ödeme Akışı
  Mağaza müşterisi olarak sepetimdeki ürünler için bilgilerimi girip siparişimi tamamlamak istiyorum.

  Background:
    Given "standard_user" kullanıcısı ile giriş yapmış durumdayım
    And "Sauce Labs Backpack" ürününü sepete eklemişim
    And sepet sayfasındayım

  # Pozitif: geçerli bilgilerle sipariş uçtan uca tamamlanır.
  Scenario: Geçerli bilgilerle sipariş tamamlanır
    When ödeme adımına geçip "Arda" adı, "Gürbüz" soyadı ve "54000" posta kodu ile bilgileri girerim
    And siparişi onaylarım
    Then "Thank you for your order!" sipariş tamamlandı mesajını görmeliyim

  # Negatif ve veri güdümlü: eksik zorunlu alan, ilgili hata mesajıyla reddedilir.
  Scenario Outline: Eksik bilgilerle ödeme adımı ilerlemez
    When ödeme adımına geçip "<ad>" adı, "<soyad>" soyadı ve "<posta>" posta kodu ile bilgileri girerim
    Then "<mesaj>" ödeme hata mesajını görmeliyim

    Examples:
      | ad   | soyad  | posta | mesaj                   |
      |      | Gürbüz | 54000 | First Name is required  |
      | Arda |        | 54000 | Last Name is required   |
      | Arda | Gürbüz |       | Postal Code is required |

  # Alternatif akış: müşteri bilgi sayfasından vazgeçer, sepet ve ürün korunur.
  Scenario: Ödeme adımından vazgeçilince sepete dönülür ve ürün korunur
    When ödeme bilgi sayfasını açarım
    And ödemeden vazgeçerim
    Then sepet sayfasına dönmüş olmalıyım
    And sepet sayfasında "Sauce Labs Backpack" ürünü listelenmeli

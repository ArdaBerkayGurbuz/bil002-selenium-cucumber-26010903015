# Test edilen site: https://www.saucedemo.com (demo hesaplar sitenin giriş sayfasında yayımlanmıştır)
# Sayfa nesneleri: LoginPage, InventoryPage | Adımlar: GirisAdimlari.java

Feature: Kullanıcı Girişi
  Mağaza müşterisi olarak sisteme giriş yapabilmek istiyorum,
  geçersiz bilgilerde ise nedenini anlatan bir hata mesajı görmek istiyorum.

  # Pozitif senaryo: geçerli demo hesabıyla giriş.
  Scenario: Geçerli kullanıcı başarıyla giriş yapar
    Given giriş sayfasındayım
    When "standard_user" kullanıcı adı ve "secret_sauce" şifresi ile giriş yaparım
    Then ürünler sayfasını görmeliyim

  # Negatif ve veri güdümlü senaryo: dört farklı hatalı giriş tek şablonla sınanır.
  Scenario Outline: Geçersiz bilgilerle giriş reddedilir
    Given giriş sayfasındayım
    When "<kullanici>" kullanıcı adı ve "<sifre>" şifresi ile giriş yaparım
    Then "<mesaj>" hata mesajını görmeliyim

    Examples:
      | kullanici       | sifre         | mesaj                                                       |
      | locked_out_user | secret_sauce  | Sorry, this user has been locked out.                       |
      | standard_user   | yanlis_sifre  | Username and password do not match any user in this service |
      |                 | secret_sauce  | Username is required                                        |
      | standard_user   |               | Password is required                                        |

  # Pozitif senaryo: giriş yapan kullanıcı menüden çıkış yapabilir.
  Scenario: Giriş yapan kullanıcı çıkış yapabilir
    Given "standard_user" kullanıcısı ile giriş yapmış durumdayım
    When menüden çıkış yaparım
    Then giriş sayfasına dönmeliyim

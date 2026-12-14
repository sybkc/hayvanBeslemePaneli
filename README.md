# Otonom Hayvan Besleme Paneli

Java Swing kullanılarak geliştirilmiş masaüstü besleme takip uygulaması. Evcil hayvanın günlük öğünlerini, haznedeki mama miktarını, porsiyon sapmalarını ve gün sonu tüketim özetini tek bir arayüz üzerinden takip etmeyi sağlar.

## Özellikler

- **Kurulum Ekranı (`GirisEkrani`):** Hayvan adı, başlangıç hazne miktarı (0g dahil), öğün başı porsiyon, günlük öğün sayısı ve mama türü (Kuru, Yaş, Karma) ayarları.
- **Canlı Öğün Takibi (`OgunTakipEkrani`):** Öğün bazında tüketim kaydı, hazneden otomatik mama düşümü ve öğün sırasında ara mama ekleme (`+ Mama Ekle`).
- **Uyarı ve Hata Yönetimi:** Hazne boş/yetersiz uyarısı, porsiyondan eksik/fazla tüketim bildirimi ve geçersiz veri girişlerine karşı modal diyaloglar.
- **Gün Sonu Özeti:** Tüm öğünler tamamlandığında toplam hedef/tüketim, eksik ve fazla tüketim sayıları ile kalan hazne miktarının özeti.

## Kullanılan Teknolojiler

- **Dil:** Java
- **Arayüz:** Java Swing & AWT (`BorderLayout`, `GridLayout`, özel stil ve modal diyalog yardımcı metotları)

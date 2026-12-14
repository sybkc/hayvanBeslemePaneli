import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class hayvanBeslemePaneli {

    //tema (yapay zekadan alındı.)
    private static final Color RENK_ARKA_PLAN   = new Color(246, 244, 238);
    private static final Color RENK_KART        = new Color(255, 255, 255);
    private static final Color RENK_UST_SERIT   = new Color(46, 90, 68);
    private static final Color RENK_ANA_BUTON   = new Color(56, 118, 86);
    private static final Color RENK_IKINCI_BUTON= new Color(217, 130, 43);  //  (mama ekleme)
    private static final Color RENK_UYARI       = new Color(195, 100, 15);  // Uyarı rengi
    private static final Color RENK_HATA        = new Color(185, 35, 35);   // Hata rengi
    private static final Color RENK_BILGI       = new Color(46, 90, 68);    // Bilgi rengi
    private static final Color RENK_KENARLIK    = new Color(218, 214, 202); // Yumuşak kart çerçevesi
    private static final Color RENK_METIN_KOYU  = new Color(45, 52, 48);
    private static final Color RENK_METIN_SOLUK = new Color(105, 112, 108); // Yardımcı açıklama metni

    private static final Font FONT_BASLIK       = new Font("SansSerif", Font.BOLD, 16);
    private static final Font FONT_ALT_BASLIK   = new Font("SansSerif", Font.PLAIN, 12);
    private static final Font FONT_ETIKET       = new Font("SansSerif", Font.BOLD, 12);
    private static final Font FONT_ICERIK       = new Font("SansSerif", Font.PLAIN, 13);
    private static final Font FONT_BUTON        = new Font("SansSerif", Font.BOLD, 12);

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GirisEkrani().setVisible(true)); // arayüzün bozulmasını önler
    }

    // Ortak stil yardımcı metotları
    private static void metinKutusuStille(JTextField alan) {
        alan.setFont(FONT_ICERIK);
        alan.setForeground(RENK_METIN_KOYU);
        alan.setBackground(Color.WHITE);
        alan.setBorder(new CompoundBorder(
                new LineBorder(RENK_KENARLIK, 1, true),
                new EmptyBorder(5, 8, 5, 8)
        ));
    }

    private static void butonStille(JButton buton, Color arkaPlan) {
        buton.setFont(FONT_BUTON);
        buton.setBackground(arkaPlan);
        buton.setForeground(Color.WHITE);
        buton.setFocusPainted(false); //tıklanınca oluşan kesikli odak çizgisini kapatır.
        buton.setOpaque(true); // rengi opak yapar
        buton.setBorderPainted(false);//varsayılan kenarlıkları gizler.
        buton.setCursor(new Cursor(Cursor.HAND_CURSOR));//fare üzerinde gelince imleecin şeklini el işareti yapar.
        buton.setBorder(new EmptyBorder(8, 14, 8, 14));//iç boşluklar.
    }

    private static JPanel ustBaslikOlustur(String baslik, String altBaslik, Color seritRengi) { //üst baslık metodu
        JPanel ustPanel = new JPanel(new GridLayout(2, 1, 0, 2));
        ustPanel.setBackground(seritRengi);
        ustPanel.setBorder(new EmptyBorder(12, 16, 12, 16));
//panel oluştur + renk ver + iç boşluklar oluştur.
        JLabel lblBaslik = new JLabel(baslik);
        lblBaslik.setFont(FONT_BASLIK);// baslik yazısını oluştur
        lblBaslik.setForeground(Color.WHITE);//yazıyı beyaz yap.

        JLabel lblAlt = new JLabel(altBaslik);
        lblAlt.setFont(FONT_ALT_BASLIK);
        lblAlt.setForeground(new Color(235, 242, 237));// alt başlığın rengi

        ustPanel.add(lblBaslik);
        ustPanel.add(lblAlt);
        return ustPanel;
        // iki yazıyı da ekler üst paneli geri döndürür.
    }

    private static void temaliMesajGoster(Component sahip, String baslik, String mesaj, String tur) {  // kendi tasarımına uygun uyarı/mesaj gönderme
        Color vurguRengi;
        String sembol;

        if ("HATA".equals(tur)) { // eğer hata mesajı varsa vurgu rengini renk hata yap.
            vurguRengi = RENK_HATA;
            sembol = "!";
        } else if ("UYARI".equals(tur)) {
            vurguRengi = RENK_UYARI;
            sembol = "!";
        } else {
            vurguRengi = RENK_BILGI;
            sembol = "i";
        }

        Window parentWindow = sahip instanceof Window ? (Window) sahip : SwingUtilities.getWindowAncestor(sahip);
        JDialog dialog = new JDialog(parentWindow, baslik, Dialog.ModalityType.APPLICATION_MODAL);
        //Hangi pencerenin üstünde açılacağını bul, o başlıkla küçük bir pencere oluştur ve kapatılmadan arkaya geçilmesini engelle.
        dialog.setLayout(new BorderLayout(12, 12));
        dialog.getContentPane().setBackground(RENK_ARKA_PLAN);
        ((JComponent) dialog.getContentPane()).setBorder(new EmptyBorder(18, 20, 16, 20));// boşluk verme

        String[] satirlar = mesaj.split("\n"); // \n'den sonra alt alta yazdırır.

        JPanel icerikPanel = new JPanel(new BorderLayout(14, 0));//burdan
        icerikPanel.setBackground(RENK_ARKA_PLAN);
        JPanel simgePanel = new JPanel(new BorderLayout());
        simgePanel.setBackground(RENK_ARKA_PLAN);
        JLabel lblUnlem = new JLabel(sembol);
        lblUnlem.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblUnlem.setForeground(vurguRengi);
        simgePanel.add(lblUnlem, BorderLayout.CENTER);
        icerikPanel.add(simgePanel, BorderLayout.WEST); //sol tarafa 24 punto kalınlığında alan aç ve içeriye ünlemi yada i yi ekle.

        JPanel satirlarPanel = new JPanel(new GridLayout(satirlar.length, 1, 0, 4));//burdan
        satirlarPanel.setBackground(RENK_ARKA_PLAN);

        for (String satir : satirlar) {
            JLabel lblSatir = new JLabel(satir);
            lblSatir.setFont(new Font("SansSerif", Font.BOLD, 14));
            lblSatir.setForeground(RENK_METIN_KOYU);
            satirlarPanel.add(lblSatir);
        }
        icerikPanel.add(satirlarPanel, BorderLayout.CENTER);// az önce bölünen her parçayı satır satır ekrana yazar.

        JPanel altButonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        altButonPanel.setBackground(RENK_ARKA_PLAN);

        JButton btnTamam = new JButton("Tamam"); // mesaj görünen yerlerdeki butonların renk ayarlaması
        butonStille(btnTamam, vurguRengi);
        btnTamam.addActionListener(e -> dialog.dispose());
        altButonPanel.add(btnTamam);

        dialog.add(icerikPanel, BorderLayout.CENTER);//burdan
        dialog.add(altButonPanel, BorderLayout.SOUTH);

        dialog.pack();
        dialog.setSize(Math.max(410, dialog.getWidth() + 24), Math.max(175, dialog.getHeight() + 12));
        dialog.setLocationRelativeTo(sahip);
        dialog.setVisible(true);//Panelleri pencereye yerleştirir, boyutu içeriğe göre hesaplayıp en az 410x175 olacak şekilde ayarlar, ilgili pencerenin ortasında konumlandırır ve gösterir.
    }

    // Gün sonu özetini düzenli satırlarla gösteren özel pencere
    private static void gunSonuOzetPenceresiGoster(
            Component sahip,
            String hayvanAdi,
            String mamaTuru,
            int hedeflenenMama,
            int toplamYenen,
            String eksikOzetSatiri,
            String fazlaOzetSatiri,
            int hazneMama
    ) {
        Window parentWindow = sahip instanceof Window ? (Window) sahip : SwingUtilities.getWindowAncestor(sahip);
        JDialog dialog = new JDialog(parentWindow, "Gün Sonu Özeti", Dialog.ModalityType.APPLICATION_MODAL);
        dialog.setLayout(new BorderLayout(12, 12));
        dialog.getContentPane().setBackground(RENK_ARKA_PLAN);
        ((JComponent) dialog.getContentPane()).setBorder(new EmptyBorder(18, 20, 16, 20));// gün özetini dialog kutusu olarak ver.

        JPanel icerikPanel = new JPanel(new BorderLayout(14, 0));//burdan
        icerikPanel.setBackground(RENK_ARKA_PLAN);

        JPanel simgePanel = new JPanel(new BorderLayout());
        simgePanel.setBackground(RENK_ARKA_PLAN);
        JLabel lblBilgi = new JLabel("i");
        lblBilgi.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblBilgi.setForeground(RENK_BILGI);
        simgePanel.add(lblBilgi, BorderLayout.CENTER);
        icerikPanel.add(simgePanel, BorderLayout.WEST); //sol tarafa bilgi renginde "i" simgesi koyar.

        String[] satirlar = {
                "Hayvan: " + hayvanAdi + " (" + mamaTuru + ")",
                "Yemesi gereken toplam mama: " + hedeflenenMama + "g",
                "Bugün yediği toplam mama: " + toplamYenen + "g",
                eksikOzetSatiri,
                fazlaOzetSatiri,
                "Haznede kalan mama: " + hazneMama + "g"// özet penceresinde görünecek 6 satırlık bilgi sekmesini hazırlar.
        };

        JPanel satirlarPanel = new JPanel(new GridLayout(satirlar.length, 1, 0, 5));
        satirlarPanel.setBackground(RENK_ARKA_PLAN);

        for (String satir : satirlar) {
            JLabel lblSatir = new JLabel(satir);
            lblSatir.setFont(new Font("SansSerif", Font.BOLD, 14));
            lblSatir.setForeground(RENK_METIN_KOYU);
            satirlarPanel.add(lblSatir);
        }
        icerikPanel.add(satirlarPanel, BorderLayout.CENTER);//her özet satırını alt alta yerleştirir.

        JPanel altButonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        altButonPanel.setBackground(RENK_ARKA_PLAN);

        JButton btnTamam = new JButton("Tamam");
        butonStille(btnTamam, RENK_BILGI);
        btnTamam.addActionListener(e -> dialog.dispose());
        altButonPanel.add(btnTamam);//koyu yeşil tamam butonu ekler.

        dialog.add(icerikPanel, BorderLayout.CENTER);
        dialog.add(altButonPanel, BorderLayout.SOUTH);

        dialog.pack();
        dialog.setSize(Math.max(430, dialog.getWidth() + 24), Math.max(240, dialog.getHeight() + 14));//pencereyi boyutlandırır.
        dialog.setLocationRelativeTo(sahip);
        dialog.setVisible(true);// görünür yapar.
    }

    static class GirisEkrani extends JFrame { // giriş ekranına girilmesi gereken bilgiler (1. ekran)
        private JTextField txtHayvanAdi;
        private JTextField txtHazneMama;
        private JTextField txtPorsiyon;
        private JTextField txtOgunSayisi;
        private JRadioButton rbKuruMama;
        private JRadioButton rbYasMama;
        private JRadioButton rbKarmaMama;

        public GirisEkrani() {
            setTitle("Otonom Hayvan Besleme Paneli - Kurulum");
            setSize(490, 410);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);

            JPanel disCerceve = new JPanel(new BorderLayout());
            disCerceve.setBackground(RENK_ARKA_PLAN);

            disCerceve.add(
                    ustBaslikOlustur("Otonom Hayvan Besleme Paneli", "Günlük besleme planı ve hazne başlangıç ayarları", RENK_UST_SERIT),// üst şeridi ayrıma/koyma
                    BorderLayout.NORTH
            );

            JPanel formKart = new JPanel(new GridLayout(5, 2, 10, 12));// ne nerde olacak ayarlama
            formKart.setBackground(RENK_KART);
            formKart.setBorder(new CompoundBorder(
                    new LineBorder(RENK_KENARLIK, 1, true),
                    new EmptyBorder(16, 16, 16, 16)
            ));

            txtHayvanAdi = new JTextField();
            txtHazneMama = new JTextField();
            txtPorsiyon = new JTextField();
            txtOgunSayisi = new JTextField();

            metinKutusuStille(txtHayvanAdi);
            metinKutusuStille(txtHazneMama);
            metinKutusuStille(txtPorsiyon);
            metinKutusuStille(txtOgunSayisi);  // hepsinde aynı stili uygula

            rbKuruMama = new JRadioButton("Kuru");
            rbYasMama = new JRadioButton("Yaş");
            rbKarmaMama = new JRadioButton("Karma");

            for (JRadioButton rb : new JRadioButton[]{rbKuruMama, rbYasMama, rbKarmaMama}) {
                rb.setBackground(RENK_KART);
                rb.setForeground(RENK_METIN_KOYU);
                rb.setFont(FONT_ALT_BASLIK);
                rb.setFocusPainted(false);
            }

            ButtonGroup mamaGrubu = new ButtonGroup();
            mamaGrubu.add(rbKuruMama);
            mamaGrubu.add(rbYasMama);
            mamaGrubu.add(rbKarmaMama);

            JPanel mamaPanel = new JPanel(new GridLayout(1, 3, 4, 4));//radiobuttonları tek sıra halinde dizer
            mamaPanel.setBackground(RENK_KART);
            mamaPanel.add(rbKuruMama);
            mamaPanel.add(rbYasMama);
            mamaPanel.add(rbKarmaMama);

            JLabel lbl1 = new JLabel("Hayvanın Adı:");
            JLabel lbl2 = new JLabel("Haznedeki Mevcut Mama (g):");
            JLabel lbl3 = new JLabel("Bir Öğündeki Porsiyon (g):");
            JLabel lbl4 = new JLabel("Günlük Öğün Sayısı:");
            JLabel lbl5 = new JLabel("Mama Türü Seçimi:");

            for (JLabel lbl : new JLabel[]{lbl1, lbl2, lbl3, lbl4, lbl5}) {
                lbl.setFont(FONT_ETIKET);
                lbl.setForeground(RENK_METIN_KOYU);
            }

            formKart.add(lbl1);
            formKart.add(txtHayvanAdi);
            formKart.add(lbl2);
            formKart.add(txtHazneMama);
            formKart.add(lbl3);
            formKart.add(txtPorsiyon);
            formKart.add(lbl4);
            formKart.add(txtOgunSayisi);
            formKart.add(lbl5);
            formKart.add(mamaPanel);
// form kartı formun içindeki beyaz yerler
            JPanel ortaSarmalayici = new JPanel(new BorderLayout());
            ortaSarmalayici.setBackground(RENK_ARKA_PLAN);
            ortaSarmalayici.setBorder(new EmptyBorder(14, 16, 8, 16));
            ortaSarmalayici.add(formKart, BorderLayout.CENTER);//Form kartının etrafında krem arka planlı dış boşluk bırakır.

            JPanel altPanel = new JPanel(new BorderLayout(10, 0));
            altPanel.setBackground(RENK_ARKA_PLAN);
            altPanel.setBorder(new EmptyBorder(6, 16, 16, 16));

            JLabel lblBilgi = new JLabel("Not: Hazneye 0g da girebilirsiniz.");
            lblBilgi.setFont(FONT_ALT_BASLIK);
            lblBilgi.setForeground(RENK_METIN_SOLUK);

            JButton btnBasla = new JButton("Öğün Takibine Geç →");
            butonStille(btnBasla, RENK_ANA_BUTON);

            altPanel.add(lblBilgi, BorderLayout.WEST);
            altPanel.add(btnBasla, BorderLayout.EAST);

            disCerceve.add(ortaSarmalayici, BorderLayout.CENTER); //burdan
            disCerceve.add(altPanel, BorderLayout.SOUTH);

            add(disCerceve);

            btnBasla.addActionListener(e -> kurulumuOnaylaVeGec());//Orta ve alt panelleri ana çerçeveye ekler, çerçeveyi pencereye koyar ve butona basınca kurulumuOnaylaVeGec() metodunu çalıştırır.
        }

        private void kurulumuOnaylaVeGec() {
            String ad = txtHayvanAdi.getText().trim();
            if (ad.isEmpty()) {
                temaliMesajGoster(this, "Uyarı", "Lütfen hayvanın adını giriniz!", "UYARI");
                return;
            }
            try {
                int hazneMama = Integer.parseInt(txtHazneMama.getText().trim());
                int porsiyon = Integer.parseInt(txtPorsiyon.getText().trim());
                int ogunSayisi = Integer.parseInt(txtOgunSayisi.getText().trim());

                if (hazneMama < 0 || porsiyon <= 0 || ogunSayisi <= 0) {
                    temaliMesajGoster(
                            this,
                            "Hata",
                            "Hazne 0 veya üzeri; porsiyon ve öğün sayısı ise 1 veya üzeri olmalıdır!",
                            "HATA"
                    );
                    return;
                }

                String mamaTuru = rbKuruMama.isSelected() ? "Kuru Mama"
                        : rbYasMama.isSelected() ? "Yaş Mama" : "Karma";

                OgunTakipEkrani takipEkrani = new OgunTakipEkrani(ad, mamaTuru, hazneMama, porsiyon, ogunSayisi);
                takipEkrani.setVisible(true);
                dispose();

            } catch (NumberFormatException ex) {
                temaliMesajGoster(this, "Hata", "Lütfen geçerli tam sayı değerler giriniz!", "HATA");
            }
        }
    }

    static class OgunTakipEkrani extends JFrame { // 2. ekran
        private String hayvanAdi;
        private String mamaTuru;
        private int porsiyon;
        private int toplamOgun;

        private int mevcutOgun = 1;
        private int hazneMama;
        private int toplamYenen = 0;

        private int toplamEksikMama = 0;
        private int eksikOgunSayisi = 0;
        private int toplamFazlaMama = 0;
        private int fazlaOgunSayisi = 0;

        private boolean gunTamamlandi = false; // true olursa gün biter.

        private JLabel lblOgunBaslik;
        private JLabel lblHazne;
        private JLabel lblSoru;
        private JLabel lblUyari;

        private JTextField txtYenenMiktar;
        private JButton btnKaydetVeIlerle;

        private JTextField txtMamaEkle;
        private JButton btnMamaEkle;

        public OgunTakipEkrani(String hayvanAdi, String mamaTuru, int baslangicHazne, int porsiyon, int toplamOgun) {
            this.hayvanAdi = hayvanAdi;
            this.mamaTuru = mamaTuru;
            this.hazneMama = baslangicHazne;
            this.porsiyon = porsiyon;
            this.toplamOgun = toplamOgun;

            setTitle("Öğün Takibi - " + hayvanAdi + " (" + mamaTuru + ")");
            setSize(560, 415);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);

            JPanel disPanel = new JPanel(new BorderLayout());
            disPanel.setBackground(RENK_ARKA_PLAN);

            disPanel.add(
                    ustBaslikOlustur(
                            "Canlı Besleme Kontrol Paneli — " + hayvanAdi,
                            "Seçilen Mama Türü: " + mamaTuru + "  |  Hedef Porsiyon: " + porsiyon + "g",
                            RENK_UST_SERIT
                    ),
                    BorderLayout.NORTH //En üste (NORTH) koyu yeşil başlık şeridini koyar; içinde hayvan adı, mama türü ve hedef porsiyon yazar.
            );

            JPanel ortaAlan = new JPanel(new GridLayout(2, 1, 10, 12));
            ortaAlan.setBackground(RENK_ARKA_PLAN);
            ortaAlan.setBorder(new EmptyBorder(14, 16, 10, 16));
// üsteki beyaz yer =durum kartı
            JPanel durumKarti = new JPanel(new GridLayout(3, 1, 4, 4));
            durumKarti.setBackground(RENK_KART);
            durumKarti.setBorder(new CompoundBorder(
                    new LineBorder(RENK_KENARLIK, 1, true),
                    new EmptyBorder(12, 14, 12, 14)
            ));

            lblOgunBaslik = new JLabel("", SwingConstants.CENTER);
            lblOgunBaslik.setFont(FONT_BASLIK);
            lblOgunBaslik.setForeground(RENK_UST_SERIT);

            lblHazne = new JLabel("", SwingConstants.CENTER);
            lblHazne.setFont(FONT_ICERIK);
            lblHazne.setForeground(RENK_METIN_KOYU);

            lblSoru = new JLabel("", SwingConstants.CENTER);
            lblSoru.setFont(FONT_ETIKET);
            lblSoru.setForeground(RENK_METIN_SOLUK);

            durumKarti.add(lblOgunBaslik);
            durumKarti.add(lblHazne);
            durumKarti.add(lblSoru);

            JPanel islemKarti = new JPanel(new GridLayout(2, 1, 6, 8));
            islemKarti.setBackground(RENK_KART);
            islemKarti.setBorder(new CompoundBorder(
                    new LineBorder(RENK_KENARLIK, 1, true),
                    new EmptyBorder(10, 14, 10, 14)
            ));

            JPanel yenenPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 2));
            yenenPanel.setBackground(RENK_KART);
            JLabel lblYenenEtiket = new JLabel("Yenen Miktar (g):");
            lblYenenEtiket.setFont(FONT_ETIKET);
            lblYenenEtiket.setForeground(RENK_METIN_KOYU);
            txtYenenMiktar = new JTextField(8);
            metinKutusuStille(txtYenenMiktar);
            btnKaydetVeIlerle = new JButton("Öğünü Tamamla");
            butonStille(btnKaydetVeIlerle, RENK_ANA_BUTON);
            yenenPanel.add(lblYenenEtiket);
            yenenPanel.add(txtYenenMiktar);
            yenenPanel.add(btnKaydetVeIlerle);

            JPanel eklemePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 2));
            eklemePanel.setBackground(RENK_KART);
            JLabel lblEkleEtiket = new JLabel("Hazneye Ekle (g):");
            lblEkleEtiket.setFont(FONT_ETIKET);
            lblEkleEtiket.setForeground(RENK_METIN_KOYU);
            txtMamaEkle = new JTextField(8);
            metinKutusuStille(txtMamaEkle);
            btnMamaEkle = new JButton("+ Mama Ekle");
            butonStille(btnMamaEkle, RENK_IKINCI_BUTON);
            eklemePanel.add(lblEkleEtiket);
            eklemePanel.add(txtMamaEkle);
            eklemePanel.add(btnMamaEkle);

            islemKarti.add(yenenPanel);
            islemKarti.add(eklemePanel);

            ortaAlan.add(durumKarti);
            ortaAlan.add(islemKarti);

            JPanel altPanel = new JPanel(new BorderLayout());
            altPanel.setBackground(RENK_KART);
            altPanel.setBorder(new CompoundBorder(
                    new EmptyBorder(0, 16, 14, 16),
                    new CompoundBorder(
                            new LineBorder(RENK_KENARLIK, 1, true),
                            new EmptyBorder(8, 12, 8, 12)
                    )
            ));

            lblUyari = new JLabel("", SwingConstants.CENTER);
            lblUyari.setFont(FONT_ETIKET);
            altPanel.add(lblUyari, BorderLayout.CENTER);

            disPanel.add(ortaAlan, BorderLayout.CENTER);
            disPanel.add(altPanel, BorderLayout.SOUTH);

            add(disPanel);

            ogunEkraniniGuncelle(true, null);

            btnKaydetVeIlerle.addActionListener(e -> ogunuIsle());
            btnMamaEkle.addActionListener(e -> hazneyeMamaEkle());
        }

        private void ogunEkraniniGuncelle(boolean pencereUyarisiGoster, String ekMesaj) {
            if (gunTamamlandi) {
                return;
            }
            int maxBuOgun = hazneMama;
            lblOgunBaslik.setText(mevcutOgun + ". Öğün / " + toplamOgun);
            lblHazne.setText("Haznedeki Mama: " + hazneMama + "g   •   Porsiyon: " + porsiyon + "g");
            lblSoru.setText(hayvanAdi + " bu öğünde kaç gram yedi? (0 - " + maxBuOgun + "g)");
            txtYenenMiktar.setText("");
            txtYenenMiktar.requestFocus();

            hazneDurumunuKontrolEt(pencereUyarisiGoster, ekMesaj);
        }

        private void hazneDurumunuKontrolEt(boolean pencereUyarisiGoster, String ekMesaj) {
            String hazneMesaji = null;
            Color renk = new Color(36, 115, 65);
            String durumMetni = "Durum: Haznedeki mama porsiyon için yeterli.";

            if (hazneMama == 0) {
                hazneMesaji = "Uyarı: Hazne 0g, mama eklemelisiniz!";
                renk = RENK_HATA;
                durumMetni = hazneMesaji;
            } else if (hazneMama < porsiyon) {
                hazneMesaji = "Uyarı: Haznedeki mama porsiyondan az, mama eklemelisiniz!";
                renk = RENK_UYARI;
                durumMetni = hazneMesaji;
            }

            if (ekMesaj != null && !ekMesaj.isEmpty()) {
                lblUyari.setForeground(RENK_UYARI);
                lblUyari.setText(ekMesaj);
            } else {
                lblUyari.setForeground(renk);
                lblUyari.setText(durumMetni);
            }

            if (pencereUyarisiGoster && hazneMesaji != null) {
                temaliMesajGoster(this, "Mama Uyarısı", hazneMesaji, "UYARI");
            }
        }

        private void hazneyeMamaEkle() {
            if (gunTamamlandi) {
                temaliMesajGoster(this, "Bilgi", "Gün tamamlandı.", "BILGI");
                return;
            }

            try {
                int eklenecek = Integer.parseInt(txtMamaEkle.getText().trim());
                if (eklenecek <= 0) {
                    temaliMesajGoster(this, "Uyarı", "0'dan büyük bir değer giriniz!", "UYARI");
                    return;
                }

                hazneMama += eklenecek;
                txtMamaEkle.setText("");
                ogunEkraniniGuncelle(false, null);
                lblUyari.setText("+" + eklenecek + "g eklendi. " + lblUyari.getText());

            } catch (NumberFormatException ex) {
                temaliMesajGoster(this, "Hata", "Geçerli bir tam sayı giriniz!", "HATA");
            }
        }

        private void ogunuIsle() {
            if (gunTamamlandi) {
                return;
            }

            int maxBuOgun = hazneMama;

            try {
                int yenen = Integer.parseInt(txtYenenMiktar.getText().trim());

                if (yenen < 0 || yenen > maxBuOgun) {
                    temaliMesajGoster(
                            this,
                            "Geçersiz Miktar",
                            "0 ile " + maxBuOgun + "g arasında bir değer giriniz!",
                            "UYARI"
                    );
                    return;
                }

                hazneMama -= yenen;
                toplamYenen += yenen;

                String sapmaMesaji = null;
                if (yenen < porsiyon) {
                    int eksikMiktar = porsiyon - yenen;
                    toplamEksikMama += eksikMiktar;
                    eksikOgunSayisi++;
                    sapmaMesaji = "Hayvan porsiyonundan az yedi! (" + eksikMiktar + "g eksik)";
                    temaliMesajGoster(this, "Porsiyon Uyarısı", sapmaMesaji, "UYARI");
                } else if (yenen > porsiyon) {
                    int fazlaMiktar = yenen - porsiyon;
                    toplamFazlaMama += fazlaMiktar;
                    fazlaOgunSayisi++;
                    sapmaMesaji = "Hayvan porsiyonundan fazla yedi! (" + fazlaMiktar + "g fazla)";
                    temaliMesajGoster(this, "Porsiyon Uyarısı", sapmaMesaji, "UYARI");
                }

                if (mevcutOgun < toplamOgun) {
                    mevcutOgun++;
                    ogunEkraniniGuncelle(true, sapmaMesaji);
                } else {
                    gunSonuOzetiniGoster(sapmaMesaji);
                }

            } catch (NumberFormatException ex) {
                temaliMesajGoster(this, "Hata", "Geçerli bir sayı giriniz!", "HATA");
            }
        }

        private void gunSonuOzetiniGoster(String sonMesaj) {
            gunTamamlandi = true;
            txtYenenMiktar.setEnabled(false);
            btnKaydetVeIlerle.setEnabled(false);
            txtMamaEkle.setEnabled(false);
            btnMamaEkle.setEnabled(false);

            int hedeflenenMama = toplamOgun * porsiyon;
            String eksikOzetSatiri = toplamEksikMama > 0
                    ? "Eksik tüketim: " + toplamEksikMama + "g (" + eksikOgunSayisi + " öğünde)"
                    : "Eksik tüketim: Yok";
            String fazlaOzetSatiri = toplamFazlaMama > 0
                    ? "Fazla tüketim: " + toplamFazlaMama + "g (" + fazlaOgunSayisi + " öğünde)"
                    : "Fazla tüketim: Yok";

            lblOgunBaslik.setText("Gün Sonu Özeti");
            lblHazne.setText("Hedef: " + hedeflenenMama + "g   •   Yediği: " + toplamYenen + "g   •   Kalan: " + hazneMama + "g");
            lblSoru.setText(eksikOzetSatiri + "   |   " + fazlaOzetSatiri);

            if (sonMesaj != null && !sonMesaj.isEmpty()) {
                lblUyari.setForeground(RENK_UYARI);
                lblUyari.setText(sonMesaj + " — Tüm öğünler tamamlandı.");
            } else {
                lblUyari.setForeground(new Color(36, 115, 65));
                lblUyari.setText("Tüm öğünler başarıyla tamamlandı.");
            }

            gunSonuOzetPenceresiGoster(
                    this,
                    hayvanAdi,
                    mamaTuru,
                    hedeflenenMama,
                    toplamYenen,
                    eksikOzetSatiri,
                    fazlaOzetSatiri,
                    hazneMama
            );
        }
    }
}

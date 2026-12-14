import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class hayvanBeslemePaneli {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GirisEkrani().setVisible(true)); //arayüzün bozulmasını önler
    }

    static class GirisEkrani extends JFrame { //giriş ekranına girilmesi gereken bilgiler.(1.ekran)
        private JTextField txtHayvanAdi;
        private JTextField txtHazneMama;
        private JTextField txtPorsiyon;
        private JTextField txtOgunSayisi;
        private JRadioButton rbKuruMama;
        private JRadioButton rbYasMama;
        private JRadioButton rbKarmaMama;

        public GirisEkrani() {
            setTitle("Hayvan Besleme Paneli"); // panelin sağ köşedeki adı.
            setSize(460, 330); // genişlik ve yükseklik
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);// çarpıya basıldığında kapansın.
            setLocationRelativeTo(null);//ortaya konumlandırır.

            JPanel anaPanel = new JPanel(new GridLayout(6, 2, 10, 10));//satır,sütun,yatay boşluk,dikey boşluk.
            anaPanel.setBorder(new EmptyBorder(15, 15, 15, 15));//üst,sol,alt,sağ.
// panelimde neler olacağını girdim.
            txtHayvanAdi = new JTextField();
            txtHazneMama = new JTextField();
            txtPorsiyon = new JTextField();
            txtOgunSayisi = new JTextField();

            rbKuruMama = new JRadioButton("Kuru Mama");
            rbYasMama = new JRadioButton("Yaş Mama");
            rbKarmaMama = new JRadioButton("Karma");

            ButtonGroup mamaGrubu = new ButtonGroup(); //radiobutton da tek bir seçim yapılabilmesi için bunu grupladım.
            mamaGrubu.add(rbKuruMama);
            mamaGrubu.add(rbYasMama);
            mamaGrubu.add(rbKarmaMama);

            JPanel mamaPanel = new JPanel(new GridLayout(1, 3, 4, 4));// form ekranına yeni panl açıp düzene getirfim.
            mamaPanel.add(rbKuruMama);
            mamaPanel.add(rbYasMama);
            mamaPanel.add(rbKarmaMama);

            JButton btnBasla = new JButton("Öğünlere Geç");//buton ekleme.
            JLabel lblBilgi = new JLabel("Hazneye 0g da girebilirsiniz.", SwingConstants.CENTER);//ortalamasını sağladı yazının.
//bilgiler girilmesi
            anaPanel.add(new JLabel("Hayvanın Adı:"));
            anaPanel.add(txtHayvanAdi);

            anaPanel.add(new JLabel("Haznedeki Mevcut Mama (g):"));
            anaPanel.add(txtHazneMama);

            anaPanel.add(new JLabel("Bir Öğündeki Porsiyon (g):"));
            anaPanel.add(txtPorsiyon);

            anaPanel.add(new JLabel("Günlük Öğün Sayısı:"));
            anaPanel.add(txtOgunSayisi);

            anaPanel.add(new JLabel("Mama Seçimi:"));
            anaPanel.add(mamaPanel);

            anaPanel.add(lblBilgi);
            anaPanel.add(btnBasla);

            add(anaPanel);

            btnBasla.addActionListener(e -> kurulumuOnaylaVeGec());// butona basınca "öğünlere geç" = kurulumuOnaylaVeGec paneline geçiş yap.
        }

        private void kurulumuOnaylaVeGec() {
            String ad = txtHayvanAdi.getText().trim();//trim()=boşlukları alma.
            if (ad.isEmpty()) { //hayvanın adını girmeden bir sonraki panele geçme.
                JOptionPane.showMessageDialog(this, "Lütfen hayvanın adını giriniz!", "Uyarı", JOptionPane.WARNING_MESSAGE);
                return;
            }
            // this önceden aldığımızı dile getirmek.
            try { // çevirme işlemleri
                int hazneMama = Integer.parseInt(txtHazneMama.getText().trim());
                int porsiyon = Integer.parseInt(txtPorsiyon.getText().trim());
                int ogunSayisi = Integer.parseInt(txtOgunSayisi.getText().trim());

                if (hazneMama < 0 || porsiyon <= 0 || ogunSayisi <= 0) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Hazne 0 veya üzeri; porsiyon ve öğün sayısı ise 1 veya üzeri olmalıdır!",
                            "Hata",
                            JOptionPane.ERROR_MESSAGE // girilen değerler anlamlı olmalıdır.
                    );
                    return;
                }

                String mamaTuru = rbKuruMama.isSelected() ? "Kuru Mama"
                        : rbYasMama.isSelected() ? "Yaş Mama" : "Karma";

                OgunTakipEkrani takipEkrani = new OgunTakipEkrani(ad, mamaTuru, hazneMama, porsiyon, ogunSayisi);
                takipEkrani.setVisible(true); //ikinci pencereyi oluştur ve ekranı görünür hale getir.
                dispose(); // giriş ekranını kapatıp yeni ekrana odaklanmamızı sağlar.(yazsam mı yazmasam mı?)

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Lütfen geçerli tam sayı değerler giriniz!", "Hata", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    static class OgunTakipEkrani extends JFrame {//2. ekran
        private String hayvanAdi;
        private String mamaTuru;
        private int porsiyon;
        private int toplamOgun;
        // nereden başlayacağını kodun doğru çalışması için 0 ve 1 ler atanır.
        private int mevcutOgun = 1;
        private int hazneMama;
        private int toplamYenen = 0;

        private int toplamEksikMama = 0;
        private int eksikOgunSayisi = 0;
        private int toplamFazlaMama = 0;
        private int fazlaOgunSayisi = 0;

        private boolean gunTamamlandi = false; // gün bitmedi.(false)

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
            setSize(520, 305);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);

            JPanel anaPanel = new JPanel(new GridLayout(5, 1, 8, 8));
            anaPanel.setBorder(new EmptyBorder(12, 15, 8, 15));

            lblOgunBaslik = new JLabel("", SwingConstants.CENTER);
            lblOgunBaslik.setFont(new Font("SansSerif", Font.BOLD, 16));

            lblHazne = new JLabel("", SwingConstants.CENTER);
            lblSoru = new JLabel("", SwingConstants.CENTER);

            JPanel yenenPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 2));
            txtYenenMiktar = new JTextField(8);
            btnKaydetVeIlerle = new JButton("Öğünü Tamamla");
            yenenPanel.add(new JLabel("Yenen (g):"));
            yenenPanel.add(txtYenenMiktar);
            yenenPanel.add(btnKaydetVeIlerle);

            JPanel eklemePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 2));
            txtMamaEkle = new JTextField(8);
            btnMamaEkle = new JButton("Hazneye Ekle");
            eklemePanel.add(new JLabel("Mama Ekle (g):"));
            eklemePanel.add(txtMamaEkle);
            eklemePanel.add(btnMamaEkle);

            lblUyari = new JLabel("", SwingConstants.CENTER);
            lblUyari.setFont(new Font("SansSerif", Font.BOLD, 12));

            anaPanel.add(lblOgunBaslik);
            anaPanel.add(lblHazne);
            anaPanel.add(lblSoru);
            anaPanel.add(yenenPanel);
            anaPanel.add(eklemePanel);

            JPanel altPanel = new JPanel(new BorderLayout());
            altPanel.setBorder(new EmptyBorder(4, 12, 10, 12));
            altPanel.add(lblUyari, BorderLayout.CENTER);

            JPanel disPanel = new JPanel(new BorderLayout(5, 5));
            disPanel.add(anaPanel, BorderLayout.CENTER);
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
            lblOgunBaslik.setText("--- " + mevcutOgun + ". Öğün / " + toplamOgun + " ---");
            lblHazne.setText("Haznedeki Mama: " + hazneMama + "g  |  Porsiyon: " + porsiyon + "g");
            lblSoru.setText(hayvanAdi + " bu öğünde kaç gram yedi? (0 - " + maxBuOgun + "g)");
            txtYenenMiktar.setText("");
            txtYenenMiktar.requestFocus();

            hazneDurumunuKontrolEt(pencereUyarisiGoster, ekMesaj);
        }

        private void hazneDurumunuKontrolEt(boolean pencereUyarisiGoster, String ekMesaj) {
            String hazneMesaji = null;
            Color renk = new Color(0, 110, 40);
            String durumMetni = "Haznedeki mama porsiyon için yeterli.";

            if (hazneMama == 0) {
                hazneMesaji = "Uyarı: Hazne 0g, mama eklemelisiniz!";
                renk = new Color(180, 0, 0);
                durumMetni = hazneMesaji;
            } else if (hazneMama < porsiyon) {
                hazneMesaji = "Uyarı: Haznedeki mama porsiyondan az, mama eklemelisiniz!";
                renk = new Color(180, 90, 0);
                durumMetni = hazneMesaji;
            }

            if (ekMesaj != null && !ekMesaj.isEmpty()) {
                lblUyari.setForeground(new Color(180, 90, 0));
                lblUyari.setText(ekMesaj);
            } else {
                lblUyari.setForeground(renk);
                lblUyari.setText(durumMetni);
            }

            if (pencereUyarisiGoster && hazneMesaji != null) {
                JOptionPane.showMessageDialog(this, hazneMesaji, "Mama Uyarısı", JOptionPane.WARNING_MESSAGE);
            }
        }

        private void hazneyeMamaEkle() {
            if (gunTamamlandi) {
                JOptionPane.showMessageDialog(this, "Gün tamamlandı.", "Bilgi", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            try {
                int eklenecek = Integer.parseInt(txtMamaEkle.getText().trim());
                if (eklenecek <= 0) {
                    JOptionPane.showMessageDialog(this, "0'dan büyük bir değer giriniz!", "Uyarı", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                hazneMama += eklenecek;
                txtMamaEkle.setText("");
                ogunEkraniniGuncelle(false, null);
                lblUyari.setText("+" + eklenecek + "g eklendi. " + lblUyari.getText());

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Geçerli bir tam sayı giriniz!", "Hata", JOptionPane.ERROR_MESSAGE);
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
                    JOptionPane.showMessageDialog(
                            this,
                            "0 ile " + maxBuOgun + "g arasında bir değer giriniz!",
                            "Geçersiz Miktar",
                            JOptionPane.WARNING_MESSAGE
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
                    JOptionPane.showMessageDialog(this, sapmaMesaji, "Uyarı", JOptionPane.WARNING_MESSAGE);
                } else if (yenen > porsiyon) {
                    int fazlaMiktar = yenen - porsiyon;
                    toplamFazlaMama += fazlaMiktar;
                    fazlaOgunSayisi++;
                    sapmaMesaji = "Hayvan porsiyonundan fazla yedi! (" + fazlaMiktar + "g fazla)";
                    JOptionPane.showMessageDialog(this, sapmaMesaji, "Uyarı", JOptionPane.WARNING_MESSAGE);
                }

                if (mevcutOgun < toplamOgun) {
                    mevcutOgun++;
                    ogunEkraniniGuncelle(true, sapmaMesaji);
                } else {
                    gunSonuOzetiniGoster(sapmaMesaji);
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Geçerli bir sayı giriniz!", "Hata", JOptionPane.ERROR_MESSAGE);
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

            lblOgunBaslik.setText("=== Gün Sonu Özeti ===");
            lblHazne.setText("Yemesi Gereken: " + hedeflenenMama + "g  |  Yediği: " + toplamYenen + "g  |  Kalan: " + hazneMama + "g");
            lblSoru.setText(eksikOzetSatiri + "  |  " + fazlaOzetSatiri);

            if (sonMesaj != null && !sonMesaj.isEmpty()) {
                lblUyari.setForeground(new Color(180, 90, 0));
                lblUyari.setText(sonMesaj + " - Tüm öğünler tamamlandı.");
            } else {
                lblUyari.setForeground(new Color(0, 90, 150));
                lblUyari.setText("Tüm öğünler tamamlandı.");
            }

            String ozet = "Hayvan: " + hayvanAdi + " (" + mamaTuru + ")\n"
                    + "Yemesi gereken toplam mama: " + hedeflenenMama + "g\n"
                    + "Bugün yediği toplam mama: " + toplamYenen + "g\n"
                    + eksikOzetSatiri + "\n"
                    + fazlaOzetSatiri + "\n"
                    + "Haznede kalan mama: " + hazneMama + "g";

            JOptionPane.showMessageDialog(this, ozet, "Gün Sonu Özeti", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
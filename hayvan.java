import java.util.Scanner;

public class hayvan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Hayvanın adını giriniz: ");
        String hayvanAdi = scanner.nextLine();

        System.out.print("Haznedeki mama miktarını (gram) giriniz: ");
        int hazneMama = scanner.nextInt();

        System.out.print("Bir öğünde verilmesi gereken porsiyon miktarını (gram) giriniz: ");
        int porsiyon = scanner.nextInt();

        System.out.print("Gün içinde kaç öğün besleme yapılacak?: ");
        int ogunSayisi = scanner.nextInt();

        int toplamYenilenMamaMiktari = 0;

        for (int i = 1; i <= ogunSayisi; i++) {
            System.out.println("\n--- " + i + ". Öğün ---");
            System.out.println("Haznedeki mevcut mama: " + hazneMama + "g");

            while (hazneMama < porsiyon) {
                System.out.println("Haznede yeterli mama yok! (Gereken porsiyon: " + porsiyon + "g, Haznede: " + hazneMama + "g)");
                System.out.print("Hazneye eklenecek mama miktarını giriniz (gram): ");
                int eklenecek = scanner.nextInt();
                if (eklenecek > 0) {
                    hazneMama += eklenecek;
                    System.out.println("Güncel hazne miktarı: " + hazneMama + "g");
                }
            }

            System.out.print(hayvanAdi + " bu öğünde kaç gram mama yedi? (0 - " + hazneMama + "): ");
            int yenenMama = scanner.nextInt();
            while (yenenMama < 0 || yenenMama > hazneMama) {
                System.out.println("Hata: 0 ile " + hazneMama + "g arasında bir değer giriniz!");
                System.out.print("Tekrar giriniz: ");
                yenenMama = scanner.nextInt();
            }

            if (yenenMama == 0) {
                System.out.println("UYARI: Hayvanınız öğününü yemedi!");
            } else if (yenenMama < porsiyon) {
                System.out.println("Bilgi: Hayvan porsiyondan az yedi (" + yenenMama + "g).");
            }

            hazneMama -= yenenMama;
            toplamYenilenMamaMiktari += yenenMama;

            System.out.println("Haznede kalan mama miktarı: " + hazneMama + "g");
        }

        System.out.println("\n=== Gün Sonu Özeti ===");
        System.out.println("Hayvan: " + hayvanAdi);
        System.out.println("Hayvanın bugün yediği toplam mama: " + toplamYenilenMamaMiktari + "g");
        System.out.println("Haznede kalan mama: " + hazneMama + "g");
    }
}

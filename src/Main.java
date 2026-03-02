//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Kutuphane kutuphane = new Kutuphane();

        while(true) {
            System.out.println("\n1- Kitap Ekle\n2- Kitap Listele\n3- Kitap Ödünç Al\n4- Çıkış");
            System.out.print("Seçiminiz: ");
            int secim = sc.nextInt();
            sc.nextLine(); // Enter tuşunu temizle

            switch(secim) {
                case 1 -> {
                    System.out.print("Kitap ismi: ");
                    String isim = sc.nextLine();
                    System.out.print("Yazar: ");
                    String yazar = sc.nextLine();
                    kutuphane.kitapEkle(new Kitap(isim, yazar));
                }
                case 2 -> kutuphane.kitapListele();
                case 3 -> {
                    System.out.print("Ödünç alınacak kitap ismi: ");
                    String isim = sc.nextLine();
                    kutuphane.oduncAl(isim);
                }
                case 4 -> {
                    System.out.println("Çıkış yapılıyor...");
                    return;
                }
                default -> System.out.println("Geçersiz seçim!");
            }
        }
    }
}
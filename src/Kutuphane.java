import java.util.ArrayList;
import java.util.Scanner;

public class Kutuphane {
    private ArrayList<Kitap> kitaplar;

    public Kutuphane() {
        kitaplar = new ArrayList<>();
    }

    public void kitapEkle(Kitap k) {
        kitaplar.add(k);
        System.out.println("Kitap eklendi: " + k.getIsim());
    }

    public void kitapListele() {
        if(kitaplar.isEmpty()) {
            System.out.println("Kütüphanede kitap yok!");
            return;
        }
        for(Kitap k : kitaplar) {
            System.out.println(k);
        }
    }

    public void oduncAl(String kitapIsmi) {
        for(Kitap k : kitaplar) {
            if(k.getIsim().equalsIgnoreCase(kitapIsmi)) {
                if(!k.isOduncAlindi()) {
                    k.setOduncAlindi(true);
                    System.out.println("Kitap ödünç alındı: " + k.getIsim());
                    return;
                } else {
                    System.out.println("Kitap zaten ödünç alınmış!");
                    return;
                }
            }
        }
        System.out.println("Kitap bulunamadı!");
    }
}

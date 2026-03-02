public class Kitap {
    private String isim;
    private String yazar;
    private boolean oduncAlindi;

    public Kitap(String isim, String yazar) {
        this.isim = isim;
        this.yazar = yazar;
        this.oduncAlindi = false;
    }

    // Getter ve Setter
    public String getIsim() { return isim; }
    public String getYazar() { return yazar; }
    public boolean isOduncAlindi() { return oduncAlindi; }
    public void setOduncAlindi(boolean durum) { this.oduncAlindi = durum; }

    @Override
    public String toString() {
        return "Kitap: " + isim + ", Yazar: " + yazar + ", Ödünç: " + (oduncAlindi ? "Evet" : "Hayır");
    }
}

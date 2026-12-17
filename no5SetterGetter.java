
package Tugas10;

class Produk5 {

    private String judul;
    private String penulis;

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }
}

class Komik5 extends Produk5 {

    private int jumlahHalaman;

    public void setJumlahHalaman(int jumlahHalaman) {
        this.jumlahHalaman = jumlahHalaman;
    }

    public int getJumlahHalaman() {
        return jumlahHalaman;
    }

    public void getInfoProduk() {

        System.out.println("Judul: " + getJudul());
        System.out.println("Penulis: " + getPenulis());
        System.out.println("Jumlah Halaman: " + getJumlahHalaman());
    }
}

class Games5 extends Produk5 {

    private String waktuMain;

    public void setWaktuMain(String waktuMain) {
        this.waktuMain = waktuMain;
    }

    public String getWaktuMain() {
        return waktuMain;
    }

    public void getInfoProduk() {

        System.out.println("Judul: " + getJudul());
        System.out.println("Penulis: " + getPenulis());
        System.out.println("Waktu Main: " + getWaktuMain());
    }
}

public class no5SetterGetter  {

    public static void main(String[] args) {

        Komik5 k = new Komik5();
        k.setJudul("One Piece");
        k.setPenulis("Eiichiro Oda");
        k.setJumlahHalaman(120);

        Games5 g = new Games5();
        g.setJudul("Mobile Legends");
        g.setPenulis("Moonton");
        g.setWaktuMain("2 Jam");

        System.out.println("\nData Komik:");
        k.getInfoProduk();

        System.out.println("\nData Games:");
        g.getInfoProduk();
    }
}


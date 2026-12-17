
package Tugas10;

abstract class Produk6 {

    private String judul;
    private String penulis;

    public Produk6(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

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

    public abstract void getInfoProduk();
}

class Komik6 extends Produk6 {

    private int jumlahHalaman;

    public Komik6(int jumlahHalaman,
                  String judul, String penulis) {

        super(judul, penulis);

        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public void getInfoProduk() {

        System.out.println("Judul: " + getJudul());
        System.out.println("Penulis: " + getPenulis());
        System.out.println("Jumlah Halaman: " + jumlahHalaman);
    }
}

class Games6 extends Produk6 {

    private String waktuMain;

    public Games6(String waktuMain,String judul, String penulis) {

        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public void getInfoProduk() {

        System.out.println("Judul: " + getJudul());
        System.out.println("Penulis: " + getPenulis());
        System.out.println("Waktu Main: " + waktuMain);
    }
}

public class no6Abstract {

    public static void main(String[] args) {

        Komik6 k = new Komik6(120, "One Piece", "Eiichiro Oda");
        Games6 g = new Games6("2 Jam", "Mobile Legends", "Moonton");

        System.out.println("\nData Komik:");
        k.getInfoProduk();

        System.out.println("\nData Games:");
        g.getInfoProduk();
    }
}




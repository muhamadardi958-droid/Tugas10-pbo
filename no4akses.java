
package Tugas10;


class Produk4 {


    protected String judul;
    protected String penulis;

    public void getInfoProduk() {
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
    }
}

class Komik4 extends Produk4 {

    private int jumlahHalaman;

    public Komik4(String judul, String penulis,
                  int jumlahHalaman) {

        this.judul = judul;
        this.penulis = penulis;

        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public void getInfoProduk() {

        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Jumlah Halaman: " + jumlahHalaman);
    }
}

class Games4 extends Produk4 {

    private String waktuMain;

    public Games4(String judul, String penulis,
                  String waktuMain) {

        this.judul = judul;
        this.penulis = penulis;
        this.waktuMain = waktuMain;
    }

    @Override
    public void getInfoProduk() {

        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Waktu Main: " + waktuMain);
    }
}

public class no4akses {

    public static void main(String[] args) {

        Komik4 k = new Komik4( "One Piece", "Eiichiro Oda", 120);      
        Games4 g = new Games4("Mobile Legends", "Moonton", "2 Jam");

        System.out.println("\nData Komik:");
        k.getInfoProduk();

        System.out.println("\nData Games:");
        g.getInfoProduk();
    }
}


 

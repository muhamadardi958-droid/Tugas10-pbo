
package Tugas10;

class Produk3 {

   
    String judul;
    String penulis;

    public void getInfoProduk() {
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
    }
}


class Komik3 extends Produk3 {

    
    int jumlahHalaman;


    public Komik3(String judul, String penulis,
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

class Games3 extends Produk3 {
    String waktuMain;

    public Games3(String judul, String penulis,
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

public class no3override{

    public static void main(String[] args) {

        Komik3 k = new Komik3(
                "One Piece", "Eiichiro Oda", 120);

        Games3 g = new Games3(
                "Mobile Legends", "Moonton", "2 Jam");

        System.out.println("\nData Komik:");
        k.getInfoProduk();

        System.out.println("\nData Games:");
        g.getInfoProduk();
    }
}




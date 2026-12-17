
package Tugas10;

interface InfoUniversitas {
    void tampilkanData();
}

class UniversitasCianjur implements InfoUniversitas {
    String namaUniversitas = "Universitas Suryakancana";
    String alamat = "Pasir Gede";
    String telepon = "08123-3210-3123";
    String provinsi = "Jawa Barat";
    String negara = "Indonesia";

    @Override
    public void tampilkanData() {
        System.out.println("     Data Universitas Cianjur  ");
        System.out.println("Nama Universitas : " + namaUniversitas);
        System.out.println("Alamat           : " + alamat);
        System.out.println("Telepon          : " + telepon);
        System.out.println("Provinsi         : " + provinsi);
        System.out.println("Negara           : " + negara);
    }
}
public class DataUniversitas {
        public static void main(String[] args) {
        InfoUniversitas univ = new UniversitasCianjur();
        univ.tampilkanData();
    }

}


package Tugas10;

class Kendaraan {

    String model;

    public void informasi() {
        System.out.println("Model: " + model);
    }
}

class Mobil extends Kendaraan {

    String nama;
    String jenis;

    public Mobil(String model, String nama, String jenis) {
        this.model = model;
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("Nama: " + nama);
        System.out.println("Model: " + model);
        System.out.println("Jenis: " + jenis);
    }
}

class Pesawat extends Kendaraan {

    String nama;
    String jenis;

    public Pesawat(String model, String nama, String jenis) {
        this.model = model;
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("Nama: " + nama);
        System.out.println("Model: " + model);
        System.out.println("Jenis: " + jenis);
    }
}

class KapalLaut extends Kendaraan {

    String nama;
    String jenis;

    public KapalLaut(String model, String nama, String jenis) {
        this.model = model;
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("Nama: " + nama);
        System.out.println("Model: " + model);
        System.out.println("Jenis: " + jenis);
    }
}

public class KendaraanMain {

    public static void main(String[] args) {
        System.out.println(" KENDARAAN ");

        Mobil m = new Mobil("Avanza Veloz", "Toyota", "Mobil Keluarga");

        Pesawat p = new Pesawat("Boeing 737", "Boeing", "Pesawat Penumpang");

        KapalLaut k = new KapalLaut("Kapal Ferry", "ASDP", "Kapal Penumpang");

        System.out.println("\nData Mobil:");
        m.informasi();

        System.out.println("\nData Pesawat:");
        p.informasi();

        System.out.println("\nData Kapal Laut:");
        k.informasi();
    }
}

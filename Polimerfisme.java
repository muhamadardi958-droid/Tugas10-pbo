
package Tugas10;

class Bentuk {
    double luas() {
        return 0;
    }
}

class PersegiPanjang extends Bentuk {
    double panjang;
    double lebar;

    PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    @Override
    double luas() {
        return panjang * lebar;
    }
}

class BujurSangkar extends Bentuk {
    double sisi;

    BujurSangkar(double sisi) {
        this.sisi = sisi;
    }

    @Override
    double luas() {
        return sisi * sisi;
    }
}

class Segitiga extends Bentuk {
    double alas;
    double tinggi;

    Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    @Override
    double luas() {
        return 0.5 * alas * tinggi;
    }
}

class Lingkaran extends Bentuk {
    double jariJari;

    Lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }

    @Override
    double luas() {
        return Math.PI * jariJari * jariJari;
    }
}

public class Polimerfisme {
    public static void main(String[] args) {
        Bentuk b1 = new PersegiPanjang(10, 5);
        Bentuk b2 = new BujurSangkar(6);
        Bentuk b3 = new Segitiga(8, 4);
        Bentuk b4 = new Lingkaran(7);

        System.out.println("Luas Persegi Panjang : " + b1.luas());
        System.out.println("Luas Bujur Sangkar   : " + b2.luas());
        System.out.println("Luas Segitiga        : " + b3.luas());
        System.out.println("Luas Lingkaran       : " + b4.luas());
    }
}


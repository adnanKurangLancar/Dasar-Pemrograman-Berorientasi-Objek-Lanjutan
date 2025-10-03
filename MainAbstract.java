// Abstract class: tidak bisa dibuat objek langsung
abstract class Kendaraan {
    protected String merek; // atribut merek kendaraan

    // Constructor untuk mengisi merek
    public Kendaraan(String merek) {
        this.merek = merek;
    }

    // Abstract method: hanya deklarasi, tidak ada isi
    // Harus di-override oleh class turunannya
    public abstract void bergerak();

    // Concrete method: punya isi (implementasi)
    public void info() {
        System.out.println("Merek kendaraan: " + merek);
    }
}

// Subclass Mobil (turunan dari Kendaraan)
class Mobil extends Kendaraan {
    public Mobil(String merek) {
        super(merek); // memanggil constructor superclass
    }

    // Override method bergerak()
    @Override
    public void bergerak() {
        System.out.println("Mobil " + merek + " bergerak di jalan raya");
    }
}

// Subclass Pesawat (turunan dari Kendaraan)
class Pesawat extends Kendaraan {
    public Pesawat(String merek) {
        super(merek); // memanggil constructor superclass
    }

    // Override method bergerak()
    @Override
    public void bergerak() {
        System.out.println("Pesawat " + merek + " terbang di udara");
    }
}

// Main class untuk menjalankan program
public class MainAbstract {
    public static void main(String[] args) {
        // Membuat objek Mobil dan Pesawat
        Kendaraan k1 = new Mobil("Toyota");
        Kendaraan k2 = new Pesawat("Boeing");

        // Memanggil method info() dan bergerak()
        k1.info();       // Merek kendaraan: Toyota
        k1.bergerak();   // Mobil Toyota bergerak di jalan raya

        k2.info();       // Merek kendaraan: Boeing
        k2.bergerak();   // Pesawat Boeing terbang di udara
    }
}

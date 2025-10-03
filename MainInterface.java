// Interface Hewan: berisi kontrak method suara()
interface Hewan {
    void suara(); // Abstract method (otomatis public & abstract)
}

// Interface Mamalia: berisi kontrak method menyusui()
interface Mamalia {
    void menyusui(); // Abstract method
}

// Class Anjing mengimplementasi 2 interface sekaligus
class Anjing implements Hewan, Mamalia {
    // Implementasi method dari interface Hewan
    @Override
    public void suara() {
        System.out.println("Anjing menggonggong: Guk Guk!");
    }

    // Implementasi method dari interface Mamalia
    @Override
    public void menyusui() {
        System.out.println("Anjing menyusui anak-anaknya");
    }
}

// Main class untuk menjalankan program
public class MainInterface {
    public static void main(String[] args) {
        // Membuat objek Anjing
        Anjing a = new Anjing();

        // Memanggil method yang diimplementasi dari interface
        a.suara();     // Output: Anjing menggonggong: Guk Guk!
        a.menyusui();  // Output: Anjing menyusui anak-anaknya
    }
}

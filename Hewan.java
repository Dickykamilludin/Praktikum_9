
package Pertemuan9;

public class Hewan {
   String jenis;

    Hewan(String jenis) {
        this.jenis = jenis;
    }

    void tampilkan() {
        System.out.println(jenis);
    }
}

class BerkakiDua extends Hewan {
    BerkakiDua() {
        super("hewan berkaki dua");
    }
}

class BerkakiEnam extends Hewan {
    BerkakiEnam() {
        super("hewan berkaki enam");
    }
}

class BerkakiEmpat extends Hewan {
    BerkakiEmpat() {
        super("hewan berkaki empat");
    }
}

class BerkakiDelapan extends Hewan {
    BerkakiDelapan() {
        super("hewan berkaki delapan");
    }
}

 class Main1 {
    public static void main(String[] args) {
        System.out.println("Macam-macam hewan:");
        new BerkakiDua().tampilkan();
        new BerkakiEnam().tampilkan();
        new BerkakiEmpat().tampilkan();
        new BerkakiDelapan().tampilkan();

        System.out.println("\nContoh hewan:");
        System.out.println("- hewan berkaki dua: kangguru, ayam, bebek, dll");
        System.out.println("- hewan berkaki enam: capung, nyamuk, kupu-kupu, dll");
        System.out.println("- hewan berkaki empat: kucing, anjing, kuda, dll");
        System.out.println("- hewan berkaki delapan: kepiting, belalang, laba-laba, dll");
    } 
}

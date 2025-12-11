
package Pertemuan9;

public class Main {
   public static void main(String[] args) {

        // ====================== SOAL 1 ======================
        System.out.println("========== SOAL 1 ==========");
        BerkakiDua k2 = new BerkakiDua();
        BerkakiEnam k6 = new BerkakiEnam();
        BerkakiEmpat k4 = new BerkakiEmpat();
        BerkakiDelapan k8 = new BerkakiDelapan();

        System.out.println("Macam-macam hewan:");
        k2.tampilkan();
        k6.tampilkan();
        k4.tampilkan();
        k8.tampilkan();

        System.out.println("\nContoh hewan:");
        System.out.println("- hewan berkaki dua: kangguru, ayam, bebek, dll");
        System.out.println("- hewan berkaki enam: capung, nyamuk, kupu-kupu, dll");
        System.out.println("- hewan berkaki empat: kucing, anjing, kuda, dll");
        System.out.println("- hewan berkaki delapan: kepiting, belalang, laba-laba, dll");

        System.out.println("");


        // ====================== SOAL 2 ======================
        System.out.println("========== SOAL 2 ==========");
        Segitiga s = new Segitiga(20, 40);

        System.out.println("Diketahui:");
        System.out.println("1. Alas: " + s.alas);
        System.out.println("2. Tinggi: " + s.tinggi);
        System.out.println("Luas Segitiga: " + s.hitungLuas());

        System.out.println("");


        // ====================== SOAL 3 ======================
        System.out.println("========== SOAL 3 ==========");
        Kubus k = new Kubus(15);

        System.out.println("Volume Kubus: " + k.hitungVolume());

        System.out.println("");


        // ====================== SOAL 4 ======================
        System.out.println("========== SOAL 4 ==========");
        Kucing h1 = new Kucing("Blacky");

        h1.makan();
        System.out.println(h1.display());

        System.out.println("");


        // ====================== SOAL 5 ======================
        System.out.println("========== SOAL 5 ==========");
        Komik komik1 = new Komik("Naruto", "Masashi Kishimoto");
        Games game1 = new Games("GTA V", "Rockstar");

        System.out.println("---- KOMIK ----");
        System.out.println(komik1.getInfoProduk());

        System.out.println("---- GAMES ----");
        System.out.println(game1.getInfoProduk());

        System.out.println("");


        // ====================== SOAL 6 ======================
        System.out.println("========== SOAL 6 ==========");
        Komik2 komik2 = new Komik2(200, "One Piece", "Eiichiro Oda");
        Games2 game2 = new Games2(50, "Minecraft", "Mojang");

        System.out.println("---- KOMIK ----");
        System.out.println(komik2.getInfoProduk());

        System.out.println("---- GAMES ----");
        System.out.println(game2.getInfoProduk());

        System.out.println("");
    }  
}

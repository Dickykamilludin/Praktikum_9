package Pertemuan9;

class Produk2 {
    String judul;
    String penulis;

    Produk2(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}

class Komik2 extends Produk2 {
    int jumlahHalaman;

    Komik2(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    String getInfoProduk() {
        return "Komik: " + judul + " | Penulis: " + penulis +
               " | Halaman: " + jumlahHalaman;
    }
}

class Games2 extends Produk2 {
    int waktuMain;

    Games2(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    String getInfoProduk() {
        return "Game: " + judul + " | Developer: " + penulis +
               " | Waktu Main: " + waktuMain + " jam";
    }
}

public class Main6 {
    public static void main(String[] args) {
        Komik2 kom = new Komik2(200, "One Piece", "Oda");
        Games2 gam = new Games2(50, "Minecraft", "Mojang");

        System.out.println(kom.getInfoProduk());
        System.out.println(gam.getInfoProduk());
    }
}

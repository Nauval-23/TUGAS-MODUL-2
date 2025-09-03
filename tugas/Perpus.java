/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas;

/**
 *
 * @author Hp
 */
// Class Buku
class Buku {
    String judul;
    String penulis;

    // Konstruktor Buku
    Buku(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}

// Class Perpustakaan
class Perpustakaan {
    String nama;
    Buku[] koleksi;   // Aggregation: Perpustakaan HAS-A Buku
    int jumlahBuku;

    Perpustakaan(String nama, int kapasitas) {
        this.nama = nama;
        this.koleksi = new Buku[kapasitas];
        this.jumlahBuku = 0;
    }

    void tambahBuku(Buku b) {
        if (jumlahBuku < koleksi.length) {
            koleksi[jumlahBuku] = b;
            jumlahBuku++;
        } else {
            System.out.println("Koleksi penuh, tidak bisa menambah buku lagi!");
        }
    }

    void tampilkanBuku() {
        System.out.println("Perpustakaan " + nama + " memiliki koleksi:");
        for (int i = 0; i < jumlahBuku; i++) {
            System.out.println("- " + koleksi[i].judul + " oleh " + koleksi[i].penulis);
        }
    }
}

// Main class
public class Perpus {
    public static void main(String[] args) {
        Perpustakaan perpus = new Perpustakaan("Perpustakaan Kota", 5);

        Buku b1 = new Buku("Laskar Pelangi", "Andrea Hirata");
        Buku b2 = new Buku("Bumi Manusia", "Pramoedya Ananta Toer");
        Buku b3 = new Buku("Negeri 5 Menara", "Ahmad Fuadi");

        perpus.tambahBuku(b1);
        perpus.tambahBuku(b2);
        perpus.tambahBuku(b3);

        perpus.tampilkanBuku();
    }
}



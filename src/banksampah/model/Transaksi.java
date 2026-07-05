package banksampah.model;

import java.util.ArrayList;

/**
 * Mewakili satu sesi setoran sampah oleh seorang anggota, yang bisa
 * berisi beberapa item sampah sekaligus (Array/ArrayList of Sampah).
 *
 * @author Muhammad Rizki Padillah - 2410010252
 */
public class Transaksi {

    private static int counter = 0; // untuk membuat ID transaksi otomatis

    private String idTransaksi;
    private String tanggal;
    private Anggota anggota;
    private ArrayList<Sampah> daftarSampah;
    private double totalPoin;

    public Transaksi(String tanggal, Anggota anggota) {
        counter++;
        this.idTransaksi = "TRX" + String.format("%04d", counter);
        this.tanggal = tanggal;
        this.anggota = anggota;
        this.daftarSampah = new ArrayList<>();
        this.totalPoin = 0;
    }

    public void tambahSampah(Sampah sampah) {
        daftarSampah.add(sampah);
        totalPoin += sampah.hitungPoin();
    }

    // ===== Accessor =====
    public String getIdTransaksi() {
        return idTransaksi;
    }

    public String getTanggal() {
        return tanggal;
    }

    public Anggota getAnggota() {
        return anggota;
    }

    public ArrayList<Sampah> getDaftarSampah() {
        return daftarSampah;
    }

    public double getTotalPoin() {
        return totalPoin;
    }

    /**
     * Menghitung total berat seluruh item sampah dalam transaksi ini
     * (kg). Digunakan untuk mengakumulasikan berat setoran anggota,
     * salah satunya untuk syarat kupon undian umroh.
     */
    public double getTotalBerat() {
        double total = 0;
        for (Sampah s : daftarSampah) {
            total += s.getBerat();
        }
        return total;
    }

    /**
     * IO Sederhana: mencetak struk transaksi ke layar konsol.
     */
    public void cetakStruk() {
        System.out.println("================ STRUK SETORAN SAMPAH ================");
        System.out.println("ID Transaksi : " + idTransaksi);
        System.out.println("Tanggal      : " + tanggal);
        System.out.println("Anggota      : " + anggota.getNama() + " (" + anggota.getIdAnggota() + ")");
        System.out.println("--------------------------------------------------------");
        for (Sampah s : daftarSampah) {
            System.out.println(s);
        }
        System.out.println("--------------------------------------------------------");
        System.out.printf("TOTAL POIN DIPEROLEH : %.2f%n", totalPoin);
        System.out.println("========================================================");
    }
}

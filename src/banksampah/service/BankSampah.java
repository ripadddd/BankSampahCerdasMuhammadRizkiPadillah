package banksampah.service;

import banksampah.exception.SaldoPoinTidakCukupException;
import banksampah.model.Anggota;
import banksampah.model.Transaksi;
import java.util.ArrayList;

/*
 @author Muhammad Rizki Padillah - 2410010252
 */
public class BankSampah {

    private String namaBank;
    private ArrayList<Anggota> daftarAnggota;
    private ArrayList<Transaksi> riwayatSemuaTransaksi;

    public BankSampah(String namaBank) {
        this.namaBank = namaBank;
        this.daftarAnggota = new ArrayList<>();
        this.riwayatSemuaTransaksi = new ArrayList<>();
    }

    public String getNamaBank() {
        return namaBank;
    }

    public ArrayList<Anggota> getDaftarAnggota() {
        return daftarAnggota;
    }

    public ArrayList<Transaksi> getRiwayatSemuaTransaksi() {
        return riwayatSemuaTransaksi;
    }

    public void daftarkanAnggota(Anggota anggota) {
        daftarAnggota.add(anggota);
    }

    public Anggota cariAnggota(String idAnggota) {
        for (Anggota a : daftarAnggota) {
            if (a.getIdAnggota().equalsIgnoreCase(idAnggota)) {
                return a;
            }
        }
        return null;
    }

    public void prosesSetoran(Transaksi transaksi) {
        Anggota anggota = transaksi.getAnggota();
        anggota.tambahPoin(transaksi.getTotalPoin());
        anggota.tambahBeratSetoran(transaksi.getTotalBerat());
        anggota.tambahTransaksi(transaksi);
        riwayatSemuaTransaksi.add(transaksi);

        // Seleksi: cek apakah anggota baru saja lolos ambang batas
        // kupon undian umroh (hanya terpicu SATU KALI per anggota)
        if (anggota.cekDanBerikanKuponUndian()) {
            System.out.println();
            System.out.println("*******************************************************");
            System.out.println("SELAMAT " + anggota.getNama() + "!");
            System.out.printf("Total setoran Anda telah mencapai %.2f kg.%n", anggota.getTotalBeratDisetor());
            System.out.println("Anda mendapatkan 1 KUPON UNDIAN UMROH!");
            System.out.println("*******************************************************");
        }
    }

    public void tukarPoinDenganSaldo(Anggota anggota, double poin) throws SaldoPoinTidakCukupException {
        anggota.kurangiPoin(poin);
    }

    public double getTotalPoinTerkumpulSeBank() {
        double total = 0;
        for (Anggota a : daftarAnggota) {
            total += a.getSaldoPoin();
        }
        return total;
    }

    /**
     * Menampilkan papan peringkat nasabah berdasarkan saldo poin
     * terbanyak, diurutkan secara manual menggunakan algoritma bubble
     * sort sederhana (menunjukkan manipulasi array/ArrayList tanpa
     * bergantung pada fungsi sort bawaan Java).
     */
    public void tampilkanPapanPeringkat() {
        ArrayList<Anggota> peringkat = new ArrayList<>(daftarAnggota);
        int n = peringkat.size();

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (peringkat.get(j).getSaldoPoin() < peringkat.get(j + 1).getSaldoPoin()) {
                    Anggota temp = peringkat.get(j);
                    peringkat.set(j, peringkat.get(j + 1));
                    peringkat.set(j + 1, temp);
                }
            }
        }

        System.out.println("================ PAPAN PERINGKAT NASABAH ================");
        if (peringkat.isEmpty()) {
            System.out.println("Belum ada anggota terdaftar.");
        } else {
            int peringkatKe = 1;
            for (Anggota a : peringkat) {
                System.out.println(peringkatKe + ". " + a);
                peringkatKe++;
            }
        }
        System.out.println("===========================================================");
    }
}

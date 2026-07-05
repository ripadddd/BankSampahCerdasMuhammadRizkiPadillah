package banksampah.model;

import banksampah.exception.SaldoPoinTidakCukupException;
import java.util.ArrayList;

/**
 * Merepresentasikan nasabah/anggota Bank Sampah.
 * Setiap anggota memiliki saldo poin yang bertambah setiap kali
 * menyetor sampah, dan memiliki level keanggotaan yang otomatis
 * naik seiring bertambahnya saldo poin.
 *
 * @author Muhammad Rizki Padillah - 2410010252
 */
public class Anggota {

    // Ambang batas akumulasi berat setoran (kg) untuk berhak mendapat
    // 1 kupon undian umroh. Berlaku HANYA SEKALI seumur keanggotaan.
    private static final double AMBANG_BATAS_KUPON_KG = 100;

    private String idAnggota;
    private String nama;
    private String alamat;
    private double saldoPoin;
    private double totalBeratDisetor;
    private boolean punyaKuponUndianUmroh;
    private ArrayList<Transaksi> riwayatTransaksi;

    public Anggota(String idAnggota, String nama, String alamat) {
        this.idAnggota = idAnggota;
        this.nama = nama;
        this.alamat = alamat;
        this.saldoPoin = 0;
        this.totalBeratDisetor = 0;
        this.punyaKuponUndianUmroh = false;
        this.riwayatTransaksi = new ArrayList<>();
    }

    // ===== Accessor =====
    public String getIdAnggota() {
        return idAnggota;
    }

    public String getNama() {
        return nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public double getSaldoPoin() {
        return saldoPoin;
    }

    public ArrayList<Transaksi> getRiwayatTransaksi() {
        return riwayatTransaksi;
    }

    public double getTotalBeratDisetor() {
        return totalBeratDisetor;
    }

    public boolean isPunyaKuponUndianUmroh() {
        return punyaKuponUndianUmroh;
    }

    // ===== Mutator =====
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public void tambahPoin(double poin) {
        if (poin > 0) {
            this.saldoPoin += poin;
        }
    }

    public void tambahTransaksi(Transaksi transaksi) {
        this.riwayatTransaksi.add(transaksi);
    }

    /**
     * Menambahkan berat setoran ke akumulasi total berat sampah yang
     * pernah disetor anggota ini sepanjang jadi nasabah bank sampah.
     */
    public void tambahBeratSetoran(double berat) {
        if (berat > 0) {
            this.totalBeratDisetor += berat;
        }
    }

    /**
     * Mengecek apakah anggota BARU SAJA memenuhi syarat mendapatkan
     * kupon undian umroh (akumulasi setoran mencapai ambang batas).
     * Kupon hanya diberikan SATU KALI seumur keanggotaan -- begitu
     * {@code punyaKuponUndianUmroh} sudah true, method ini akan selalu
     * mengembalikan false untuk pemanggilan berikutnya, walaupun
     * totalBeratDisetor terus bertambah melewati ambang batas.
     *
     * @return true jika kupon baru saja diberikan pada pemanggilan ini
     */
    public boolean cekDanBerikanKuponUndian() {
        if (!punyaKuponUndianUmroh && totalBeratDisetor >= AMBANG_BATAS_KUPON_KG) {
            punyaKuponUndianUmroh = true;
            return true;
        }
        return false;
    }

    public void kurangiPoin(double poin) throws SaldoPoinTidakCukupException {
        if (poin > saldoPoin) {
            throw new SaldoPoinTidakCukupException(
                    "Saldo poin " + nama + " tidak cukup. Saldo saat ini: " + saldoPoin
                            + ", diminta: " + poin);
        }
        this.saldoPoin -= poin;
    }

    /**
     * Menentukan level keanggotaan berdasarkan akumulasi saldo poin.
     * Seleksi bertingkat (if-else) untuk menentukan tier nasabah.
     */
    public String getLevelKeanggotaan() {
        if (saldoPoin >= 100000) {
            return "Platinum";
        } else if (saldoPoin >= 50000) {
            return "Gold";
        } else if (saldoPoin >= 20000) {
            return "Silver";
        } else {
            return "Bronze";
        }
    }

    @Override
    public String toString() {
        String statusKupon = punyaKuponUndianUmroh ? "SUDAH DAPAT" : "Belum";
        return String.format("%s - %-15s (%s) | Saldo Poin: %8.2f | Level: %s | Total Setor: %.2f kg | Kupon Umroh: %s",
                idAnggota, nama, alamat, saldoPoin, getLevelKeanggotaan(),
                totalBeratDisetor, statusKupon);
    }
}

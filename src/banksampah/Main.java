package banksampah;

import banksampah.exception.InputTidakValidException;
import banksampah.exception.SaldoPoinTidakCukupException;
import banksampah.exception.SampahTidakDikenaliException;
import banksampah.model.Anggota;
import banksampah.model.Sampah;
import banksampah.model.Transaksi;
import banksampah.service.BankSampah;
import banksampah.util.SensorKlasifikasi;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

/**
 * SISTEM KLASIFIKASI SAMPAH CERDAS UNTUK BANK SAMPAH
 * ----------------------------------------------------
 
 * Tugas Akhir - Ujian Akhir Semester
 * Mata Kuliah : Pemrograman Berbasis Objek 1
 * Nama        : Muhammad Rizki Padillah
 * NPM         : 2410010252
 */
public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final BankSampah bankSampah = new BankSampah("Bank Sampah Berkah Lestari");

    public static void main(String[] args) {
        tampilkanBanner();
        inisialisasiDataContoh();

        boolean lanjut = true;
        while (lanjut) {
            tampilkanMenu();
            int pilihan = bacaPilihanMenu();

            switch (pilihan) {
                case 1:
                    daftarAnggotaBaru();
                    break;
                case 2:
                    prosesSetoranSampah();
                    break;
                case 3:
                    lihatDataAnggota();
                    break;
                case 4:
                    bankSampah.tampilkanPapanPeringkat();
                    break;
                case 5:
                    prosesPenukaranPoin();
                    break;
                case 6:
                    System.out.printf("Total poin yang beredar di %s: %.2f%n",
                            bankSampah.getNamaBank(), bankSampah.getTotalPoinTerkumpulSeBank());
                    break;
                case 0:
                    lanjut = false;
                    System.out.println("Terima kasih telah menggunakan sistem "
                            + bankSampah.getNamaBank() + ". Sampai jumpa!");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia, silakan coba lagi.");
            }
            System.out.println();
        }
        sc.close();
    }

    private static void tampilkanBanner() {
        System.out.println("=====================================================");
        System.out.println("  SISTEM KLASIFIKASI SAMPAH CERDAS UNTUK BANK SAMPAH");
        System.out.println("=====================================================");
    }

    private static void tampilkanMenu() {
        System.out.println("---------------------- MENU UTAMA ----------------------");
        System.out.println("1. Daftar Anggota Baru");
        System.out.println("2. Setor Sampah (Klasifikasi Otomatis oleh Sensor)");
        System.out.println("3. Lihat Data & Riwayat Anggota");
        System.out.println("4. Papan Peringkat Nasabah");
        System.out.println("5. Tukar Poin");
        System.out.println("6. Total Poin Beredar di Bank");
        System.out.println("0. Keluar");
        System.out.println("----------------------------------------------------------");
        System.out.print("Masukkan pilihan Anda: ");
    }

    private static int bacaPilihanMenu() {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Input harus berupa angka!");
            return -1;
        }
    }

    private static void daftarAnggotaBaru() {
        try {
            System.out.print("ID Anggota baru (contoh A003): ");
            String id = sc.nextLine().trim();
            if (id.isEmpty()) {
                throw new InputTidakValidException("ID Anggota tidak boleh kosong.");
            }
            if (bankSampah.cariAnggota(id) != null) {
                throw new InputTidakValidException("ID Anggota '" + id + "' sudah terdaftar.");
            }

            System.out.print("Nama: ");
            String nama = sc.nextLine().trim();
            System.out.print("Alamat: ");
            String alamat = sc.nextLine().trim();

            Anggota anggotaBaru = new Anggota(id, nama, alamat);
            bankSampah.daftarkanAnggota(anggotaBaru);

            System.out.println("Anggota baru berhasil didaftarkan!");
            System.out.println(anggotaBaru);
        } catch (InputTidakValidException e) {
            System.out.println("Gagal mendaftar: " + e.getMessage());
        }
    }

    private static void prosesSetoranSampah() {
        System.out.print("Masukkan ID Anggota: ");
        String id = sc.nextLine().trim();
        Anggota anggota = bankSampah.cariAnggota(id);

        if (anggota == null) {
            System.out.println("Anggota dengan ID tersebut tidak ditemukan.");
            return;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        Transaksi transaksi = new Transaksi(sdf.format(new Date()), anggota);

        boolean tambahLagi = true;
        int urutan = 1;

        while (tambahLagi) {
            try {
                System.out.println("--- Input Sampah ke-" + urutan + " ---");
                System.out.print("Nama sampah (contoh: Botol Plastik Bekas): ");
                String nama = sc.nextLine().trim();

                System.out.print("Berat (kg): ");
                double berat = Double.parseDouble(sc.nextLine().trim());
                if (berat <= 0) {
                    throw new InputTidakValidException("Berat harus lebih besar dari 0.");
                }

                System.out.print("Tingkat kelembaban (0-100): ");
                double kelembaban = Double.parseDouble(sc.nextLine().trim());
                if (kelembaban < 0 || kelembaban > 100) {
                    throw new InputTidakValidException("Kelembaban harus di antara 0-100.");
                }

                System.out.print("Indikator material (contoh: plastik/kertas/logam/kaca/baterai/sisa makanan): ");
                String indikator = sc.nextLine().trim();

                String kode = "S" + (System.currentTimeMillis() % 10000);
                Sampah hasilKlasifikasi =
                        SensorKlasifikasi.klasifikasikan(kode, nama, berat, kelembaban, indikator);
                transaksi.tambahSampah(hasilKlasifikasi);

                System.out.println("-> Sensor mengklasifikasikan sebagai: " + hasilKlasifikasi.getKategori());
                System.out.printf("-> Poin untuk item ini: %.2f%n", hasilKlasifikasi.hitungPoin());

                urutan++;
            } catch (NumberFormatException e) {
                System.out.println("Input berat/kelembaban harus berupa angka. Item ini dilewati.");
            } catch (InputTidakValidException e) {
                System.out.println("Input tidak valid: " + e.getMessage() + " Item ini dilewati.");
            } catch (SampahTidakDikenaliException e) {
                System.out.println("Sensor gagal mengklasifikasi: " + e.getMessage());
            }

            System.out.print("Tambah sampah lagi? (y/n): ");
            tambahLagi = sc.nextLine().trim().equalsIgnoreCase("y");
        }

        if (transaksi.getDaftarSampah().isEmpty()) {
            System.out.println("Tidak ada sampah yang berhasil diproses pada transaksi ini.");
            return;
        }

        bankSampah.prosesSetoran(transaksi);
        transaksi.cetakStruk();
    }

    private static void lihatDataAnggota() {
        System.out.print("Masukkan ID Anggota: ");
        String id = sc.nextLine().trim();
        Anggota anggota = bankSampah.cariAnggota(id);

        if (anggota == null) {
            System.out.println("Anggota tidak ditemukan.");
            return;
        }

        System.out.println(anggota);
        System.out.println("Riwayat Transaksi:");

        if (anggota.getRiwayatTransaksi().isEmpty()) {
            System.out.println("  Belum ada transaksi.");
        } else {
            for (Transaksi t : anggota.getRiwayatTransaksi()) {
                System.out.printf("  - %s | %s | Total Poin: %.2f%n",
                        t.getIdTransaksi(), t.getTanggal(), t.getTotalPoin());
            }
        }
    }

    private static void prosesPenukaranPoin() {
        System.out.print("Masukkan ID Anggota: ");
        String id = sc.nextLine().trim();
        Anggota anggota = bankSampah.cariAnggota(id);

        if (anggota == null) {
            System.out.println("Anggota tidak ditemukan.");
            return;
        }

        try {
            System.out.printf("Saldo poin saat ini: %.2f%n", anggota.getSaldoPoin());
            System.out.print("Jumlah poin yang ingin ditukar: ");
            double poin = Double.parseDouble(sc.nextLine().trim());

            if (poin <= 0) {
                throw new InputTidakValidException("Jumlah poin harus lebih besar dari 0.");
            }

            bankSampah.tukarPoinDenganSaldo(anggota, poin);
            System.out.printf("Penukaran berhasil! Sisa saldo poin: %.2f%n", anggota.getSaldoPoin());
        } catch (NumberFormatException e) {
            System.out.println("Input harus berupa angka.");
        } catch (InputTidakValidException e) {
            System.out.println("Input tidak valid: " + e.getMessage());
        } catch (SaldoPoinTidakCukupException e) {
            System.out.println("Penukaran gagal: " + e.getMessage());
        }
    }

    /**
     * Menyiapkan beberapa data awal (Array of Anggota) supaya program
     * langsung bisa dicoba tanpa harus mendaftar dari nol.
     */
    private static void inisialisasiDataContoh() {
        Anggota[] anggotaContoh = {
            new Anggota("A001", "Siti Aminah", "Jl. Melati No. 5"),
            new Anggota("A002", "Budi Santoso", "Jl. Kenanga No. 12")
        };

        for (Anggota a : anggotaContoh) {
            bankSampah.daftarkanAnggota(a);
        }
    }
}

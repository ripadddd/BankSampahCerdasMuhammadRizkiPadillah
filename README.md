# Sistem Klasifikasi Sampah Cerdas untuk Bank Sampah

Tugas Akhir - Ujian Akhir Semester
Mata Kuliah **Pemrograman Berbasis Objek 1**
Program Studi Teknik Informatika - Fakultas Teknologi Informasi
Universitas Islam Kalimantan Muhammad Arsyad Al Banjari Banjarmasin

| | |
|---|---|
| **Nama**  | Muhammad Rizki Padillah |
| **NPM**   | 2410010252 |
| **Kelas** | 4E Reguler Pagi Banjarmasin |

---

## 1. Deskripsi Studi Kasus

Program ini mensimulasikan mesin **bank sampah pintar**. Setiap anggota
(nasabah) dapat menyetorkan sampah dalam satu transaksi berisi beberapa
item sekaligus. Alih-alih memilih kategori sampah secara manual, sistem
memiliki sebuah **"sensor" klasifikasi** (`SensorKlasifikasi`) yang membaca
tiga ciri fisik sampah — berat, tingkat kelembaban, dan indikator material
yang terbaca (mis. "plastik", "sisa makanan", "baterai") — lalu secara
otomatis menentukan kategori sampah tersebut menggunakan aturan (rule-based
decision), dan langsung membuat objek dari kelas turunan `Sampah` yang
sesuai (`SampahOrganik`, `SampahAnorganik`, atau `SampahB3`).

Setiap kategori memiliki cara hitung poin yang berbeda:

- **Organik** — poin dari berat dikali tarif, dikurangi 20% jika
  kelembaban tinggi (kandungan air besar).
- **Anorganik** — tarif per kg berbeda tergantung materialnya (plastik,
  kertas, logam, kaca).
- **B3 (Bahan Berbahaya & Beracun)** — poin dasar lebih rendah dan
  dipotong biaya penanganan sesuai tingkat bahayanya.

Poin yang terkumpul masuk ke saldo anggota, yang menentukan **level
keanggotaan** (Bronze/Silver/Gold/Platinum) dan bisa ditukarkan.

**Fitur bonus - Kupon Undian Umroh:** setiap anggota yang akumulasi
berat setoran sampahnya (dari seluruh transaksi, bukan cuma satu kali
setor) mencapai **100 kg**, otomatis mendapat **1 kupon undian umroh**.
Kupon ini hanya berlaku **satu kali seumur keanggotaan** — walaupun
anggota terus menyetor sampai 500 kg sekalipun, kupon yang didapat
tetap hanya 1. Status kupon bisa dicek lewat menu "Lihat Data & Riwayat
Anggota" atau "Papan Peringkat Nasabah".

## 2. Struktur Proyek

```
src/banksampah/
├── Main.java                      # Program utama & menu interaktif
├── model/
│   ├── Sampah.java                # Kelas abstrak induk (parent)
│   ├── SampahOrganik.java         # Turunan Sampah
│   ├── SampahAnorganik.java       # Turunan Sampah
│   ├── SampahB3.java              # Turunan Sampah
│   ├── Anggota.java               # Data nasabah bank sampah
│   └── Transaksi.java             # Satu sesi setoran sampah
├── util/
│   └── SensorKlasifikasi.java     # Logika "sensor cerdas" (rule-based)
├── exception/
│   ├── SampahTidakDikenaliException.java
│   ├── SaldoPoinTidakCukupException.java
│   └── InputTidakValidException.java
└── service/
    └── BankSampah.java            # Mengelola anggota & transaksi
```

## 3. Cara Menjalankan

1. Buka NetBeans → **File > Open Project** → pilih folder `BankSampahCerdas`.
2. Klik kanan proyek → **Run** (atau tekan `F6`).
3. Ikuti menu yang muncul di jendela Output/konsol.

Contoh alur mencoba program:

```
1  -> Daftar anggota baru
2  -> Setor sampah (coba indikator: "botol plastik", "sisa makanan", "baterai")
4  -> Lihat papan peringkat nasabah
5  -> Tukar poin
0  -> Keluar
```

## 4. Tabel Penilaian (Self-Assessment)

> Catatan: tabel di bawah ini adalah draf perhitungan berdasarkan fitur
> yang ada di kode. **Silakan periksa ulang setiap barisnya dan sesuaikan
> dengan pemahaman Anda sendiri sebelum dikumpulkan**, karena Anda yang
> akan menjelaskan kode ini pada video presentasi.

| No | Materi | Bukti pada Kode | Nilai |
|----|--------|------------------|-------|
| 1  | Class | `Sampah`, `SampahOrganik`, `SampahAnorganik`, `SampahB3`, `Anggota`, `Transaksi`, `BankSampah`, `SensorKlasifikasi`, `Main`, dan 3 kelas exception | 5 |
| 2  | Object | Instansiasi `new Anggota(...)`, `new SampahOrganik(...)`, `new Transaksi(...)`, dll. | 5 |
| 3  | Atribut | Field `namaSampah`, `berat`, `saldoPoin`, `idAnggota`, dll. | 5 |
| 4  | Constructor | Constructor di setiap kelas model, termasuk pemanggilan `super(...)` | 5 |
| 5  | Mutator | `setBerat()`, `setTingkatKelembaban()`, `setNama()`, dll. | 5 |
| 6  | Accessor | `getBerat()`, `getSaldoPoin()`, `getKategori()`, dll. | 5 |
| 7  | Encapsulation | Semua atribut `private`, validasi di setter (mis. berat tidak boleh negatif) | 5 |
| 8  | Inheritance | `SampahOrganik`, `SampahAnorganik`, `SampahB3` mewarisi `Sampah` | 5 |
| 9  | Polymorphism | `hitungPoin()` & `getKategori()` di-override berbeda tiap subclass; `SensorKlasifikasi` mengembalikan tipe `Sampah` yang perilakunya berbeda-beda saat runtime | 10 |
| 10 | Seleksi | `if/else` bertingkat di `SensorKlasifikasi` & `getLevelKeanggotaan()`, `switch` di `SampahAnorganik` dan menu utama | 5 |
| 11 | Perulangan | `while` pada menu utama & input sampah berulang, `for` pada bubble sort papan peringkat | 5 |
| 12 | IO Sederhana | `Scanner` untuk input, `System.out.print/println/printf` untuk output & struk | 10 |
| 13 | Array | `Anggota[] anggotaContoh`, serta `ArrayList<Sampah>` dan `ArrayList<Anggota>` di beberapa kelas | 15 |
| 14 | Error Handling | 3 custom exception (`try-catch` untuk input tidak valid, sampah tak dikenali, saldo kurang) | 15 |
| | **TOTAL** | | **100** |

## 5. Catatan Pengumpulan

Sesuai ketentuan UAS:

1. Buat repositori GitHub **public** dengan format nama:
   `Muhammad-Rizki-Padillah_2410010252_4E_PBO1`
2. Push seluruh isi folder ini ke repositori tersebut.
3. Rekam video penjelasan kode & jalannya program (wajah tampak, ada
   suara) lalu unggah ke YouTube.
4. Kumpulkan tautan repositori GitHub dan tautan video melalui
   E-Learning UNISKA pada blok Ujian Akhir Semester.

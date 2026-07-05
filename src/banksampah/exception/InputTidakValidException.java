package banksampah.exception;

/**
 * Exception umum untuk kesalahan input dari pengguna, misalnya
 * ID kosong, berat sampah negatif, atau kelembaban di luar rentang wajar.
 *
 * @author Muhammad Rizki Padillah - 2410010252
 */
public class InputTidakValidException extends Exception {

    public InputTidakValidException(String pesan) {
        super(pesan);
    }
}

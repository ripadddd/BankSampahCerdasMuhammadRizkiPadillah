package banksampah.exception;

/**
 * Exception ini dilempar ketika seorang anggota mencoba menukar poin
 * lebih besar daripada saldo poin yang dimilikinya saat ini.
 *
 * @author Muhammad Rizki Padillah - 2410010252
 */
public class SaldoPoinTidakCukupException extends Exception {

    public SaldoPoinTidakCukupException(String pesan) {
        super(pesan);
    }
}

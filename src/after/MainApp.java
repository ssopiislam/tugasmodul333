package after;

import java.util.Scanner;

/**
 * kelas {@code MainApp} merupakan titik awal dari program pemesanan
 * <p>
 *     program ini meminta pengguna untuk memasukkan data seperti nama, tujuan, nomor kursi
 *     dan harga tiket. setelah data dimasukkan, objek {@link FlightTicket} dibuat dan
 *     informasi tiket ditampilkan di layar
 * </p>
 *
 * <p>
 *     kelas ini menggunakan {@code Scanner} untuk membaca input dari pengguna
 *     dan berinterksi dengan kelas {@code FlightTicket}
 * </p>
 *
 * @author Sopi
 */

public class MainApp {

    /**
     * method utama yang menjalankanprogram pemesanan tiket.
     * <p>
     *     program ini akan:
     *     <li>meminta pengguna memasukkan nama, tujuan, nomor kursi, dan harga tiket</li>
     *     <li>membuat objek {@code FligtTicket}</li>
     *     <li>menampilkan informasi tiket menggunakan method {@code displayInfo(}</li>
     * </ul>
     * </p>
     *
     * @param args argumen baris perintah
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter destination: ");
        String destination = sc.nextLine();

        System.out.print("Enter seat number: ");
        int seat = sc.nextInt();

        System.out.print("Enter price: ");
        double price = sc.nextDouble();

        FlightTicket ticket = new FlightTicket(name, destination, seat, price);
        ticket.displayInfo();
    }
}


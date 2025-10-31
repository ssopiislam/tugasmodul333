import java.util.Scanner;

/**
 * kelas {@code ticketBookingPlane} digunakan untuk mempresentasikan proses pemesanan tiket pesawat
 * <p>
 * kelas ini menyimpan informasi seperti nama penumpang, tujuan, nomor kursi, dan harga tiket
 * selain itu, kelas ini juga dapat menampilkan informasi tiket beserta total harga tiket
 * yang sudah termasuk pajak sebesar 10%.
 * </p>
 * <p>Implementasi ini jugs menggunakan antar muka {@code ticketBookingPlane}.</p>
 */

public class ticketBookingPlane implements ticketBookingPlanee {
    /** Nama Penumpang. */
    public String name;
    /** Tujuan penerbangan. */
    public String destination;
    /** Nomor kursi penumpang. */
    public int seatNumber;
    /** Harga tiket dasar belom termasuk diskon. */
    public double price;

    /**
     * konstruktor untuk membuat objek {@code ticketBookingPlane}.
     * @param n nama penumpang
     * @param d tujuan penerbangan
     * @param s nomor kursi
     * @param p harga tiket dasar
     */
    public ticketBookingPlane(String n, String d, int s, double p) {
        name = n;
        destination = d;
        seatNumber = s;
        price = p;
    }

    /**
     * Menampilkan informasi tiket penumpag ke layar.
     * <p>
     *     informasi yang ditampilkan meliputi nama, tujuan, nomor kursi, dan total harga.
     *     (dengan tambahan pajak 10%).
     * </p>
     */
    public void showTicketInfo() {
        System.out.println("=== Ticket Information ===");
        System.out.println("Name: " + name);
        System.out.println("Destination: " + destination);
        System.out.println("Seat Number: " + seatNumber);
        System.out.println("Total Price: " + (price + (price * 0.1)));
        System.out.println("memasuki pesawat");
    }

    /**
     * method utama yang dipakai untuk menjalankan program pemesanan tiket.
     * <p>
     *     pengguna akan diminta untuk memasukkan nama, tujuan, nomor kursi, dan harga.
     *     kemudian program akan menampilkan informasi tiuket lengkap
     * </p>
     *
     * @param args argumen baris perintah
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        String n = sc.nextLine();
        System.out.print("Enter destination: ");
        String d = sc.nextLine();
        System.out.print("Enter seat number: ");
        int s = sc.nextInt();
        System.out.print("Enter price: ");
        double p = sc.nextDouble();

        ticketBookingPlane tb = new ticketBookingPlane(n, d, s, p);
        tb.showTicketInfo();

    }

}
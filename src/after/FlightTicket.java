package after;

/**
 * kelas {@code FlightTicket} merupakan turunan dari kelas abstrak {@link Ticket}
 * yang mempresentasikan tiket pesawat
 * <p>
 *     kelas ini juga mengimplementasikan antarmuka {@link Bookable} yang menandakan bahwa
 *     tiket dapat dipesan, kelas ini berisi implementasi konkret dari method abstrak
 *     {@link #displayInfo()} untuk menampilkan informasi tiket pesawat secara lengkap.
  * </p>
 *
 * <p>
 *     infoormasi yang ditampilkan meliputi nama penumpang, tujuan penerbangan,
 *     nomor kursi, dan total harga tiket termasuk pajak 10%
 * </p>
 */
public class FlightTicket extends Ticket implements Bookable {
    /**
     * kontruktor untuk membuat objek {@code FlightTicket}.
     *
     * @param name nama penumpang
     * @param destination tujuan penerbangan
     * @param seatNumber nomor kursi penumpang
     * @param price harga tiket dasar (belum termasuk pajak)
     */
    public FlightTicket(String name, String destination, int seatNumber, double price) {
        super(name, destination, seatNumber, price);
    }

    /**
     * menampilkan informasi lengkap tiket pesawat ke layar.
     * <p>
     *     informasi yang ditampilkan meliputi:
     *     <ul>
     *         <li>nama penumpang</li>
     *         <li>tujuan penerbangan</li>
     *         <li>nomor kursi</li>
     *         <li>total harga termasuk pajak 10%</li>
     *     </ul>
     * </p>
     */
    @Override
    public void displayInfo() {
        System.out.println("=== Flight Ticket Info ===");
        System.out.println("Name: " + getName());
        System.out.println("Destination: " + getDestination());
        System.out.println("Seat Number: " + getSeatNumber());
        System.out.println("Total Price: " + calculateTotalPrice());
    }
}
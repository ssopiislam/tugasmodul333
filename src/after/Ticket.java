package after;

/**
 * kelas abstrak {@code Ticket} merepresentasikan struktur dasar dari sebuah tiket.
 * <p>
 *     kelas ini menyimpan informasi umum seperti nama pengguna, tujuan, nomor kursi, dan harga tiket
 *     selain itu, kelas ini juga menyediakan method untuk menhitung total harga termasuk pajak
 * </p>
 *
 * <p>
 *     kelas turunan (seperti {@code FlightTicket}) wajib mengimplementasiukan method
 *     {@link #displayInfo()} untuk menmpilkan informasi tiket secara spesifik.
 * </p>
 *
 */
public abstract class Ticket {
    /** nama penumpang. */
    private String name;
    /** tujuan perjalanan. */
    private String destination;
    /** nomor kursi penumpang. */
    private int seatNumber;
    /** harga tiket belom pajak */
    private double price;
    /** presentase pajak yang akan dikenakan pada harga tiket (10%). */
    protected static final double TAX_RATE = 0.1;

    /**
     * konstruktor untuk membuat objek {@code Ticket}.
     * @param name nama penumpang
     * @param destination tujuan perjalanan
     * @param seatNumber nomor kursi penumpang
     * @param price harga tiket sebelum pajak
     */
    public Ticket(String name, String destination, int seatNumber, double price) {
        this.name = name;
        this.destination = destination;
        this.seatNumber = seatNumber;
        this.price = price;
    }

    /**
     * mengambil nama penumpang
     *
     * @return nama penumpang
     */
    public String getName() { return name; }

    /**
     * mengambil tujuan perjlanan.
     *
     * @return tujuan perjalan
     */
    public String getDestination() { return destination; }

    /**
     * mengambil nomor kursi penumpang.
     *
     * @return nomor kursi
     */
    public int getSeatNumber() { return seatNumber; }

    /**
     * mengambil harga tiket sebelum pajak.
     *
     * @return harga tiket dasar
     */
    public double getPrice() { return price; }

    /**
     * menghitung total harga tiket setelah ditambah pajak 10%.
     *
     * @return total harga tiket termasuk pajak
     */
    public double calculateTotalPrice() {
        return price + (price * TAX_RATE);
    }

    /**
     * method abstrak untuk menampilkan informasi tiket.
     * <p>
     *     method ini harus diimplementasikam oleh setiap kelas turunan.
     * </p>
     */

    public abstract void displayInfo();
}

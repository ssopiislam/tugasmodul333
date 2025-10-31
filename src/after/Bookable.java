package after;

/**
 * antarmuka {@code BookAble} digunakan untuk menandai objek
 * dapat dilakukan proses pemesanan (booking)
 * <p>
 *     kelas yang memimplementasikan antarmuka ini wajib menyediakan implementasi
 *     untuk method {@link #displayInfo()}, yang bertujuan untuk menampilkan
 *     informasi pemesanan secara detail.
 * </p>
 *
 * <p>
 *     contoh kelas yang mengimplementasikan antarmuka ini adalah {@link FlightTicket}
 * </p>
 */
public interface Bookable {
    /**
     * Menampilkan informasi detail dari objek yang dapat dipesan.
     *      <p>
     *       Setiap kelas yang mengimplementasikan antarmuka ini wajib
     *       menyediakan implementasi konkret untuk method ini.
     *       </p>
     */
    void displayInfo();
}
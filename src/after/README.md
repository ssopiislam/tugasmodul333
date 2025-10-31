

# ✈️ Flight Ticket Booking System (Java)

## 📖 Deskripsi Proyek
Proyek ini merupakan implementasi sederhana dari **sistem pemesanan tiket pesawat** menggunakan bahasa pemrograman **Java**.  
Program ini menampilkan konsep **Object-Oriented Programming (OOP)** seperti:
- Abstract Class  
- Interface  
- Inheritance  
- Polymorphism  
- Encapsulation  

Pengguna dapat memasukkan data tiket seperti **nama**, **tujuan**, **nomor kursi**, dan **harga tiket**.  
Setelah itu, sistem akan menampilkan total harga tiket termasuk pajak sebesar **10%**.

---

## ⚙️ Struktur Kelas
```

after/
├── MainApp.java
├── Ticket.java
├── FlightTicket.java
├── Bookable.java
└── ticketBookingPlanee.java

````

---

## 💡 Penjelasan Tiap File

### 1️⃣ MainApp.java
Kelas utama tempat program dijalankan.  
Berfungsi untuk menerima input pengguna, membuat objek tiket, dan menampilkan hasilnya.

```java
package after;

import java.util.Scanner;

/**
 * Kelas MainApp adalah titik awal program.
 * Program akan meminta pengguna memasukkan data tiket
 * lalu menampilkan hasilnya.
 */
public class MainApp {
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
````

---

### 2️⃣ Ticket.java

Kelas abstrak yang menjadi dasar dari semua jenis tiket.
Berisi atribut dan method umum seperti nama, tujuan, kursi, harga, dan perhitungan pajak.

```java
package after;

/**
 * Kelas abstrak Ticket berisi struktur umum tiket.
 * Menyediakan method untuk menghitung total harga tiket dengan pajak 10%.
 */
public abstract class Ticket {
    private String name;
    private String destination;
    private int seatNumber;
    private double price;
    protected static final double TAX_RATE = 0.1;

    public Ticket(String name, String destination, int seatNumber, double price) {
        this.name = name;
        this.destination = destination;
        this.seatNumber = seatNumber;
        this.price = price;
    }

    public String getName() { return name; }
    public String getDestination() { return destination; }
    public int getSeatNumber() { return seatNumber; }
    public double getPrice() { return price; }

    public double calculateTotalPrice() {
        return price + (price * TAX_RATE);
    }

    public abstract void displayInfo();
}
```

---

### 3️⃣ FlightTicket.java

Kelas turunan dari `Ticket`, sekaligus mengimplementasikan interface `Bookable`.
Menampilkan informasi tiket pesawat secara lengkap.

```java
package after;

/**
 * Kelas FlightTicket merupakan turunan dari Ticket.
 * Berisi implementasi method displayInfo() untuk menampilkan data tiket pesawat.
 */
public class FlightTicket extends Ticket implements Bookable {

    public FlightTicket(String name, String destination, int seatNumber, double price) {
        super(name, destination, seatNumber, price);
    }

    @Override
    public void displayInfo() {
        System.out.println("=== Flight Ticket Info ===");
        System.out.println("Name: " + getName());
        System.out.println("Destination: " + getDestination());
        System.out.println("Seat Number: " + getSeatNumber());
        System.out.println("Total Price: " + calculateTotalPrice());
    }
}
```

---

### 4️⃣ Bookable.java

Interface yang menandakan bahwa objek dapat dipesan (bookable).
Setiap kelas yang mengimplementasikannya wajib memiliki `displayInfo()`.

```java
package after;

/**
 * Interface Bookable digunakan untuk menandai objek yang bisa dipesan.
 */
public interface Bookable {
    void displayInfo();
}
```

---

### 5️⃣ ticketBookingPlanee.java

Interface kosong (marker interface) yang digunakan hanya sebagai penanda bahwa kelas tertentu adalah bagian dari sistem pemesanan tiket pesawat.

```java
/**
 * Marker interface untuk sistem pemesanan tiket pesawat.
 */
public interface ticketBookingPlanee {
}
```

---

## 🧮 Rumus Perhitungan Harga

Rumus total harga tiket:

```
totalPrice = price + (price * 0.1)
```

Artinya, ada tambahan pajak sebesar 10%.

---

## 🧰 Cara Menjalankan Program

1. Buka **IntelliJ IDEA**
2. Buat project baru → buat package bernama `after`
3. Tambahkan semua file di atas ke package tersebut
4. Jalankan file `MainApp.java`
5. Masukkan data sesuai perintah di terminal

---

## 🧾 Contoh Output

```
Enter name: Sopi
Enter destination: Bali
Enter seat number: 12
Enter price: 1000000
=== Flight Ticket Info ===
Name: Sopi
Destination: Bali
Seat Number: 12
Total Price: 1100000.0
```

---

## 📚 Dokumentasi JavaDoc

Seluruh file sudah dilengkapi dengan komentar JavaDoc.
Untuk menghasilkan dokumentasi HTML:

1. Klik menu **Tools → Generate JavaDoc**
2. Pilih folder `src/after`
3. Pilih lokasi penyimpanan (misalnya `docs/`)
4. Klik **OK**
   Hasilnya akan muncul dalam bentuk halaman web berisi dokumentasi setiap class dan method.

---

## 👩‍💻 Pembuat

**Nama:** Nurul Islam
**NIM:** 126

---

## 🏁 Kesimpulan

Proyek ini memperlihatkan penerapan prinsip **OOP (Object-Oriented Programming)** pada Java secara terstruktur:

* `Ticket` → sebagai abstraksi dasar tiket
* `FlightTicket` → implementasi nyata dari tiket pesawat
* `Bookable` → interface untuk menandai objek yang bisa dipesan
* `MainApp` → menjalankan keseluruhan proses input-output


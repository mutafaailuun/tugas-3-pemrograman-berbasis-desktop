import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

// 1. ABSTRACT CLASS (Konsep Abstraksi)
abstract class MenuItem {
    // Encapsulation: Atribut private 
    private String nama;
    private double harga;
    private String kategori;

    public MenuItem(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    // Getter dan Setter untuk Encapsulation
    public String getNama() { return nama; }
    public double getHarga() { return harga; }
    public String getKategori() { return kategori; }
    public void setNama(String nama) { this.nama = nama; }

    // Abstract method (Polymorphism)
    public abstract void tampilMenu();
}

// 2. SUBCLASS MAKANAN (Inheritance) 
class Makanan extends MenuItem {
    private String jenisMakanan; // Misal: Gorengan, Bakar, Kuah

    public Makanan(String nama, double harga, String jenisMakanan) {
        super(nama, harga, "Makanan");
        this.jenisMakanan = jenisMakanan;
    }

    public String getJenisMakanan() { return jenisMakanan; }

    @Override
    public void tampilMenu() { // Implementasi Polymorphism
        System.out.println("Makanan : " + getNama() + " | Harga: Rp" + getHarga() + " | Jenis: " + jenisMakanan);
    }
}

// 3. SUBCLASS MINUMAN (Inheritance)
class Minuman extends MenuItem {
    private String jenisMinuman; // Misal: Dingin, Panas

    public Minuman(String nama, double harga, String jenisMinuman) {
        super(nama, harga, "Minuman");
        this.jenisMinuman = jenisMinuman;
    }

    public String getJenisMinuman() { return jenisMinuman; }

    @Override
    public void tampilMenu() { // Implementasi Polymorphism
        System.out.println("Minuman : " + getNama() + " | Harga: Rp" + getHarga() + " | Jenis: " + jenisMinuman);
    }
}

// 4. SUBCLASS DISKON (Inheritance)
class Diskon extends MenuItem {
    private double besarDiskon;

    public Diskon(String nama, double besarDiskon) {
        super(nama, 0, "Diskon"); // Harga 0 karena ini adalah pengurang harga
        this.besarDiskon = besarDiskon;
    }

    public double getBesarDiskon() { return besarDiskon; }

    @Override
    public void tampilMenu() { // Implementasi Polymorphism
        System.out.println("Diskon  : " + getNama() + " | Potongan: Rp" + besarDiskon);
    }
}

// 5. MAIN CLASS (Logika Utama, I/O, Exception)
public class ManajemenRestoran {
    // ArrayList untuk menyimpan menu dan pesanan
    private static ArrayList<MenuItem> daftarMenu = new ArrayList<>();
    private static ArrayList<MenuItem> pesananPelanggan = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static final String FILE_MENU = "menu.txt"; // File teks untuk menu 

    public static void main(String[] args) {
        // Memuat data menu dari file saat program mulai 
        muatMenuDariFile();

        boolean running = true;
        while (running) {
            System.out.println("\n=== APLIKASI MANAJEMEN RESTORAN ===");
            System.out.println("1. Tambah Item Baru (Makanan/Minuman/Diskon)");
            System.out.println("2. Tampilkan Menu Restoran");
            System.out.println("3. Buat Pesanan Pelanggan");
            System.out.println("4. Tampilkan Struk & Bayar");
            System.out.println("5. Simpan Menu & Keluar");
            System.out.print("Pilih menu (1-5): ");

            try {
                // Exception Handling untuk input 
                int pilihan = Integer.parseInt(scanner.nextLine());

                switch (pilihan) {
                    case 1:
                        tambahItemMenu();
                        break;
                    case 2:
                        tampilkanDaftarMenu();
                        break;
                    case 3:
                        buatPesanan();
                        break;
                    case 4:
                        cetakStruk();
                        break;
                    case 5:
                        simpanMenuKeFile(); // Operasi File 
                        System.out.println("Terima kasih telah menggunakan aplikasi.");
                        running = false;
                        break;
                    default:
                        System.out.println("Pilihan tidak valid.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Masukkan angka yang valid! [Exception Caught]");
            } catch (Exception e) {
                System.out.println("Terjadi kesalahan: " + e.getMessage());
            }
        }
    }

    // Fitur 1: Menambah Item
    private static void tambahItemMenu() {
        System.out.println("\n--- Tambah Item Menu ---");
        System.out.println("1. Makanan");
        System.out.println("2. Minuman");
        System.out.println("3. Diskon");
        System.out.print("Pilih jenis (1-3): ");
        String jenis = scanner.nextLine();

        System.out.print("Masukkan Nama: ");
        String nama = scanner.nextLine();

        if (jenis.equals("1")) {
            System.out.print("Masukkan Harga: ");
            double harga = Double.parseDouble(scanner.nextLine());
            System.out.print("Jenis Makanan (cth: Gorengan): ");
            String varian = scanner.nextLine();
            daftarMenu.add(new Makanan(nama, harga, varian));
        } else if (jenis.equals("2")) {
            System.out.print("Masukkan Harga: ");
            double harga = Double.parseDouble(scanner.nextLine());
            System.out.print("Jenis Minuman (cth: Dingin): ");
            String varian = scanner.nextLine();
            daftarMenu.add(new Minuman(nama, harga, varian));
        } else if (jenis.equals("3")) {
            System.out.print("Masukkan Besar Potongan (Rp): ");
            double potongan = Double.parseDouble(scanner.nextLine());
            daftarMenu.add(new Diskon(nama, potongan));
        } else {
            System.out.println("Jenis salah.");
        }
        System.out.println("Item berhasil ditambahkan!");
    }

    // Fitur 2: Menampilkan Menu
    private static void tampilkanDaftarMenu() {
        System.out.println("\n--- Daftar Menu Restoran ---");
        if (daftarMenu.isEmpty()) {
            System.out.println("Menu masih kosong.");
        } else {
            int i = 1;
            for (MenuItem item : daftarMenu) {
                System.out.print(i + ". ");
                item.tampilMenu(); // Polymorphism berjalan disini
                i++;
            }
        }
    }

    // Fitur 3: Menerima Pesanan
    private static void buatPesanan() {
        tampilkanDaftarMenu();
        if (daftarMenu.isEmpty()) return;

        System.out.println("\nMasukkan nomor menu untuk memesan (ketik 0 untuk selesai):");
        while (true) {
            try {
                System.out.print("Pilih nomor: ");
                int nomor = Integer.parseInt(scanner.nextLine());

                if (nomor == 0) break;
                
                // Exception logic: Mengakses index di luar batas
                if (nomor < 1 || nomor > daftarMenu.size()) {
                    throw new IndexOutOfBoundsException("Nomor menu tidak tersedia.");
                }

                MenuItem itemDipilih = daftarMenu.get(nomor - 1);
                pesananPelanggan.add(itemDipilih);
                System.out.println(itemDipilih.getNama() + " ditambahkan ke pesanan.");

            } catch (NumberFormatException e) {
                System.out.println("Input harus angka.");
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // Fitur 4 & 9: Hitung Total dan Simpan Struk ke File
    private static void cetakStruk() {
        if (pesananPelanggan.isEmpty()) {
            System.out.println("Belum ada pesanan.");
            return;
        }

        double totalHarga = 0;
        double totalDiskon = 0;
        StringBuilder strukContent = new StringBuilder();

        strukContent.append("\n=== STRUK PESANAN ===\n");
        for (MenuItem item : pesananPelanggan) {
            if (item instanceof Diskon) {
                totalDiskon += ((Diskon) item).getBesarDiskon();
                strukContent.append("DISKON: ").append(item.getNama()).append(" -Rp").append(((Diskon) item).getBesarDiskon()).append("\n");
            } else {
                totalHarga += item.getHarga();
                strukContent.append(item.getNama()).append("\tRp").append(item.getHarga()).append("\n");
            }
        }

        double grandTotal = totalHarga - totalDiskon;
        if (grandTotal < 0) grandTotal = 0;

        strukContent.append("---------------------\n");
        strukContent.append("Total Item: Rp").append(totalHarga).append("\n");
        strukContent.append("Total Diskon: Rp").append(totalDiskon).append("\n");
        strukContent.append("GRAND TOTAL: Rp").append(grandTotal).append("\n");
        strukContent.append("=====================\n");

        // Tampilkan ke layar
        System.out.println(strukContent.toString());

        // Simpan ke file teks (Operasi File)
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("struk_pesanan.txt"))) {
            writer.write(strukContent.toString());
            System.out.println("Struk berhasil disimpan ke 'struk_pesanan.txt'.");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan struk: " + e.getMessage());
        }

        // Reset pesanan setelah bayar
        pesananPelanggan.clear();
    }

    // Operasi File: Simpan Menu 
    private static void simpanMenuKeFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_MENU))) {
            for (MenuItem item : daftarMenu) {
                // Format: Tipe;Nama;Harga;AtributKhusus
                String line = "";
                if (item instanceof Makanan) {
                    line = "Makanan;" + item.getNama() + ";" + item.getHarga() + ";" + ((Makanan) item).getJenisMakanan();
                } else if (item instanceof Minuman) {
                    line = "Minuman;" + item.getNama() + ";" + item.getHarga() + ";" + ((Minuman) item).getJenisMinuman();
                } else if (item instanceof Diskon) {
                    line = "Diskon;" + item.getNama() + ";0;" + ((Diskon) item).getBesarDiskon();
                }
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Data menu berhasil disimpan.");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan menu: " + e.getMessage());
        }
    }

    // Operasi File: Muat Menu 
    private static void muatMenuDariFile() {
        File file = new File(FILE_MENU);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 4) {
                    String tipe = parts[0];
                    String nama = parts[1];
                    double harga = Double.parseDouble(parts[2]);
                    String attr = parts[3];

                    if (tipe.equals("Makanan")) {
                        daftarMenu.add(new Makanan(nama, harga, attr));
                    } else if (tipe.equals("Minuman")) {
                        daftarMenu.add(new Minuman(nama, harga, attr));
                    } else if (tipe.equals("Diskon")) {
                        daftarMenu.add(new Diskon(nama, Double.parseDouble(attr)));
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Gagal memuat menu: " + e.getMessage());
        }
    }
}
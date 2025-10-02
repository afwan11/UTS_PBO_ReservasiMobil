import java.util.ArrayList;
import java.util.Scanner;
import model.*;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ArrayList<Mobil> daftarMobil = new ArrayList<>();
        ArrayList<Customer> daftarCustomer = new ArrayList<>();
        ArrayList<Sewa> daftarSewa = new ArrayList<>();

        int pilihan;
        do {
            System.out.println("\n=== SISTEM RENTAL MOBIL ===");
            System.out.println("1. Tambah Mobil");
            System.out.println("2. Tambah Customer");
            System.out.println("3. Catat Sewa");
            System.out.println("4. Lihat Semua Mobil");
            System.out.println("5. Lihat Semua Customer");
            System.out.println("6. Riwayat Sewa");
            System.out.println("7. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
               case 1:
                System.out.print("Plat Nomor: ");
                String platNomor = input.nextLine();
                System.out.print("Merk Mobil: ");
                String merk = input.nextLine();
                System.out.print("Harga per Hari: ");
                int harga = input.nextInt();
                input.nextLine();

                daftarMobil.add(new Mobil(platNomor, merk, harga));
                System.out.println("Mobil berhasil ditambahkan!");
                break;

                case 2:
                    System.out.print("Nama Customer: ");
                    String nama = input.nextLine();
                    System.out.print("Nomor KTP: ");
                    String ktp = input.nextLine();

                    daftarCustomer.add(new Customer(nama, ktp));
                    System.out.println("Customer berhasil ditambahkan!");
                    break;

                case 3:
                    System.out.print("Plat Nomor Mobil yang disewa: ");
                    String cariPlat = input.nextLine();
                    Mobil pilihMobil = null;
                    for (Mobil m : daftarMobil) {
                        if (m.getPlatNomor().equalsIgnoreCase(cariPlat) && m.isTersedia()) {
                            pilihMobil = m;
                            break;
                        }
                    }
                    if (pilihMobil == null) {
                        System.out.println("Mobil tidak ditemukan atau sedang disewa!");
                        break;
                    }

                    System.out.print("Masukkan nama atau KTP customer: ");
                    String cariCustomer = input.nextLine();
                    Customer pilihCustomer = null;
                    for (Customer c : daftarCustomer) {
                        if (c.getNama().equalsIgnoreCase(cariCustomer) || c.getKtp().equalsIgnoreCase(cariCustomer)) {
                            pilihCustomer = c;
                            break;
                        }
                    }
                    if (pilihCustomer == null) {
                        System.out.println("Customer tidak ditemukan!");
                        break;
                    }

                    System.out.print("Lama sewa (hari): ");
                    int lama = input.nextInt();
                    input.nextLine();

                    Sewa sewa = new Sewa(pilihMobil, pilihCustomer, lama);
                    daftarSewa.add(sewa);
                    System.out.println("Sewa berhasil dicatat!");
                    break;

                case 4:
                    if (daftarMobil.isEmpty()) {
                        System.out.println("Belum ada mobil!");
                    } else {
                        System.out.println("\nDaftar Mobil:");
                        for (Mobil m : daftarMobil) {
                            m.tampilkanData();
                        }
                    }
                    break;

                case 5:
                    if (daftarCustomer.isEmpty()) {
                        System.out.println("Belum ada customer!");
                    } else {
                        System.out.println("\nDaftar Customer:");
                        for (Customer c : daftarCustomer) {
                            c.tampilkanData();
                        }
                    }
                    break;

                case 6:
                    if (daftarSewa.isEmpty()) {
                        System.out.println("Belum ada riwayat sewa!");
                    } else {
                        System.out.println("\nRiwayat Sewa:");
                        for (Sewa s : daftarSewa) {
                            s.tampilkanData();
                        }
                    }
                    break;

                case 7:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 7);

        input.close();
    }
}

package model;

public class Customer {
    private String nama;
    private String ktp;

    public Customer(String nama, String ktp) {
        this.nama = nama;
        this.ktp = ktp;
    }

    public String getNama() { return nama; }
    public String getKtp() { return ktp; }

    public void tampilkanData() {
        System.out.println(nama + " - KTP: " + ktp);
    }
}

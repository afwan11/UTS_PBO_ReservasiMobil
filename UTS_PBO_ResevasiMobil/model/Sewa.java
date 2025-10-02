package model;

public class Sewa {
    private Mobil mobil;
    private Customer customer;
    private int lamaSewa;
    private int totalBiaya;

    public Sewa(Mobil mobil, Customer customer, int lamaSewa) {
        this.mobil = mobil;
        this.customer = customer;
        this.lamaSewa = lamaSewa;
        this.totalBiaya = mobil.getHargaPerHari() * lamaSewa;
        mobil.setTersedia(false);
    }

    public void tampilkanData() {
        System.out.println(customer.getNama() + " menyewa " + mobil.getMerk() +
                " (" + mobil.getPlatNomor() + ") selama " + lamaSewa + " hari - Biaya: Rp" + totalBiaya);
    }
}

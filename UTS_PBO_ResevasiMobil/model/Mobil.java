package model;

public class Mobil {
    private String platNomor;
    private String merk;
    private int hargaPerHari;
    private boolean tersedia;

    public Mobil(String platNomor, String merk, int hargaPerHari) {
        this.platNomor = platNomor;
        this.merk = merk;
        this.hargaPerHari = hargaPerHari;
        this.tersedia = true;
    }

    public String getPlatNomor() { return platNomor; }
    public String getMerk() { return merk; }
    public int getHargaPerHari() { return hargaPerHari; }
    public boolean isTersedia() { return tersedia; }
    public void setTersedia(boolean tersedia) { this.tersedia = tersedia; }

    public void tampilkanData() {
        String status = tersedia ? "Tersedia" : "Disewa";
        System.out.println(platNomor + " - " + merk + " - Rp" + hargaPerHari + "/hari - " + status);
    }
}

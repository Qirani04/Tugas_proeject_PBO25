public abstract class Kendaraan {
    private String merk;
    private String platNomor;
    private double hargaSewaPerHari;

    public Kendaraan(String merk, String platNomor, double hargaSewaPerHari) {
        this.merk = merk;
        this.platNomor = platNomor;
        this.hargaSewaPerHari = hargaSewaPerHari;
    }

    public String getMerk() { return merk; }
    public double getHargaSewa() { return hargaSewaPerHari; }

    public abstract double hitungTotalSewa(int hari);
}
public class MobilEkonomi extends Kendaraan {
    public MobilEkonomi(String merk, String platNomor, double hargaSewaPerHari) {
        super(merk, platNomor, hargaSewaPerHari);
    }

    @Override
    public double hitungTotalSewa(int hari) {
        return getHargaSewa() * hari;
    }
}
public class MobilMewah extends Kendaraan {
    public MobilMewah(String merk, String platNomor, double hargaSewaPerHari) {
        super(merk, platNomor, hargaSewaPerHari);
    }

    @Override
    public double hitungTotalSewa(int hari) {
        // Harga sewa harian + asuransi tetap Rp 200.000 per transaksi
        return (getHargaSewa() * hari) + 200000;
    }
}
package latihan3;

public class RentalTransaction {
    // Properties
    private String namaPelanggan;
    private Vehicle kendaraan;
    private int durasiHari;
    private double totalBiaya;

    // Constructor
    public RentalTransaction(String namaPelanggan, Vehicle kendaraan, int durasiHari) {
        // TODO: Implementasi
        this.namaPelanggan = namaPelanggan;
        this.kendaraan = kendaraan;
        this.durasiHari = durasiHari;
        // TODO: Calculate total biaya
        this.totalBiaya = kendaraan.hitungBiayaRental(durasiHari);
    }

    // Method display rental details
    public void displayRentalDetails() {
        // TODO: Print detail rental
        System.out.println("\n=== RENTAL DETAILS ===");
        System.out.println("Rental untuk: " + namaPelanggan);
        System.out.println("Kendaraan: " + kendaraan.getMerk() + " " + kendaraan.getModel() + " (" + (kendaraan instanceof Car ? "Mobil" : "Motor") + ")");
        System.out.println("Durasi: " + durasiHari + " hari");
        System.out.println("Biaya per hari: Rp " + kendaraan.getHargaRentalPerHari());
        System.out.println("Total biaya: Rp " + totalBiaya);
    }

    // Getters
    public double getTotalBiaya() {
        return totalBiaya;
    }

    public Vehicle getKendaraan() {
        return kendaraan;
    }
}

public class Rental implements Transaksi {
    private Supir supir;
    private Mobil mobil;
    private boolean dipinjam;

    public Rental(Supir supir, Mobil mobil) {
        this.supir = supir;
        this.mobil = mobil;
        this.dipinjam = false;
    }

    @Override
    public void pinjam() {
        if (!dipinjam) {
            dipinjam = true;
            System.out.println("Mobil dipinjam.");
        } else {
            System.out.println("Mobil sudah dalam status dipinjam.");
        }
    }

    @Override
    public void kembalikan() {
        if (dipinjam) {
            dipinjam = false;
            System.out.println("Mobil telah dikembalikan.");
        } else {
            System.out.println("Mobil belum dipinjam.");
        }
    }

    public void infoRental() {
        supir.tampilkanInfo();
        mobil.infoKendaraan();
        System.out.println("Status: " + (dipinjam ? "Dipinjam" : "Tersedia"));
    }
}

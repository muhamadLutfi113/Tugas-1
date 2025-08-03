public class Mobil extends Kendaraan {
    public Mobil(String nomorPolisi, String merekMobil) {
        super(nomorPolisi, merekMobil);
    }

    @Override
    public void infoKendaraan() {
        System.out.println("Mobil " + merekMobil + " - " + nomorPolisi);
    }
}

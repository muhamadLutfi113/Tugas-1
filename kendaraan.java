public abstract class Kendaraan {
    protected String nomorPolisi;
    protected String merekMobil;

    public Kendaraan(String nomorPolisi, String merekMobil) {
        this.nomorPolisi = nomorPolisi;
        this.merekMobil = merekMobil;
    }

    public abstract void infoKendaraan();
}

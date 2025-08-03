public class Supir {
    private String NIP;
    private String nama;

    public Supir(String NIP, String nama) {
        this.NIP = NIP;
        this.nama = nama;
    }

    public void tampilkanInfo() {
        System.out.println("Supir: " + nama + " (NIP: " + NIP + ")");
    }
}

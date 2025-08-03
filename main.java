public class Main {
    public static void main(String[] args) {
        Supir supir1 = new Supir("001", "Budi");
        Mobil mobil1 = new Mobil("AB1234CD", "Toyota Avanza");

        Rental rental1 = new Rental(supir1, mobil1);

        rental1.infoRental();
        rental1.pinjam();
        rental1.infoRental();
        rental1.kembalikan();
        rental1.infoRental();
    }
}

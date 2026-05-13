public class Programmer extends Karyawan {
    private double gajiPokok;

    public Programmer(String nama, double gajiPokok) {
        super(nama);
        this.gajiPokok = gajiPokok;
    }

    // Mengimplementasikan logika hitungGaji
    @Override
    public double hitungGaji() {
        return gajiPokok;
    }
}
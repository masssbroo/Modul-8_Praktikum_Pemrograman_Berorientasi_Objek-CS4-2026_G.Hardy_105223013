public class Main {
    public static void main(String[] args) {
        Programmer myProgrammer = new Programmer("Glory Hardy", 10000000.0);

        System.out.println("Nama Karyawan : " + myProgrammer.nama);
        System.out.println("Total Gaji    : Rp " + String.format("%,.0f", myProgrammer.hitungGaji()));
    }
}
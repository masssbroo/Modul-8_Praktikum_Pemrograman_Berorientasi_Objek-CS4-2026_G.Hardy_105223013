import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        KartuKredit kk = new KartuKredit("Glory Hardy", 500000, "1234-5678-9012");
        EWallet ew = new EWallet("Febriando", 150000, "08123456789");

        ArrayList<Pembayaran> daftarTransaksi = new ArrayList<>();
        daftarTransaksi.add(kk);
        daftarTransaksi.add(ew);

        for (Pembayaran p : daftarTransaksi) {
            System.out.println("-----------------------------------");
            p.tampilkanDetail();

            if (p instanceof Keamanan) {
                Keamanan kmn = (Keamanan) p;
                
                if (kmn.autentikasi()) {
                    p.prosesPembayaran();
                }
            }
        }
        System.out.println("-----------------------------------");
    }
}
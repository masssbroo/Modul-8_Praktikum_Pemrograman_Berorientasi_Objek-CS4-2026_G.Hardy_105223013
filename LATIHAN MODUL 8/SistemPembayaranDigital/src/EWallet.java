public class EWallet extends Pembayaran implements Keamanan {
    private String nomorHP;

    public EWallet(String namaPembayar, double nominal, String nomorHP) {
        super(namaPembayar, nominal);
        this.nomorHP = nomorHP;
    }

    @Override
    public boolean autentikasi() {
        System.out.println("Autentikasi E-Wallet (" + nomorHP + ") berhasil!");
        return true;
    }

    @Override
    public void prosesPembayaran() {
        System.out.println("Pembayaran melalui E-Wallet tidak dikenakan biaya admin.");
        System.out.println("Total tagihan: Rp " + nominal);
    }
}
public class Main {
    public static void main(String[] args) {
        // Instansiasi objek sesuai studi kasus
        PengirimanDarat darat = new PengirimanDarat("DRT-001", 50.0, 100.0, "Tronton");
        PengirimanUdara udara = new PengirimanUdara("UDR-999", 10.0, 800.0, "GA-123", 5000000.0);

        // Update status pengiriman
        darat.updateStatus("Sedang di jalan tol Cipali");
        udara.updateStatus("Transit di Bandara Soekarno-Hatta");

        // Simpan ke array polymorphism
        LayananPengiriman[] daftarKargo = {darat, udara};

        for (LayananPengiriman kargo : daftarKargo) {
            System.out.println("==========================================");
            kargo.cetakResi();
            
            // Casting ke LacakKargo untuk cek lokasi
            if (kargo instanceof LacakKargo) {
                System.out.println("Status Terakhir: " + ((LacakKargo) kargo).cekLokasiTerakhir());
            }

            double ongkosDasar = kargo.hitungOngkosKirim();
            double totalTagihan = ongkosDasar;

            // Cek fitur asuransi menggunakan instanceof
            if (kargo instanceof Asuransi) {
                Asuransi asr = (Asuransi) kargo;
                asr.cetakPolis();
                
                // Mengambil nilai barang (khusus untuk pengiriman udara dalam kasus ini)
                double premi = 0;
                if (kargo instanceof PengirimanUdara) {
                    premi = asr.hitungPremi(((PengirimanUdara) kargo).getNilaiBarang());
                }
                
                System.out.println("Biaya Premi  : Rp " + premi);
                totalTagihan += premi;
            }

            System.out.println("Ongkos Kirim : Rp " + ongkosDasar);
            System.out.println("TOTAL TAGIHAN: Rp " + totalTagihan);
        }
        System.out.println("==========================================");
    }
}
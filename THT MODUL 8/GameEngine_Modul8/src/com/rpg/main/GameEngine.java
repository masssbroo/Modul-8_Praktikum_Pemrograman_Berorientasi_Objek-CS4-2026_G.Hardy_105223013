package com.rpg.main;

import com.rpg.entitas.Monster;
import com.rpg.entitas.Pahlawan;
import java.util.Scanner;

public class GameEngine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Selamat Datang di LOGISTIK-PRO DUNGEON ===");
        System.out.print("Masukkan nama Pahlawan Anda: ");
        String namaPemain = input.nextLine();

        // Inisialisasi Pahlawan
        Pahlawan player = new Pahlawan(namaPemain, 150, 15, 50, 2);

        // Array berisi 3 objek Monster berbeda
        Monster[] daftarMonster = new Monster[3];
        daftarMonster[0] = new Monster("Goblin Kroco", 50, 10, "Minion");
        daftarMonster[1] = new Monster("Orc Petarung", 80, 20, "Warrior");
        daftarMonster[2] = new Monster("Raja Iblis", 120, 30, "Boss");

        System.out.println("\nPetualangan dimulai! " + player.getNama() + " memasuki dungeon.");

        // Loop untuk menghadapi setiap monster berurutan
        for (int i = 0; i < daftarMonster.length; i++) {
            Monster musuhSaatIni = daftarMonster[i];
            System.out.println("\n>>> TANTANGAN BARU: " + musuhSaatIni.getNama() + " muncul! <<<");

            // Battle Loop selama Pahlawan dan Monster masih hidup
            while (player.getHp() > 0 && musuhSaatIni.getHp() > 0) {
                System.out.println("\n---------------------------------");
                player.tampilkanStatus();
                musuhSaatIni.tampilkanStatus();
                System.out.println("---------------------------------");
                
                System.out.println("Pilih Aksi:");
                System.out.println("1. Serang Biasa");
                System.out.println("2. Gunakan Skill (Cost: 20 Mana)");
                System.out.println("3. Bertahan");
                System.out.println("4. Gunakan Item (Heal)");
                System.out.print("Pilihan Anda: ");
                int pilihan = input.nextInt();

                int damageKeMonster = 0;

                // Switch-case aksi pahlawan
                switch (pilihan) {
                    case 1:
                        damageKeMonster = player.serang();
                        break;
                    case 2:
                        damageKeMonster = player.serang("Tebasan Maut", 20);
                        break;
                    case 3:
                        player.bertahan();
                        break;
                    case 4:
                        player.gunakanItem();
                        break;
                    default:
                        System.out.println("Pilihan tidak valid, Anda kehilangan giliran!");
                }

                // Aplikasikan damage ke monster
                if (damageKeMonster > 0) {
                    musuhSaatIni.terimaDamage(damageKeMonster);
                    System.out.println(player.getNama() + " memberikan " + damageKeMonster + " damage ke " + musuhSaatIni.getNama() + "!");
                }

                // Giliran Monster Menyerang (jika masih hidup)
                if (musuhSaatIni.getHp() > 0) {
                    System.out.println("\nGiliran " + musuhSaatIni.getNama() + " menyerang!");
                    // Simulasi AI monster sederhana (misal 80% nyerang, 20% heal)
                    if (Math.random() > 0.2) {
                        int damageKePlayer = musuhSaatIni.serang();
                        player.terimaDamage(damageKePlayer);
                        System.out.println(musuhSaatIni.getNama() + " memberikan " + damageKePlayer + " damage ke Anda!");
                    } else {
                        musuhSaatIni.bertahan(); // Memanggil metode bertahan yang memulihkan HP
                    }
                } else {
                    System.out.println("\n*** " + musuhSaatIni.getNama() + " telah dikalahkan! ***");
                }
            } // Akhir Battle Loop

            // Cek jika pemain mati di tengah jalan
            if (player.getHp() <= 0) {
                break; // Keluar dari loop for jika mati
            }
        } // Akhir Loop Array Monster

        // Pengecekan Kondisi Akhir Game
        System.out.println("\n=================================");
        if (player.getHp() > 0) {
            System.out.println("Selamat " + player.getNama() + ", Anda berhasil menamatkan Dungeon!");
        } else {
            System.out.println("GAME OVER! Pahlawan telah tumbang di medan perang.");
        }
        System.out.println("=================================");
        
        input.close();
    }
}

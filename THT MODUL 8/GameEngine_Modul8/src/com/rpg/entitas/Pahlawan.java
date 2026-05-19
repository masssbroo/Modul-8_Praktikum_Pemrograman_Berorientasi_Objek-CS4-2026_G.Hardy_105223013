package com.rpg.entitas;

import com.rpg.arena.Karakter;

public class Pahlawan extends Karakter {
    private int mana;
    private int level;

    public Pahlawan(String nama, int hp, int baseDamage, int mana, int level) {
        super(nama, hp, baseDamage);
        this.mana = mana;
        this.level = level;
    }

    @Override
    public int serang() {
        return baseDamage * level;
    }

    // Method Overloading untuk serangan dengan skill
    public int serang(String namaSkill, int manaCost) {
        if (this.mana >= manaCost) {
            this.mana -= manaCost;
            System.out.println(nama + " menggunakan skill " + namaSkill + "!");
            return baseDamage * level * 2;
        } else {
            System.out.println("Mana tidak cukup untuk menggunakan skill!");
            return 0;
        }
    }

    @Override
    public void bertahan() {
        this.isDefending = true;
        System.out.println(nama + " bersiaga dan mengurangi damage yang akan diterima!");
    }

    @Override
    public void gunakanItem() {
        this.hp += 30;
        System.out.println(nama + " menggunakan item pemulih! HP bertambah 30.");
    }

    @Override
    public void tampilkanStatus() {
        System.out.println("--- Status Pahlawan ---");
        System.out.println("Nama  : " + nama);
        System.out.println("HP    : " + hp);
        System.out.println("Mana  : " + mana);
        System.out.println("Level : " + level);
    }
}

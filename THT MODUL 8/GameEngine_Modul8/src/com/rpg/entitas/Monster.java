package com.rpg.entitas;

import com.rpg.arena.Karakter;

public class Monster extends Karakter {
    private String tipeMonster;

    public Monster(String nama, int hp, int baseDamage, String tipeMonster) {
        super(nama, hp, baseDamage);
        this.tipeMonster = tipeMonster;
    }

    public String getTipeMonster() { return tipeMonster; }
    public void setTipeMonster(String tipeMonster) { this.tipeMonster = tipeMonster; }

    @Override
    public int serang() {
        return baseDamage;
    }

    @Override
    public void bertahan() {
        int healAmount = 10;
        this.hp += healAmount;
        System.out.println(nama + " memulihkan diri! HP bertambah " + healAmount + ".");
    }

    @Override
    public void gunakanItem() {
        System.out.println(nama + " tidak memiliki item untuk digunakan.");
    }

    @Override
    public void tampilkanStatus() {
        System.out.println("--- Status Monster ---");
        System.out.println("Nama  : " + nama);
        System.out.println("HP    : " + hp);
        System.out.println("Tipe  : " + tipeMonster);
    }
}

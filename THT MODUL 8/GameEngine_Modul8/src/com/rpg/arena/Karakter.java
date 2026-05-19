package com.rpg.arena;

public abstract class Karakter implements AksiBertarung {
    protected String nama;
    protected int hp;
    protected int baseDamage;
    protected boolean isDefending;

    // Constructor
    public Karakter(String nama, int hp, int baseDamage) {
        this.nama = nama;
        this.hp = hp;
        this.baseDamage = baseDamage;
        this.isDefending = false; // Diatur default false sesuai instruksi
    }

    // Getter dan Setter
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    
    public int getHp() { return hp; }
    public void setHp(int hp) { this.hp = hp; }

    public int getBaseDamage() { return baseDamage; }
    public void setBaseDamage(int baseDamage) { this.baseDamage = baseDamage; }

    public boolean isDefending() { return isDefending; }
    public void setDefending(boolean defending) { isDefending = defending; }

    // Metode terimaDamage
    public void terimaDamage(int damage) {
        if (isDefending) {
            damage = damage / 2;
            isDefending = false; // Kembalikan status setelah menerima serangan
        }
        hp -= damage;
        if (hp < 0) {
            hp = 0; // Memastikan HP mentok di nol
        }
    }

    // Metode abstrak
    public abstract void tampilkanStatus();
}

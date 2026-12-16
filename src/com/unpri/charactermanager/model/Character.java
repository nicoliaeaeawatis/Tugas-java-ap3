
package com.unpri.charactermanager.model;

/**
 * Class Character menyimpan data dan informasi karakter.
 * Setiap karakter memiliki nama, role, level, HP, attack, dan mana.
 */
public class Character {

    private String name;
    private CharacterType type;
    private int level;
    private int hitPoints;
    private int attack;
    private int mana;

    // Constructor pertama
    public Character(String name, CharacterType type) {
        this.name = name;
        this.type = type;
        this.level = 1;
        this.hitPoints = 100;
        this.attack = 10;
        this.mana = 0;
    }

    // Constructor kedua
    public Character(
        String name,
        CharacterType type,
        int level,
        int hitPoints,
        int attack
    ) {
        this.name = name;
        this.type = type;
        this.level = level;
        this.hitPoints = hitPoints;
        this.attack = attack;
        this.mana = 0;
    }

    // Mengambil nama karakter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Mengambil dan mengubah role karakter
    public CharacterType getType() {
        return type;
    }

    public void setType(CharacterType type) {
        this.type = type;
    }

    // Mengambil dan mengubah level karakter
    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
        this.hitPoints = 100 + (level - 1) * 20;
        this.attack = 10 + (level - 1) * 5;
    }

    // Mengambil dan mengubah HP
    public int getHitPoints() {
        return hitPoints;
    }

    public void setHitPoints(int hitPoints) {
        this.hitPoints = hitPoints;
    }

    // Mengambil dan mengubah attack
    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    // Mengambil dan mengubah mana
    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        if (mana < 0) {
            throw new IllegalArgumentException(
                "Mana tidak boleh bernilai negatif."
            );
        }

        this.mana = mana;
    }

    // Memeriksa apakah karakter masih hidup
    public boolean isAlive() {
        return hitPoints > 0;
    }

    // Menampilkan informasi karakter
    @Override
public boolean equals(Object obj) {

    if (this == obj) {
        return true;
    }

    if (!(obj instanceof Character)) {
        return false;
    }

    Character other = (Character) obj;

    if (name == null) {
        return other.name == null;
    }

    return other.name != null && name.equalsIgnoreCase(other.name);
}

@Override
public int hashCode() {
    return name == null ? 0 : name.toLowerCase(java.util.Locale.ROOT).hashCode();
}
}

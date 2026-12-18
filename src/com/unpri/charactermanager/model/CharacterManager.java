package com.unpri.charactermanager.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Mengelola daftar karakter: menambah, mencari, menghapus, dan menghitung
 * statistik sederhana. Daftar internal bersifat private sehingga tidak dapat
 * diubah langsung dari luar class.
 */
public class CharacterManager {

    private final ArrayList<Character> characters;

    /**
     * Membuat CharacterManager dengan daftar karakter kosong.
     */
    public CharacterManager() {
        characters = new ArrayList<>();
    }

    /**
     * Menambahkan karakter baru ke daftar. Penambahan ditolak jika karakter
     * null, namanya null atau kosong, atau nama sudah dipakai (tanpa
     * membedakan huruf besar dan kecil).
     *
     * @param character karakter yang akan ditambahkan
     * @return true jika berhasil ditambahkan, false jika ditolak
     */
    public boolean addCharacter(Character character) {

        if (character == null || character.getName() == null
                || character.getName().trim().isEmpty()) {
            return false;
        }

        if (findByName(character.getName()) != null) {
            return false;
        }

        characters.add(character);
        return true;
    }

    /**
     * Mencari karakter berdasarkan nama tanpa membedakan huruf besar dan kecil.
     *
     * @param name nama karakter yang dicari
     * @return karakter yang ditemukan, atau null jika tidak ada atau name null
     */
    public Character findByName(String name) {

        if (name == null) {
            return null;
        }

        for (Character character : characters) {
            if (character.getName().equalsIgnoreCase(name)) {
                return character;
            }
        }

        return null;
    }

    /**
     * Menghapus karakter berdasarkan nama.
     *
     * @param name nama karakter yang akan dihapus
     * @return true jika karakter ditemukan dan dihapus, false jika tidak ada
     */
    public boolean removeCharacter(String name) {

        Character character = findByName(name);

        if (character != null) {
            characters.remove(character);
            return true;
        }

        return false;
    }

    /**
     * Menghitung jumlah karakter yang tersimpan.
     *
     * @return jumlah karakter
     */
    public int getTotalCharacters() {
        return characters.size();
    }

    /**
     * Mengembalikan salinan daftar karakter (defensive copy). Mengubah daftar
     * hasil tidak memengaruhi daftar internal, tetapi objek Character di
     * dalamnya tetap objek yang sama (shallow copy).
     *
     * @return salinan daftar seluruh karakter
     */
    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    /**
     * Menghitung rata-rata level seluruh karakter.
     *
     * @return rata-rata level, atau 0.0 jika daftar kosong
     */
    public double getAverageLevel() {

        if (characters.isEmpty()) {
            return 0.0;
        }

        int total = 0;

        for (Character character : characters) {
            total += character.getLevel();
        }

        return (double) total / characters.size();
    }

    /**
     * Mencari semua karakter dengan tipe tertentu.
     *
     * @param type tipe karakter yang dicari
     * @return daftar baru berisi karakter bertipe tersebut; kosong jika type
     *         null atau tidak ada yang cocok
     */
    public List<Character> findByType(CharacterType type) {

        List<Character> result = new ArrayList<>();

        if (type == null) {
            return result;
        }

        for (Character character : characters) {
            if (character.getType() == type) {
                result.add(character);
            }
        }

        return result;
    }

    /**
     * Mencari karakter dengan nilai attack tertinggi. Method ini hanya
     * membaca data dan tidak mengubah daftar internal.
     *
     * @return karakter dengan attack tertinggi, atau null jika daftar kosong
     */
    public Character findStrongest() {

        Character strongest = null;

        for (Character character : characters) {
            if (strongest == null || character.getAttack() > strongest.getAttack()) {
                strongest = character;
            }
        }

        return strongest;
    }
}
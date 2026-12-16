
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

public class Main {

    public static void main(String[] args) {

        CharacterManager manager = new CharacterManager();

        System.out.println("=== TEST GET AVERAGE LEVEL ===");

        // Menguji ketika daftar karakter kosong
        System.out.println("Rata-rata saat kosong: "
                + manager.getAverageLevel());

        // Menambahkan karakter
        manager.addCharacter(
                new Character("Arjuna", CharacterType.WARRIOR, 5, 150, 30)
        );

        manager.addCharacter(
                new Character("Merlin", CharacterType.MAGE, 8, 180, 40)
        );

        manager.addCharacter(
                new Character("Athena", CharacterType.WARRIOR, 12, 220, 50)
        );

        manager.addCharacter(
                new Character("Legolas", CharacterType.ARCHER, 15, 250, 60)
        );

        // Menguji rata-rata level
        System.out.println("Rata-rata level: "
                + manager.getAverageLevel());

        System.out.println("\n=== TEST FIND BY TYPE ===");

        // Mencari karakter bertipe WARRIOR
        System.out.println("Karakter WARRIOR:");

        for (Character character :
                manager.findByType(CharacterType.WARRIOR)) {
            System.out.println(character);
        }

        // Mencari karakter bertipe MAGE
        System.out.println("Karakter MAGE:");

        for (Character character :
                manager.findByType(CharacterType.MAGE)) {
            System.out.println(character);
        }

        System.out.println("\n=== TEST EQUALS ===");

        Character hero1 = new Character(
                "Arthur", CharacterType.WARRIOR
        );

        Character hero2 = new Character(
                "arthur", CharacterType.MAGE
        );

        System.out.println("Apakah kedua karakter sama? "
                + hero1.equals(hero2));
    }
}

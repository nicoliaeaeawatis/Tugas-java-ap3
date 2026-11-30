
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.view.MainWindow;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        CharacterManager manager = new CharacterManager();

        // Menambahkan data karakter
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

        manager.addCharacter(
                new Character("Kage", CharacterType.ASSASSIN, 20, 300, 70)
        );

        manager.addCharacter(
                new Character("Saitama", CharacterType.WARRIOR, 50, 600, 100)
        );

        // Menjalankan GUI
        SwingUtilities.invokeLater(() -> {
            new MainWindow(manager);
        });
    }
}

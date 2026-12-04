package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.view.MainWindow;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            CharacterManager manager = new CharacterManager();

            manager.addCharacter(
                new Character("Arthur", CharacterType.WARRIOR, 5, 150, 40)
            );

            manager.addCharacter(
                new Character("Merlin", CharacterType.MAGE, 3, 120, 60)
            );

            manager.addCharacter(
                new Character("Robin", CharacterType.ARCHER, 4, 100, 35)
            );

            MainWindow window = new MainWindow(manager);
            window.setVisible(true);

        });
    }
}
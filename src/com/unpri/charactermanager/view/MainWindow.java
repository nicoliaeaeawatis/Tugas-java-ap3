
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MainWindow extends JFrame {

    private final CharacterManager manager;
    private final JPanel characterPanel;
    private final JLabel averageLevelLabel;

    public MainWindow(CharacterManager manager) {

        this.manager = manager;

        setTitle("Character Manager v0.3");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        // JUDUL
        JLabel titleLabel = new JLabel(
                "=== Daftar Karakter Game ===",
                SwingConstants.CENTER
        );

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 20)
        );

        titleLabel.setBorder(
                BorderFactory.createEmptyBorder(20, 10, 15, 10)
        );

        add(titleLabel, BorderLayout.NORTH);

        // DAFTAR KARAKTER
        characterPanel = new JPanel();

        characterPanel.setLayout(
                new BoxLayout(characterPanel, BoxLayout.Y_AXIS)
        );

        characterPanel.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(characterPanel);

        scrollPane.setBorder(null);

        add(scrollPane, BorderLayout.CENTER);

        // RATA-RATA LEVEL
        averageLevelLabel = new JLabel(
                "",
                SwingConstants.CENTER
        );

        averageLevelLabel.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        averageLevelLabel.setBorder(
                BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );

        add(averageLevelLabel, BorderLayout.SOUTH);

        displayCharacters();

        setSize(700, 500);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // MENAMPILKAN DAFTAR KARAKTER
    private void displayCharacters() {

        characterPanel.removeAll();

        ArrayList<Character> characters =
                manager.getAllCharacters();

        for (Character character : characters) {

            JLabel characterLabel = new JLabel(
                    "• " + character.getName()
                    + " | Tipe: " + character.getType()
                    + " | Level: " + character.getLevel()
                    + " | HP: " + character.getHitPoints()
            );

            characterLabel.setFont(
                    new Font("Arial", Font.PLAIN, 16)
            );

            characterLabel.setBorder(
                    BorderFactory.createEmptyBorder(5, 15, 5, 10)
            );

            characterLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

            characterPanel.add(characterLabel);
        }

        // MENGHITUNG RATA-RATA LEVEL
        averageLevelLabel.setText(
                String.format(
                        "Rata-rata Level: %.2f",
                        manager.getAverageLevel()
                )
        );

        characterPanel.revalidate();
        characterPanel.repaint();
    }
}

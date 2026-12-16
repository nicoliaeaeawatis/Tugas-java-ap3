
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
        getContentPane().setBackground(AppTheme.BACKGROUND);

        // JUDUL
        JLabel titleLabel = new JLabel(
                "=== Daftar Karakter Game ===",
                SwingConstants.CENTER
        );

        titleLabel.setFont(AppTheme.TITLE_FONT);
        titleLabel.setForeground(AppTheme.PRIMARY);
        titleLabel.setOpaque(true);
        titleLabel.setBackground(AppTheme.BACKGROUND);
        titleLabel.setBorder(
                BorderFactory.createEmptyBorder(20, 10, 15, 10)
        );
        titleLabel.setToolTipText("Judul aplikasi Character Manager");

        add(titleLabel, BorderLayout.NORTH);

        // DAFTAR KARAKTER
        characterPanel = new JPanel();

        characterPanel.setLayout(
                new BoxLayout(characterPanel, BoxLayout.Y_AXIS)
        );

        characterPanel.setBackground(AppTheme.BACKGROUND);
        characterPanel.setOpaque(true);
        characterPanel.setBorder(AppTheme.CARD_BORDER);
        characterPanel.setToolTipText("Daftar seluruh karakter");

        JScrollPane scrollPane = new JScrollPane(characterPanel);
        scrollPane.setBorder(null);
        scrollPane.setEnabled(true);
        scrollPane.setToolTipText("Geser untuk melihat daftar karakter");

        add(scrollPane, BorderLayout.CENTER);

        // RATA-RATA LEVEL
        averageLevelLabel = new JLabel(
                "",
                SwingConstants.CENTER
        );

        averageLevelLabel.setFont(AppTheme.GOLD_FONT);
        averageLevelLabel.setForeground(AppTheme.GOLD);
        averageLevelLabel.setOpaque(true);
        averageLevelLabel.setBackground(AppTheme.BACKGROUND);
        averageLevelLabel.setBorder(
                BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );
        averageLevelLabel.setToolTipText(
                "Menampilkan rata-rata level karakter"
        );

        add(averageLevelLabel, BorderLayout.SOUTH);

        displayCharacters();

        pack();
        setMinimumSize(new Dimension(700, 500));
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

            characterLabel.setFont(AppTheme.NORMAL_FONT);
            characterLabel.setForeground(AppTheme.TEXT);
            characterLabel.setOpaque(true);
            characterLabel.setBackground(
                    AppTheme.colorFor(character.getType())
            );
            characterLabel.setBorder(AppTheme.CARD_BORDER);
            characterLabel.setToolTipText(
                    "Karakter: " + character.getName()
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

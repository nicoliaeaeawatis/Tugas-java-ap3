
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MainWindow extends JFrame {

    private static final int GOLD_LEVEL_LIMIT = 5;

    private final CharacterManager manager;

    private JPanel characterPanel;
    private JLabel totalLabel;
    private JLabel averageLabel;
    private JLabel statusLabel;

    public MainWindow(CharacterManager manager) {

        this.manager = manager;

        setTitle("Character Manager v0.5");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(12, 12));

        getContentPane().setBackground(AppTheme.BG_MAIN);

        createHeader();
        createCharacterArea();
        createAnalyticsArea();
        createStatusBar();

        refreshCharacters();

        setSize(1000, 650);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Bagian NORTH
    private void createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(AppTheme.BG_MAIN);
        header.setBorder(
                BorderFactory.createEmptyBorder(16, 16, 8, 16)
        );

        JLabel title = new JLabel("CHARACTER MANAGER");
        title.setFont(AppTheme.FONT_TITLE);
        title.setForeground(AppTheme.TEXT_MAIN);

        JLabel subtitle = new JLabel(
                "Manage your characters and view statistics"
        );
        subtitle.setFont(AppTheme.FONT_BODY);
        subtitle.setForeground(AppTheme.TEXT_MUTED);

        JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setBackground(AppTheme.BG_MAIN);
        textPanel.add(title);
        textPanel.add(subtitle);

        header.add(textPanel, BorderLayout.CENTER);

        add(header, BorderLayout.NORTH);
    }

    // Bagian CENTER
    private void createCharacterArea() {

        JPanel container = new JPanel(new BorderLayout(8, 8));
        container.setBackground(AppTheme.BG_MAIN);
        container.setBorder(
                BorderFactory.createEmptyBorder(8, 16, 8, 8)
        );

        JLabel sectionTitle = new JLabel("Daftar Karakter");
        sectionTitle.setFont(AppTheme.FONT_TITLE);
        sectionTitle.setForeground(AppTheme.TEXT_MAIN);

        characterPanel = new JPanel(
                new GridLayout(0, 1, 0, 8)
        );
        characterPanel.setBackground(AppTheme.BG_MAIN);

        JScrollPane scrollPane = new JScrollPane(characterPanel);

        scrollPane.setPreferredSize(new Dimension(650, 450));

        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(AppTheme.BG_MAIN);

        container.add(sectionTitle, BorderLayout.NORTH);
        container.add(scrollPane, BorderLayout.CENTER);

        add(container, BorderLayout.CENTER);
    }

    // Bagian EAST
    private void createAnalyticsArea() {

        JPanel analytics = new JPanel(
                new GridLayout(0, 1, 8, 12)
        );

        analytics.setPreferredSize(new Dimension(250, 200));
        analytics.setBackground(AppTheme.BG_STATUS);

        analytics.setBorder(
                BorderFactory.createCompoundBorder(
                        AppTheme.CARD_BORDER,
                        BorderFactory.createEmptyBorder(16, 16, 16, 16)
                )
        );

        JLabel heading = new JLabel("STATISTIK");
        heading.setFont(AppTheme.FONT_TITLE);
        heading.setForeground(AppTheme.TEXT_MAIN);

        totalLabel = new JLabel("Total Karakter: 0");
        totalLabel.setFont(AppTheme.FONT_BODY);
        totalLabel.setForeground(AppTheme.TEXT_MAIN);

        averageLabel = new JLabel("Rata-rata Level: 0");
        averageLabel.setFont(AppTheme.FONT_BODY);
        averageLabel.setForeground(AppTheme.TEXT_MAIN);

        analytics.add(heading);
        analytics.add(totalLabel);
        analytics.add(averageLabel);

        add(analytics, BorderLayout.EAST);
    }

    // Bagian SOUTH
    private void createStatusBar() {

        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBackground(AppTheme.BG_STATUS);

        statusPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 16, 10, 16)
        );

        statusLabel = new JLabel("Character Manager Ready");
        statusLabel.setFont(AppTheme.FONT_MONO);
        statusLabel.setForeground(AppTheme.TEXT_MUTED);

        statusPanel.add(statusLabel, BorderLayout.WEST);

        add(statusPanel, BorderLayout.SOUTH);
    }

    // Menampilkan karakter secara dinamis
    private void refreshCharacters() {

        characterPanel.removeAll();

        ArrayList<Character> characters =
                manager.getAllCharacters();

        for (Character character : characters) {

            characterPanel.add(createCharacterCard(character));
        }

        totalLabel.setText(
                "Total Karakter: " + manager.getTotalCharacters()
        );

        averageLabel.setText(
                String.format(
                        "Rata-rata Level: %.2f",
                        manager.getAverageLevel()
                )
        );

        statusLabel.setText(
                "Total data ditampilkan: " + characters.size()
        );

        characterPanel.revalidate();
        characterPanel.repaint();
    }

    // Membuat kartu karakter
    private JPanel createCharacterCard(Character character) {

        JPanel card = new JPanel(new BorderLayout(10, 5));

        card.setBackground(
                AppTheme.colorFor(character.getType())
        );

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        AppTheme.CARD_BORDER,
                        BorderFactory.createEmptyBorder(12, 14, 12, 14)
                )
        );

        JLabel nameLabel = new JLabel(character.getName());
        nameLabel.setFont(AppTheme.FONT_TITLE);
        nameLabel.setForeground(AppTheme.TEXT_LIGHT);

        JLabel typeLabel = new JLabel(
                AppTheme.describe(character.getType())
        );
        typeLabel.setFont(AppTheme.FONT_BODY);
        typeLabel.setForeground(AppTheme.TEXT_LIGHT);

        JLabel levelLabel = new JLabel(
                "Level " + character.getLevel()
        );
        levelLabel.setFont(AppTheme.FONT_BODY);

        if (character.getLevel() >= GOLD_LEVEL_LIMIT) {
            levelLabel.setForeground(AppTheme.TEXT_GOLD);
            levelLabel.setFont(AppTheme.FONT_TITLE);
        } else {
            levelLabel.setForeground(AppTheme.TEXT_LIGHT);
        }

        JLabel detailLabel = new JLabel(
                "HP: " + character.getHitPoints()
                + " | Attack: " + character.getAttack()
                + " | Mana: " + character.getMana()
        );

        detailLabel.setFont(AppTheme.FONT_BODY);
        detailLabel.setForeground(AppTheme.TEXT_LIGHT);

        JPanel leftPanel = new JPanel(new GridLayout(2, 1));
        leftPanel.setOpaque(false);
        leftPanel.add(nameLabel);
        leftPanel.add(typeLabel);

        JPanel rightPanel = new JPanel(new GridLayout(2, 1));
        rightPanel.setOpaque(false);
        rightPanel.add(levelLabel);
        rightPanel.add(detailLabel);

        card.add(leftPanel, BorderLayout.WEST);
        card.add(rightPanel, BorderLayout.CENTER);

        card.setToolTipText(
                "Karakter: " + character.getName()
        );

        card.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        return card;
    }
}

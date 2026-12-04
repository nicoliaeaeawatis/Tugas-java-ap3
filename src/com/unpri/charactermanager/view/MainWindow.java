
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MainWindow extends JFrame {

    private CharacterManager manager;

    private JPanel characterListPanel;

    private JLabel totalLabel;
    private JLabel averageLabel;

    public MainWindow(CharacterManager manager) {

        this.manager = manager;

        setTitle("Character Manager v0.6");
        setSize(750, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        getContentPane().setBackground(AppTheme.BG_MAIN);

        createTopPanel();
        createCharacterList();
        createFooter();

        refreshList();
    }

    private void createTopPanel() {

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.setBackground(AppTheme.BG_HEADER);

        JLabel title = new JLabel(
                "=== CHARACTER MANAGER ===",
                SwingConstants.CENTER
        );

        title.setFont(AppTheme.TITLE_FONT);
        title.setForeground(AppTheme.PRIMARY);

        title.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 10, 5, 10
                )
        );

        CharacterFormPanel form = new CharacterFormPanel(
                manager,
                this::refreshList
        );

        topPanel.add(title, BorderLayout.NORTH);
        topPanel.add(form, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);
    }

    private void createCharacterList() {

        characterListPanel = new JPanel();

        characterListPanel.setLayout(
                new BoxLayout(
                        characterListPanel,
                        BoxLayout.Y_AXIS
                )
        );

        characterListPanel.setBackground(AppTheme.BG_MAIN);

        JScrollPane scrollPane = new JScrollPane(
                characterListPanel
        );

        scrollPane.setBorder(
                BorderFactory.createEmptyBorder(
                        5, 15, 5, 15
                )
        );

        add(scrollPane, BorderLayout.CENTER);
    }

    private void createFooter() {

        JPanel footer = new JPanel(
                new FlowLayout(
                        FlowLayout.CENTER, 30, 12
                )
        );

        footer.setBackground(AppTheme.BG_FOOTER);

        totalLabel = new JLabel("Total Karakter: 0");

        averageLabel = new JLabel(
                "Rata-rata Level: 0"
        );

        footer.add(totalLabel);
        footer.add(averageLabel);

        add(footer, BorderLayout.SOUTH);
    }

    public void refreshList() {

        characterListPanel.removeAll();

        ArrayList<Character> characters =
                manager.getAllCharacters();

        for (Character character : characters) {

            JPanel card = createCharacterCard(character);

            card.setAlignmentX(Component.LEFT_ALIGNMENT);

            characterListPanel.add(card);

            characterListPanel.add(
                    Box.createVerticalStrut(10)
            );
        }

        totalLabel.setText(
                "Total Karakter: "
                + manager.getTotalCharacters()
        );

        averageLabel.setText(
                String.format(
                        "Rata-rata Level: %.2f",
                        manager.getAverageLevel()
                )
        );

        characterListPanel.revalidate();
        characterListPanel.repaint();
    }

    private JPanel createCharacterCard(Character character) {

        JPanel card = new JPanel();

        card.setLayout(
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS
                )
        );

        card.setBackground(AppTheme.BG_HEADER);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(210, 220, 235)
                        ),
                        BorderFactory.createEmptyBorder(
                                15, 20, 15, 20
                        )
                )
        );

        card.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 130)
        );

        JLabel nameLabel = new JLabel(
                character.getName()
                + " - "
                + character.getType()
        );

        nameLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        17
                )
        );

        JLabel levelLabel = new JLabel(
                "Level: " + character.getLevel()
        );

        JLabel hpLabel = new JLabel(
                "HP: " + character.getHitPoints()
                + " | ATK: " + character.getAttack()
        );

        card.add(nameLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(levelLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(hpLabel);

        return card;
    }
}

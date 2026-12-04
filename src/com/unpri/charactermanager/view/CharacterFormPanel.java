package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.text.ParseException;

public class CharacterFormPanel extends JPanel {

    private JTextField nameField;

    private JComboBox<CharacterType> roleComboBox;

    private JSpinner levelSpinner;

    private JLabel messageLabel;

    private JButton addButton;

    private CharacterManager manager;

    private Runnable onCharacterAdded;

    private Border originalNameBorder;
    private Border originalLevelBorder;

    public CharacterFormPanel(
            CharacterManager manager,
            Runnable onCharacterAdded) {

        this.manager = manager;
        this.onCharacterAdded = onCharacterAdded;

        setLayout(new GridBagLayout());
        setBackground(AppTheme.BG_HEADER);

        setBorder(BorderFactory.createEmptyBorder(
                15, 20, 15, 20
        ));

        initializeComponents();
        buildForm();
    }

    private void initializeComponents() {

        nameField = new JTextField(20);

        roleComboBox = new JComboBox<>(
                CharacterType.values()
        );

        levelSpinner = new JSpinner(
                new SpinnerNumberModel(1, 1, 99, 1)
        );

        messageLabel = new JLabel(" ");

        addButton = new JButton("Tambah Karakter");

        originalNameBorder = nameField.getBorder();
        originalLevelBorder = levelSpinner.getBorder();

        messageLabel.setForeground(AppTheme.ERROR);

        addButton.setBackground(AppTheme.PRIMARY);
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);

        addButton.addActionListener(e -> addCharacter());

        nameField.addActionListener(e -> addCharacter());

        nameField.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                nameField.setBorder(originalNameBorder);
            }
        });

        levelSpinner.addChangeListener(e -> {
            levelSpinner.setBorder(originalLevelBorder);
        });
    }

    private void buildForm() {

        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Nama Karakter"), gbc);

        gbc.gridx = 1;
        add(nameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Role"), gbc);

        gbc.gridx = 1;
        add(roleComboBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("Level"), gbc);

        gbc.gridx = 1;
        add(levelSpinner, gbc);

        gbc.gridx = 1;
        gbc.gridy = 3;
        add(addButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;

        add(messageLabel, gbc);
    }

    private String validateName(String name) {

        // 1. Kelengkapan
        if (name == null || name.isEmpty()) {
            return "Nama karakter wajib diisi.";
        }

        // 2. Panjang
        if (name.length() > 20) {
            return "Nama maksimal 20 karakter.";
        }

        // 3. Format
        if (!name.matches("[A-Za-z0-9 ]+")) {
            return "Nama hanya boleh berisi huruf, angka, dan spasi.";
        }

        // 4. Keunikan
        if (manager.isNameTaken(name)) {
            return "Nama karakter sudah digunakan.";
        }

        return null;
    }

    private void addCharacter() {

        clearErrors();

        String name = nameField.getText().trim();

        // Validasi nama
        String error = validateName(name);

        if (error != null) {
            showError(error, nameField);
            return;
        }

        // Aturan tambahan View:
        // Tidak boleh ada dua spasi berurutan
        if (name.contains("  ")) {
            showError(
                    "Nama tidak boleh memiliki dua spasi berurutan.",
                    nameField
            );
            return;
        }

        int level;

        // Membaca nilai spinner setelah commitEdit()
        try {
            levelSpinner.commitEdit();

            level = ((Number) levelSpinner.getValue()).intValue();

        } catch (ParseException ex) {

            showError(
                    "Level harus berupa angka antara 1 sampai 99.",
                    levelSpinner
            );

            return;
        }

        CharacterType selectedType =
                (CharacterType) roleComboBox.getSelectedItem();

        try {

            Character character = new Character(
                    name,
                    selectedType,
                    level,
                    100,
                    10
            );

            manager.addCharacter(character);

            messageLabel.setForeground(AppTheme.SUCCESS);
            messageLabel.setText(
                    "Karakter berhasil ditambahkan!"
            );

            nameField.setText("");
            levelSpinner.setValue(1);

            nameField.requestFocusInWindow();

            if (onCharacterAdded != null) {
                onCharacterAdded.run();
            }

        } catch (IllegalArgumentException ex) {

            // Pesan berasal langsung dari Model
            showError(ex.getMessage(), nameField);
        }
    }

    private void showError(String message, JComponent component) {

        messageLabel.setForeground(AppTheme.ERROR);
        messageLabel.setText(message);

        component.setBorder(
                BorderFactory.createLineBorder(
                        AppTheme.ERROR, 2
                )
        );

        component.requestFocusInWindow();
    }

    private void clearErrors() {

        messageLabel.setText(" ");

        nameField.setBorder(originalNameBorder);

        levelSpinner.setBorder(originalLevelBorder);
    }
}

package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.service.CharacterManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class MainWindow extends JFrame {

    private static final int HIGH_LEVEL_THRESHOLD = 5;

    private final CharacterManager characterManager;
    private final JPanel characterListPanel;
    private final JLabel statusLabel;

    public MainWindow() {
        this(new CharacterManager());
    }

    public MainWindow(CharacterManager characterManager) {
        this.characterManager = characterManager;

        setTitle("Character Manager - Sprint #4 (TP10)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(AppTheme.BACKGROUND_COLOR);

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(AppTheme.PRIMARY_COLOR);
        headerPanel.setBorder(AppTheme.headerBorder());

        JLabel titleLabel = new JLabel("CHARACTER MANAGER");
        titleLabel.setFont(AppTheme.TITLE_FONT);
        titleLabel.setForeground(AppTheme.HEADER_TEXT_COLOR);

        headerPanel.add(titleLabel, BorderLayout.WEST);
        add(headerPanel, BorderLayout.NORTH);

        // Daftar karakter
        characterListPanel = new JPanel();
        characterListPanel.setLayout(
                new BoxLayout(characterListPanel, BoxLayout.Y_AXIS)
        );
        characterListPanel.setBackground(AppTheme.BACKGROUND_COLOR);
        characterListPanel.setBorder(AppTheme.listBorder());

        JScrollPane scrollPane = new JScrollPane(characterListPanel);
        scrollPane.setPreferredSize(new Dimension(450, 350));
        scrollPane.setBorder(AppTheme.DEFAULT_BORDER);

        // Legenda role
        JPanel legendPanel = createLegendPanel();

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(AppTheme.BACKGROUND_COLOR);
        centerPanel.setBorder(AppTheme.CENTER_PANEL_BORDER);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        centerPanel.add(legendPanel, BorderLayout.EAST);

        add(centerPanel, BorderLayout.CENTER);

        // Bagian bawah
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(AppTheme.BACKGROUND_COLOR);
        bottomPanel.setBorder(AppTheme.statusBorder());

        statusLabel = new JLabel("Total karakter: 0");
        statusLabel.setFont(AppTheme.REGULAR_FONT);
        statusLabel.setForeground(AppTheme.TEXT_COLOR);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> loadCharacters());

        JButton exitButton = new JButton("Keluar");
        exitButton.addActionListener(e -> dispose());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(AppTheme.BACKGROUND_COLOR);
        buttonPanel.add(refreshButton);
        buttonPanel.add(exitButton);

        bottomPanel.add(statusLabel, BorderLayout.WEST);
        bottomPanel.add(buttonPanel, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);

        loadCharacters();

        pack();
        setLocationRelativeTo(null);
    }

    private JPanel createLegendPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(AppTheme.BACKGROUND_COLOR);
        panel.setBorder(AppTheme.legendBorder());

        JLabel title = new JLabel("ROLE");
        title.setFont(AppTheme.REGULAR_FONT);
        panel.add(title);
        panel.add(Box.createVerticalStrut(10));

        addLegendItem(panel, "WARRIOR", CharacterType.WARRIOR);
        addLegendItem(panel, "MAGE", CharacterType.MAGE);
        addLegendItem(panel, "ARCHER", CharacterType.ARCHER);
        addLegendItem(panel, "ROGUE", CharacterType.ROGUE);

        return panel;
    }

    private void addLegendItem(
            JPanel panel,
            String name,
            CharacterType type
    ) {
        JLabel label = new JLabel(name);
        label.setFont(AppTheme.REGULAR_FONT);
        label.setForeground(AppTheme.TEXT_COLOR);
        label.setOpaque(true);
        label.setBackground(AppTheme.colorFor(type));
        label.setBorder(AppTheme.cardBorder(type));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(label);
        panel.add(Box.createVerticalStrut(5));
    }

    private void loadCharacters() {
        characterListPanel.removeAll();

        // Tambahkan data contoh hanya jika daftar masih kosong.
        if (characterManager.getTotalCharacters() == 0) {
            characterManager.addCharacter(
                    new Character("Arjuna", CharacterType.WARRIOR, 5)
            );
            characterManager.addCharacter(
                    new Character("Merlin", CharacterType.MAGE, 3)
            );
            characterManager.addCharacter(
                    new Character("Robin", CharacterType.ARCHER, 4)
            );
            characterManager.addCharacter(
                    new Character("Gatotkaca", CharacterType.WARRIOR, 7)
            );
            characterManager.addCharacter(
                    new Character("Shadow", CharacterType.ROGUE, 6)
            );
            characterManager.addCharacter(
                    new Character("Zilong", CharacterType.WARRIOR, 10)
            );
            characterManager.addCharacter(
                    new Character("Eudora", CharacterType.MAGE, 8)
            );
            characterManager.addCharacter(
                    new Character("Layla", CharacterType.ARCHER, 2)
            );
        }

        List<Character> characters =
                characterManager.getAllCharacters();

        for (Character character : characters) {
            JPanel card = new JPanel(new BorderLayout());

            card.setMaximumSize(
                    new Dimension(Integer.MAX_VALUE, 45)
            );
            card.setOpaque(true);
            card.setBackground(
                    AppTheme.colorFor(character.getType())
            );
            card.setBorder(
                    AppTheme.cardBorder(character.getType())
            );

            card.setToolTipText(
                    "Nama: " + character.getName()
                    + " | Role: " + character.getType()
                    + " | Level: " + character.getLevel()
            );

            JLabel leftLabel = new JLabel(
                    character.getName()
                    + " [" + character.getType() + "]"
            );

            JLabel rightLabel = new JLabel(
                    "Level " + character.getLevel()
            );

            if (character.getLevel() >= HIGH_LEVEL_THRESHOLD) {
                leftLabel.setFont(AppTheme.HIGH_LEVEL_FONT);
                leftLabel.setForeground(AppTheme.HIGH_LEVEL_COLOR);

                rightLabel.setFont(AppTheme.HIGH_LEVEL_FONT);
                rightLabel.setForeground(AppTheme.HIGH_LEVEL_COLOR);
            } else {
                leftLabel.setFont(AppTheme.CARD_FONT);
                leftLabel.setForeground(AppTheme.TEXT_COLOR);

                rightLabel.setFont(AppTheme.CARD_FONT);
                rightLabel.setForeground(AppTheme.MUTED_TEXT_COLOR);
            }

            rightLabel.setHorizontalAlignment(SwingConstants.RIGHT);

            card.add(leftLabel, BorderLayout.WEST);
            card.add(rightLabel, BorderLayout.EAST);

            characterListPanel.add(card);
            characterListPanel.add(
                    Box.createRigidArea(new Dimension(0, 5))
            );
        }

        statusLabel.setText(
                "Total karakter: " + characters.size()
        );

        characterListPanel.revalidate();
        characterListPanel.repaint();
    }
}


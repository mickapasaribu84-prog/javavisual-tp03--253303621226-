
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterType;

import javax.swing.BorderFactory;
import javax.swing.border.Border;
import java.awt.Color;
import java.awt.Font;

public class AppTheme {

    // ===== WARNA UTAMA APLIKASI =====
    public static final Color PRIMARY_COLOR = new Color(41, 128, 185);
    public static final Color BACKGROUND_COLOR = new Color(245, 247, 250);
    public static final Color TEXT_COLOR = new Color(50, 50, 50);
    public static final Color MUTED_TEXT_COLOR = new Color(100, 100, 100);
    public static final Color ERROR = new Color(192, 57, 43);
    public static final Color SUCCESS = new Color(39, 174, 96);
    public static final Color HIGH_LEVEL_COLOR = new Color(160, 100, 0);
    public static final Color BORDER_COLOR = new Color(210, 215, 220);
    public static final Color DEFAULT_CARD_COLOR = Color.WHITE;
    public static final Color HEADER_TEXT_COLOR = Color.WHITE;

    // Warna kartu berdasarkan role
    public static final Color WARRIOR_COLOR = new Color(230, 255, 230);
    public static final Color MAGE_COLOR = new Color(230, 242, 255);
    public static final Color ARCHER_COLOR = new Color(255, 250, 230);
    public static final Color ROGUE_COLOR = new Color(255, 230, 230);

    // Warna border berdasarkan role
    public static final Color WARRIOR_BORDER = new Color(46, 139, 87);
    public static final Color MAGE_BORDER = new Color(65, 105, 225);
    public static final Color ARCHER_BORDER = new Color(218, 165, 32);
    public static final Color ROGUE_BORDER = new Color(178, 34, 34);

    // ===== FONT APLIKASI =====
    public static final Font TITLE_FONT =
            new Font(Font.SANS_SERIF, Font.BOLD, 16);

    public static final Font REGULAR_FONT =
            new Font(Font.SANS_SERIF, Font.PLAIN, 12);

    public static final Font CARD_FONT =
            new Font(Font.SANS_SERIF, Font.BOLD, 12);

    public static final Font HIGH_LEVEL_FONT =
            CARD_FONT.deriveFont(Font.BOLD, 13f);

    // ===== BORDER APLIKASI =====
    public static final Border DEFAULT_BORDER =
            BorderFactory.createLineBorder(BORDER_COLOR);
    public static final Border CENTER_PANEL_BORDER =
        BorderFactory.createEmptyBorder(10, 10, 10, 10);

    public static Border headerBorder() {
        return BorderFactory.createEmptyBorder(10, 10, 10, 10);
    }

    public static Border listBorder() {
        return BorderFactory.createEmptyBorder(10, 10, 10, 10);
    }

    public static Border legendBorder() {
        return BorderFactory.createTitledBorder(
                DEFAULT_BORDER, "Legenda Role"
        );
    }

    public static Border statusBorder() {
        return BorderFactory.createEmptyBorder(5, 10, 5, 10);
    }

    // ===== WARNA BERDASARKAN ROLE =====
    public static Color colorFor(CharacterType type) {
        if (type == null) {
            return DEFAULT_CARD_COLOR;
        }

        switch (type) {
            case WARRIOR:
                return WARRIOR_COLOR;
            case MAGE:
                return MAGE_COLOR;
            case ARCHER:
                return ARCHER_COLOR;
            case ROGUE:
                return ROGUE_COLOR;
            default:
                return DEFAULT_CARD_COLOR;
        }
    }

    // ===== BORDER BERDASARKAN ROLE =====
    public static Border cardBorder(CharacterType type) {
        Color roleColor;

        if (type == null) {
            roleColor = BORDER_COLOR;
        } else {
            switch (type) {
                case WARRIOR:
                    roleColor = WARRIOR_BORDER;
                    break;
                case MAGE:
                    roleColor = MAGE_BORDER;
                    break;
                case ARCHER:
                    roleColor = ARCHER_BORDER;
                    break;
                case ROGUE:
                    roleColor = ROGUE_BORDER;
                    break;
                default:
                    roleColor = BORDER_COLOR;
            }
        }

        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(roleColor, 2),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        );
    }
}

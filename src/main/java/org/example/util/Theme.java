package org.example.util;

public class Theme {

    // Utility class නිසා private constructor
    private Theme() {
        throw new IllegalStateException("Utility class");
    }

    // Colors
    public static final String NAVY = "#0A2A5C";
    public static final String PRIMARY_BLUE = "#1E88E5";
    public static final String LIGHT_BG = "#F2F4F7";
    public static final String WHITE = "#FFFFFF";
    public static final String TEXT_GREY = "#555555";
    public static final String TEXT_LIGHT = "#888888";
    public static final String GREEN = "#2E9E5B";
    public static final String GOLD = "#E6A200";

    // Fonts
    public static final String FONT_FAMILY = "'Segoe UI'";

    // Sizes
    public static final int WINDOW_WIDTH = 1280;
    public static final int WINDOW_HEIGHT = 720;
    public static final int SIDEBAR_WIDTH = 240;

    // Common style prefix (SonarQube issue fix)
    private static final String BG_COLOR_PREFIX = "-fx-background-color: ";

    // Style strings
    public static final String SIDEBAR_STYLE =
            BG_COLOR_PREFIX + NAVY + "; -fx-padding: 20 0 15 0;";

    public static final String PAGE_BG =
            BG_COLOR_PREFIX + LIGHT_BG + "; -fx-font-family: " + FONT_FAMILY + ";";

    public static final String PAGE_TITLE =
            "-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: " + NAVY + ";";

    public static final String SECTION_TITLE =
            "-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: " + NAVY + ";";

    public static final String CARD_STYLE =
            BG_COLOR_PREFIX + WHITE + "; -fx-background-radius: 12; " +
                    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 10, 0, 0, 2); -fx-padding: 14;";

    public static final String BUTTON_PRIMARY =
            BG_COLOR_PREFIX + PRIMARY_BLUE + "; -fx-text-fill: white; " +
                    "-fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 20; -fx-cursor: hand;";

    public static final String BUTTON_SECONDARY =
            BG_COLOR_PREFIX + "white; -fx-text-fill: " + PRIMARY_BLUE + "; " +
                    "-fx-border-color: " + PRIMARY_BLUE + "; -fx-border-radius: 8; " +
                    "-fx-background-radius: 8; -fx-padding: 8 20; -fx-cursor: hand;";

    public static final String INPUT_STYLE =
            "-fx-background-radius: 8; -fx-border-color: #D0D0D0; -fx-border-radius: 8;";

    public static final String TABLE_STYLE =
            BG_COLOR_PREFIX + "white; -fx-border-color: #E0E0E0; -fx-border-radius: 6;";

    public static final String MENU_ACTIVE =
            BG_COLOR_PREFIX + PRIMARY_BLUE + "; -fx-text-fill: white; " +
                    "-fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 10 12;";

    public static final String MENU_INACTIVE =
            BG_COLOR_PREFIX + "transparent; -fx-text-fill: white; " +
                    "-fx-font-size: 14px; -fx-padding: 10 12; -fx-cursor: hand;";
}
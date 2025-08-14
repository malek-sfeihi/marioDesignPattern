package org.tekup.mario.utils;

/**
 * Énumération des couleurs disponibles pour Mario
 */
public enum Color {
    RED("Rouge"),
    BLUE("Bleu"),
    GREEN("Vert"),
    YELLOW("Jaune"),
    WHITE("Blanc"),
    ORANGE("Orange"),
    PURPLE("Violet");
    
    private final String name;
    
    Color(String name) {
        this.name = name;
    }
    
    public String getName() { return name; }
}

package org.tekup.mario.core;

/**
 * Énumération des différents types de power-ups
 */
public enum PowerUp {
    SUPER_MUSHROOM("Super Champignon", "Transforme en Super Mario"),
    FIRE_FLOWER("Fleur de Feu", "Permet de lancer des boules de feu"),
    ICE_FLOWER("Fleur de Glace", "Permet de lancer des boules de glace"),
    STAR("Étoile", "Rend invincible temporairement"),
    SPEED_BOOST("Boost de Vitesse", "Augmente la vitesse temporairement"),
    SHIELD("Bouclier", "Protection supplémentaire"),
    FLYING_FEATHER("Plume Volante", "Permet de voler"),
    DOUBLE_JUMP("Saut Double", "Permet un saut supplémentaire");
    
    private final String name;
    private final String description;
    
    PowerUp(String name, String description) {
        this.name = name;
        this.description = description;
    }
    
    public String getName() { return name; }
    public String getDescription() { return description; }
}

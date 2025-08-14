package org.tekup.mario.enemies;

import org.tekup.mario.utils.Position;

/**
 * Boss final - Bowser
 */
public class Bowser extends Enemy {
    private boolean isEnraged = false;
    private int maxHealth;
    
    public Bowser(Position position) {
        super("Bowser", 10, 4, position);
        this.maxHealth = health;
    }
    
    @Override
    public void attack() {
        if (isAlive) {
            if (isEnraged) {
                System.out.println("🔥 " + name + " lance une BOULE DE FEU GÉANTE ! (Dégâts: " + (attackPower + 2) + ")");
            } else {
                System.out.println("👑 " + name + " charge avec sa carapace ! (Dégâts: " + attackPower + ")");
            }
        }
    }
    
    @Override
    public void takeDamage(int damage) {
        if (isAlive) {
            health -= damage;
            System.out.println("👑 " + name + " subit " + damage + " dégâts ! PV: " + health + "/" + maxHealth);
            
            // Devient enragé quand il a moins de 50% de PV
            if (health <= maxHealth / 2 && !isEnraged) {
                isEnraged = true;
                attackPower += 2;
                System.out.println("🔥 " + name + " devient ENRAGÉ ! Attaque augmentée !");
            }
            
            if (health <= 0) {
                die();
            }
        }
    }
    
    public void fireBreath() {
        if (isAlive) {
            System.out.println("🔥 " + name + " crache du feu dans toute la zone !");
        }
    }
    
    public boolean isEnraged() { return isEnraged; }
}

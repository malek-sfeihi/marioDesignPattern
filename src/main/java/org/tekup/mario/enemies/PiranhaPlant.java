package org.tekup.mario.enemies;

import org.tekup.mario.utils.Position;

/**
 * Ennemi Piranha Plant - Attaque à distance
 */
public class PiranhaPlant extends Enemy {
    private boolean isHidden = false;
    
    public PiranhaPlant(Position position) {
        super("Piranha Plant", 2, 3, position);
    }
    
    @Override
    public void attack() {
        if (isAlive && !isHidden) {
            System.out.println("🌱 " + name + " crache des graines empoisonnées ! (Dégâts: " + attackPower + ")");
        }
    }
    
    @Override
    public void takeDamage(int damage) {
        if (isAlive && !isHidden) {
            health -= damage;
            System.out.println("🌱 " + name + " subit " + damage + " dégâts !");
            
            // Se cache temporairement après avoir pris des dégâts
            if (health > 0) {
                hide();
            } else {
                die();
            }
        } else if (isHidden) {
            System.out.println("🌱 " + name + " est caché ! Attaque ratée !");
        }
    }
    
    public void hide() {
        isHidden = true;
        System.out.println("🌱 " + name + " se cache dans son tuyau !");
        // Simule le fait qu'il ressort après un moment
        new java.util.Timer().schedule(new java.util.TimerTask() {
            @Override
            public void run() {
                emerge();
            }
        }, 2000); // 2 secondes
    }
    
    public void emerge() {
        if (isAlive) {
            isHidden = false;
            System.out.println("🌱 " + name + " ressort de son tuyau !");
        }
    }
    
    public boolean isHidden() { return isHidden; }
}

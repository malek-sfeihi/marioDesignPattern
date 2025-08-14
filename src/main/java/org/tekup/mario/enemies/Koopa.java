package org.tekup.mario.enemies;


import org.tekup.mario.utils.Position;

/**
 * Ennemi Koopa - plus résistant que Goomba
 */
public class Koopa extends Enemy {
    
    public Koopa(Position position) {
        super("Koopa", 2, 2, position);
    }
    
    @Override
    public void attack() {
        if (isAlive) {
            System.out.println(name + " lance sa carapace !");
        }
    }
    
    @Override
    public void takeDamage(int damage) {
        if (isAlive) {
            health -= damage;
            System.out.println(name + " subit " + damage + " dégâts !");
            if (health <= 0) {
                die();
            }
        }
    }
}

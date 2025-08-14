package org.tekup.mario.enemies;


import org.tekup.mario.utils.Position;

/**
 * Ennemi Goomba - ennemi de base
 */
public class Goomba extends Enemy {
    
    public Goomba(Position position) {
        super("Goomba", 1, 1, position);
    }
    
    @Override
    public void attack() {
        if (isAlive) {
            System.out.println(name + " charge vers Mario !");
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

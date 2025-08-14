package org.tekup.mario.enemies;


import org.tekup.mario.utils.Position;

/**
 * Ennemi Lakitu - Vole et lance des Spinies
 */
public class Lakitu extends Enemy {
    private int spiniesCount = 3;
    
    public Lakitu(Position position) {
        super("Lakitu", 3, 2, position);
    }
    
    @Override
    public void attack() {
        if (isAlive && spiniesCount > 0) {
            spiniesCount--;
            System.out.println("☁️ " + name + " lance un Spiny ! (Dégâts: " + attackPower + ")");
            System.out.println("   Spinies restants: " + spiniesCount);
        } else if (spiniesCount <= 0) {
            System.out.println("☁️ " + name + " n'a plus de Spinies ! Il fuit !");
        }
    }
    
    @Override
    public void takeDamage(int damage) {
        if (isAlive) {
            health -= damage;
            System.out.println("☁️ " + name + " subit " + damage + " dégâts ! PV: " + health);
            if (health <= 0) {
                die();
            }
        }
    }
    
    public void fly(int dx, int dy) {
        if (isAlive) {
            position.move(dx, dy);
            System.out.println("☁️ " + name + " vole vers " + position);
        }
    }
    
    public int getSpiniesCount() { return spiniesCount; }
}

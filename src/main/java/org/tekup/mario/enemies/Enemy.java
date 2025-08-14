package org.tekup.mario.enemies;


import org.tekup.mario.utils.Position;

/**
 * Classe de base pour les ennemis
 */
public abstract class Enemy {
    protected String name;
    protected int health;
    protected int attackPower;
    protected Position position;
    protected boolean isAlive;
    
    public Enemy(String name, int health, int attackPower, Position position) {
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
        this.position = position;
        this.isAlive = true;
    }
    
    public abstract void attack();
    public abstract void takeDamage(int damage);
    
    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getAttackPower() { return attackPower; }
    public Position getPosition() { return position; }
    public boolean isAlive() { return isAlive; }
    
    protected void die() {
        this.isAlive = false;
        System.out.println(name + " a été vaincu !");
    }
}

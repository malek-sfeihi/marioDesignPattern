package org.tekup.mario.core;


import org.tekup.mario.states.MarioState;
import org.tekup.mario.states.SmallMario;
import org.tekup.mario.utils.Color;
import org.tekup.mario.utils.Position;

/**
 * Classe principale Mario - Component dans le pattern Decorator
 * Context dans le pattern State
 */
public class Mario {
    private MarioState currentState;
    private Position position;
    private int health;
    private int score;
    private double speed;
    private double jumpHeight;
    private int attackPower;
    private Color color;
    private int energy;
    private boolean isInvincible;
    
    public Mario() {
        this.currentState = new SmallMario(this);
        this.position = new Position(0, 0);
        this.health = 1;
        this.score = 0;
        this.speed = 1.0;
        this.jumpHeight = 1.0;
        this.attackPower = 1;
        this.color = Color.RED;
        this.energy = 100;
        this.isInvincible = false;
    }
    
    // Méthodes déléguées au State
    public void move(int dx, int dy) {
        currentState.move(dx, dy);
    }
    
    public void jump() {
        currentState.jump();
    }
    
    public void attack() {
        currentState.attack();
    }
    
    public void takeDamage(int damage) {
        if (!isInvincible) {
            currentState.takeDamage(damage);
        }
    }
    
    public void collectPowerUp(PowerUp powerUp) {
        currentState.collectPowerUp(powerUp);
    }
    
    // Méthodes de base pour le Decorator
    public void run(int distance) {
        position.move((int)(distance * speed), 0);
        System.out.println("Mario court sur " + (int)(distance * speed) + " pixels");
    }
    
    public void basicJump() {
        System.out.println("Mario saute à une hauteur de " + (jumpHeight * 10) + " unités");
    }
    
    // Getters et Setters
    public MarioState getCurrentState() { return currentState; }
    public void setState(MarioState state) { this.currentState = state; }
    
    public Position getPosition() { return position; }
    public void setPosition(Position position) { this.position = position; }
    
    public int getHealth() { return health; }
    public void setHealth(int health) { this.health = Math.max(0, health); }
    
    public int getScore() { return score; }
    public void addScore(int points) { this.score += points; }
    
    public double getSpeed() { return speed; }
    public void setSpeed(double speed) { this.speed = speed; }
    
    public double getJumpHeight() { return jumpHeight; }
    public void setJumpHeight(double jumpHeight) { this.jumpHeight = jumpHeight; }
    
    public int getAttackPower() { return attackPower; }
    public void setAttackPower(int attackPower) { this.attackPower = attackPower; }
    
    public Color getColor() { return color; }
    public void setColor(Color color) { this.color = color; }
    
    public int getEnergy() { return energy; }
    public void setEnergy(int energy) { this.energy = Math.max(0, Math.min(100, energy)); }
    
    public boolean isInvincible() { return isInvincible; }
    public void setInvincible(boolean invincible) { this.isInvincible = invincible; }
    
    public String getStatus() {
        return String.format("État: %s | PV: %d | Score: %d | Vitesse: %.1f | Énergie: %d",
                currentState.getClass().getSimpleName(), health, score, speed, energy);
    }
}

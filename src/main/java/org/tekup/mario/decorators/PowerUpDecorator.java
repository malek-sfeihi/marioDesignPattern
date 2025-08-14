package org.tekup.mario.decorators;


import org.tekup.mario.core.Mario;
import org.tekup.mario.core.PowerUp;
import org.tekup.mario.states.MarioState;
import org.tekup.mario.utils.Color;
import org.tekup.mario.utils.Position;

/**
 * Décorateur abstrait pour les power-ups - Pattern Decorator
 * Permet de combiner plusieurs améliorations sur Mario
 */
public abstract class PowerUpDecorator extends Mario {
    protected Mario decoratedMario;
    protected String powerUpName;
    protected boolean isTemporary;
    protected long duration; // en millisecondes
    protected long startTime;
    
    public PowerUpDecorator(Mario mario, String powerUpName, boolean isTemporary, long duration) {
        this.decoratedMario = mario;
        this.powerUpName = powerUpName;
        this.isTemporary = isTemporary;
        this.duration = duration;
        this.startTime = System.currentTimeMillis();
    }
    
    // Délégation des méthodes de base
    @Override
    public void move(int dx, int dy) {
        if (isActive()) {
            decoratedMario.move(dx, dy);
        }
    }
    
    @Override
    public void jump() {
        if (isActive()) {
            decoratedMario.jump();
        }
    }
    
    @Override
    public void attack() {
        if (isActive()) {
            decoratedMario.attack();
        }
    }
    
    @Override
    public void takeDamage(int damage) {
        if (isActive()) {
            decoratedMario.takeDamage(damage);
        }
    }
    
    @Override
    public void collectPowerUp(PowerUp powerUp) {
        if (isActive()) {
            decoratedMario.collectPowerUp(powerUp);
        }
    }
    
    // Méthodes déléguées pour les propriétés
    @Override
    public MarioState getCurrentState() { return decoratedMario.getCurrentState(); }
    @Override
    public void setState(MarioState state) { decoratedMario.setState(state); }
    
    @Override
    public Position getPosition() { return decoratedMario.getPosition(); }
    @Override
    public void setPosition(Position position) { decoratedMario.setPosition(position); }
    
    @Override
    public int getHealth() { return decoratedMario.getHealth(); }
    @Override
    public void setHealth(int health) { decoratedMario.setHealth(health); }
    
    @Override
    public int getScore() { return decoratedMario.getScore(); }
    @Override
    public void addScore(int points) { decoratedMario.addScore(points); }
    
    @Override
    public double getSpeed() { return decoratedMario.getSpeed(); }
    @Override
    public void setSpeed(double speed) { decoratedMario.setSpeed(speed); }
    
    @Override
    public double getJumpHeight() { return decoratedMario.getJumpHeight(); }
    @Override
    public void setJumpHeight(double jumpHeight) { decoratedMario.setJumpHeight(jumpHeight); }
    
    @Override
    public int getAttackPower() { return decoratedMario.getAttackPower(); }
    @Override
    public void setAttackPower(int attackPower) { decoratedMario.setAttackPower(attackPower); }
    
    @Override
    public Color getColor() { return decoratedMario.getColor(); }
    @Override
    public void setColor(Color color) { decoratedMario.setColor(color); }
    
    @Override
    public int getEnergy() { return decoratedMario.getEnergy(); }
    @Override
    public void setEnergy(int energy) { decoratedMario.setEnergy(energy); }
    
    @Override
    public boolean isInvincible() { return decoratedMario.isInvincible(); }
    @Override
    public void setInvincible(boolean invincible) { decoratedMario.setInvincible(invincible); }
    
    // Méthodes spécifiques au décorateur
    public boolean isActive() {
        if (!isTemporary) return true;
        return (System.currentTimeMillis() - startTime) < duration;
    }
    
    public long getRemainingTime() {
        if (!isTemporary) return -1;
        long remaining = duration - (System.currentTimeMillis() - startTime);
        return Math.max(0, remaining);
    }
    
    public String getPowerUpName() { return powerUpName; }
    public Mario getDecoratedMario() { return decoratedMario; }
    
    // Méthodes abstraites à implémenter par les décorateurs concrets
    public abstract void applyEffect();
    public abstract void removeEffect();
    
    @Override
    public String getStatus() {
        String baseStatus = decoratedMario.getStatus();
        String decoratorInfo = " | Power-up: " + powerUpName;
        if (isTemporary) {
            decoratorInfo += " (Temps restant: " + (getRemainingTime() / 1000) + "s)";
        }
        return baseStatus + decoratorInfo;
    }
}

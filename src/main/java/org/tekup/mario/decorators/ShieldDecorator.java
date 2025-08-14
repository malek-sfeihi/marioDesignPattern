package org.tekup.mario.decorators;

import org.tekup.mario.core.Mario;

/**
 * Décorateur Shield - Bouclier protecteur
 */
public class ShieldDecorator extends PowerUpDecorator {
    private int shieldStrength = 3;
    private int currentShield;
    
    public ShieldDecorator(Mario mario) {
        super(mario, "Shield", false, 0);
        this.currentShield = shieldStrength;
        applyEffect();
    }
    
    @Override
    public void applyEffect() {
        System.out.println("🛡️ Bouclier activé ! Protection: " + shieldStrength + " points !");
    }
    
    @Override
    public void removeEffect() {
        System.out.println("🛡️ Bouclier détruit !");
    }
    
    @Override
    public void takeDamage(int damage) {
        if (isActive() && currentShield > 0) {
            int absorbedDamage = Math.min(damage, currentShield);
            currentShield -= absorbedDamage;
            int remainingDamage = damage - absorbedDamage;
            
            System.out.println("🛡️ Bouclier absorbe " + absorbedDamage + " dégâts ! Bouclier restant: " + currentShield);
            
            if (remainingDamage > 0) {
                System.out.println("💥 " + remainingDamage + " dégâts traversent le bouclier !");
                super.takeDamage(remainingDamage);
            }
            
            if (currentShield <= 0) {
                removeEffect();
            }
        } else {
            super.takeDamage(damage);
        }
    }
    
    @Override
    public boolean isActive() {
        return currentShield > 0;
    }
    
    public int getShieldStrength() { return currentShield; }
}

package org.tekup.mario.decorators;


import org.tekup.mario.core.Mario;

/**
 * Décorateur SuperPower - +1 PV, force +20%
 */
public class SuperPowerDecorator extends PowerUpDecorator {
    private int bonusHealth = 1;
    private double strengthMultiplier = 1.2;
    
    public SuperPowerDecorator(Mario mario) {
        super(mario, "Super Power", false, 0);
        applyEffect();
    }
    
    @Override
    public void applyEffect() {
        decoratedMario.setHealth(decoratedMario.getHealth() + bonusHealth);
        decoratedMario.setAttackPower((int)(decoratedMario.getAttackPower() * strengthMultiplier));
        System.out.println("🔋 Super Power activé ! +1 PV, Force +20%");
    }
    
    @Override
    public void removeEffect() {
        decoratedMario.setHealth(Math.max(1, decoratedMario.getHealth() - bonusHealth));
        decoratedMario.setAttackPower((int)(decoratedMario.getAttackPower() / strengthMultiplier));
        System.out.println("🔋 Super Power désactivé !");
    }
    
    @Override
    public void attack() {
        if (isActive()) {
            System.out.println("💪 Attaque renforcée par Super Power !");
            super.attack();
        }
    }
}

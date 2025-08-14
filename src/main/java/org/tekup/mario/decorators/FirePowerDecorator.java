package org.tekup.mario.decorators;

import org.tekup.mario.core.Mario;

/**
 * Décorateur FirePower - Attaque à distance
 */
public class FirePowerDecorator extends PowerUpDecorator {
    
    public FirePowerDecorator(Mario mario) {
        super(mario, "Fire Power", false, 0);
        applyEffect();
    }
    
    @Override
    public void applyEffect() {
        System.out.println("🔥 Fire Power activé ! Attaques à distance disponibles !");
    }
    
    @Override
    public void removeEffect() {
        System.out.println("🔥 Fire Power désactivé !");
    }
    
    @Override
    public void attack() {
        if (isActive() && decoratedMario.getEnergy() >= 10) {
            decoratedMario.setEnergy(decoratedMario.getEnergy() - 10);
            System.out.println("🔥 ATTAQUE À DISTANCE ! Mario lance une boule de feu dévastatrice !");
            System.out.println("   Portée étendue, dégâts: " + (decoratedMario.getAttackPower() + 2));
        } else if (decoratedMario.getEnergy() < 10) {
            System.out.println("🔥 Pas assez d'énergie pour l'attaque à distance ! Attaque normale...");
            super.attack();
        } else {
            super.attack();
        }
    }
    
    public void fireBlast() {
        if (isActive() && decoratedMario.getEnergy() >= 15) {
            decoratedMario.setEnergy(decoratedMario.getEnergy() - 15);
            System.out.println("🔥💥 EXPLOSION DE FEU ! Attaque de zone dévastatrice !");
        }
    }
}

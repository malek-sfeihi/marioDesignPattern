package org.tekup.mario.decorators;

import org.tekup.mario.core.Mario;

/**
 * Décorateur IcePower - Gel des ennemis
 */
public class IcePowerDecorator extends PowerUpDecorator {
    
    public IcePowerDecorator(Mario mario) {
        super(mario, "Ice Power", false, 0);
        applyEffect();
    }
    
    @Override
    public void applyEffect() {
        System.out.println("❄️ Ice Power activé ! Capacité de gel disponible !");
    }
    
    @Override
    public void removeEffect() {
        System.out.println("❄️ Ice Power désactivé !");
    }
    
    @Override
    public void attack() {
        if (isActive() && decoratedMario.getEnergy() >= 12) {
            decoratedMario.setEnergy(decoratedMario.getEnergy() - 12);
            System.out.println("❄️ ATTAQUE GLACIALE ! Mario lance une boule de glace !");
            System.out.println("   L'ennemi est gelé pendant 3 secondes ! Dégâts: " + decoratedMario.getAttackPower());
        } else if (decoratedMario.getEnergy() < 12) {
            System.out.println("❄️ Pas assez d'énergie pour l'attaque glaciale ! Attaque normale...");
            super.attack();
        } else {
            super.attack();
        }
    }
    
    public void freezeArea() {
        if (isActive() && decoratedMario.getEnergy() >= 20) {
            decoratedMario.setEnergy(decoratedMario.getEnergy() - 20);
            System.out.println("❄️🧊 ZONE GLACIALE ! Tous les ennemis à proximité sont gelés !");
        }
    }
}

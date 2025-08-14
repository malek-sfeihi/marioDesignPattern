package org.tekup.mario.decorators;


import org.tekup.mario.core.Mario;

/**
 * Décorateur SpeedBoost - Vitesse +50% (temporaire)
 */
public class SpeedBoostDecorator extends PowerUpDecorator {
    private double originalSpeed;
    private double speedMultiplier = 1.5;
    
    public SpeedBoostDecorator(Mario mario, long duration) {
        super(mario, "Speed Boost", true, duration);
        this.originalSpeed = mario.getSpeed();
        applyEffect();
    }
    
    @Override
    public void applyEffect() {
        decoratedMario.setSpeed(originalSpeed * speedMultiplier);
        System.out.println("⚡ Speed Boost activé ! Vitesse +50% pendant " + (duration/1000) + " secondes !");
    }
    
    @Override
    public void removeEffect() {
        decoratedMario.setSpeed(originalSpeed);
        System.out.println("⚡ Speed Boost terminé ! Retour à la vitesse normale.");
    }
    
    @Override
    public void move(int dx, int dy) {
        if (isActive()) {
            System.out.println("⚡ Déplacement ultra-rapide !");
            super.move(dx, dy);
        } else {
            removeEffect();
            super.move(dx, dy);
        }
    }
}

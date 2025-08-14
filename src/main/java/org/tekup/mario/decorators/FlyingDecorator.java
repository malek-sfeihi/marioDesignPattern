package org.tekup.mario.decorators;


import org.tekup.mario.core.Mario;

/**
 * Décorateur Flying - Capacité de vol
 */
public class FlyingDecorator extends PowerUpDecorator {
    private boolean isFlying = false;
    
    public FlyingDecorator(Mario mario, long duration) {
        super(mario, "Flying", true, duration);
        applyEffect();
    }
    
    @Override
    public void applyEffect() {
        System.out.println("🪶 Capacité de vol activée ! Mario peut maintenant voler pendant " + (duration/1000) + " secondes !");
    }
    
    @Override
    public void removeEffect() {
        isFlying = false;
        System.out.println("🪶 Capacité de vol terminée ! Mario redescend au sol.");
    }
    
    @Override
    public void jump() {
        if (isActive()) {
            if (!isFlying) {
                isFlying = true;
                System.out.println("🪶 Mario s'envole dans les airs !");
            } else {
                System.out.println("🪶 Mario vole plus haut !");
            }
        } else {
            removeEffect();
            super.jump();
        }
    }
    
    @Override
    public void move(int dx, int dy) {
        if (isActive()) {
            if (isFlying) {
                decoratedMario.getPosition().move(dx, dy); // Mouvement libre en vol
                System.out.println("🪶 Mario vole vers " + dx + ", " + dy);
            } else {
                super.move(dx, dy);
            }
        } else {
            removeEffect();
            super.move(dx, dy);
        }
    }
    
    public void land() {
        if (isFlying) {
            isFlying = false;
            System.out.println("🪶 Mario atterrit au sol.");
        }
    }
    
    public boolean isCurrentlyFlying() { return isFlying && isActive(); }
}

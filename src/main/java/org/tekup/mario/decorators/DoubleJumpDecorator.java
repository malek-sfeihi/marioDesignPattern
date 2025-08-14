package org.tekup.mario.decorators;

import org.tekup.mario.core.Mario;

/**
 * Décorateur DoubleJump - Saut supplémentaire
 */
public class DoubleJumpDecorator extends PowerUpDecorator {
    private boolean hasUsedDoubleJump = false;
    private boolean isInAir = false;
    
    public DoubleJumpDecorator(Mario mario) {
        super(mario, "Double Jump", false, 0);
        applyEffect();
    }
    
    @Override
    public void applyEffect() {
        System.out.println("🦘 Double Jump activé ! Mario peut faire un saut supplémentaire en l'air !");
    }
    
    @Override
    public void removeEffect() {
        System.out.println("🦘 Double Jump désactivé !");
    }
    
    @Override
    public void jump() {
        if (isActive()) {
            if (!isInAir) {
                // Premier saut
                isInAir = true;
                hasUsedDoubleJump = false;
                System.out.println("🦘 Premier saut de Mario !");
                super.jump();
            } else if (!hasUsedDoubleJump) {
                // Deuxième saut
                hasUsedDoubleJump = true;
                System.out.println("🦘 DOUBLE SAUT ! Mario bondit encore plus haut !");
                System.out.println("   Hauteur supplémentaire: " + (decoratedMario.getJumpHeight() * 0.8));
            } else {
                System.out.println("🦘 Double saut déjà utilisé ! Attendez d'atterrir.");
            }
        } else {
            super.jump();
        }
    }
    
    @Override
    public void move(int dx, int dy) {
        super.move(dx, dy);
        // Simuler l'atterrissage quand Mario se déplace au sol
        if (dy == 0) {
            land();
        }
    }
    
    public void land() {
        if (isInAir) {
            isInAir = false;
            hasUsedDoubleJump = false;
            System.out.println("🦘 Mario atterrit ! Double saut rechargé.");
        }
    }
    
    public boolean canDoubleJump() { return isActive() && isInAir && !hasUsedDoubleJump; }
}

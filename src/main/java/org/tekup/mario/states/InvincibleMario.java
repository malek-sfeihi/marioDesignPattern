package org.tekup.mario.states;

import org.tekup.mario.core.Mario;
import org.tekup.mario.core.PowerUp;
import org.tekup.mario.utils.Color;

import java.util.Timer;
import java.util.TimerTask;

/**
 * État InvincibleMario - État temporaire invulnérable
 */
public class InvincibleMario implements MarioState {
    private Mario mario;
    private MarioState previousState;
    private Timer invincibilityTimer;
    private static final int INVINCIBILITY_DURATION = 10000; // 10 secondes
    
    public InvincibleMario(Mario mario, MarioState previousState) {
        this.mario = mario;
        this.previousState = previousState;
        mario.setInvincible(true);
        mario.setSpeed(mario.getSpeed() * 1.5);
        mario.setJumpHeight(mario.getJumpHeight() * 1.3);
        mario.setAttackPower(mario.getAttackPower() * 2);
        mario.setColor(Color.YELLOW);
        
        System.out.println("⭐ INVINCIBILITÉ ACTIVÉE ! Mario brille d'une lumière dorée !");
        
        // Timer pour retourner à l'état précédent
        invincibilityTimer = new Timer();
        invincibilityTimer.schedule(new TimerTask() {
            @Override
            public void run() {
                endInvincibility();
            }
        }, INVINCIBILITY_DURATION);
    }
    
    private void endInvincibility() {
        mario.setInvincible(false);
        System.out.println("⭐ L'invincibilité se termine ! Retour à l'état précédent.");
        mario.setState(previousState);
        if (invincibilityTimer != null) {
            invincibilityTimer.cancel();
        }
    }
    
    @Override
    public void move(int dx, int dy) {
        mario.getPosition().move((int)(dx * mario.getSpeed()), dy);
        System.out.println("⭐ Invincible Mario se déplace à super vitesse de " + (int)(dx * mario.getSpeed()) + ", " + dy);
    }
    
    @Override
    public void jump() {
        System.out.println("⭐ Invincible Mario fait un super saut (hauteur: " + mario.getJumpHeight() + ")");
    }
    
    @Override
    public void attack() {
        System.out.println("⭐ Invincible Mario attaque avec une puissance dévastatrice (puissance: " + mario.getAttackPower() + ")");
        System.out.println("💥 ATTAQUE INVINCIBLE ! Tous les ennemis à proximité sont vaincus !");
    }
    
    @Override
    public void takeDamage(int damage) {
        System.out.println("⭐ Invincible Mario est immunisé aux dégâts ! (" + damage + " dégâts ignorés)");
    }
    
    @Override
    public void collectPowerUp(PowerUp powerUp) {
        System.out.println("⭐ Invincible Mario ramasse : " + powerUp.getName());
        mario.addScore(500); // Points bonus en mode invincible
        System.out.println("Points bonus d'invincibilité ! +500 points !");
        
        // Prolonger l'invincibilité si c'est une étoile
        if (powerUp == PowerUp.STAR) {
            if (invincibilityTimer != null) {
                invincibilityTimer.cancel();
            }
            invincibilityTimer = new Timer();
            invincibilityTimer.schedule(new TimerTask() {
                @Override
                public void run() {
                    endInvincibility();
                }
            }, INVINCIBILITY_DURATION);
            System.out.println("⭐ Invincibilité prolongée !");
        }
    }
    
    @Override
    public String getStateName() {
        return "Invincible Mario";
    }
}

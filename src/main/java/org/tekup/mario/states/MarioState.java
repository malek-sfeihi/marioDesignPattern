package org.tekup.mario.states;


import org.tekup.mario.core.PowerUp;

/**
 * Interface State pour le pattern State
 * Définit les comportements de Mario selon son état
 */
public interface MarioState {
    void move(int dx, int dy);
    void jump();
    void attack();
    void takeDamage(int damage);
    void collectPowerUp(PowerUp powerUp);
    String getStateName();
}

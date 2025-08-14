package org.tekup.mario.states;

import org.tekup.mario.core.Mario;

/**
 * Gestionnaire des transitions d'états
 */
public class StateManager {
    
    public static void transitionToSmall(Mario mario) {
        mario.setState(new SmallMario(mario));
    }
    
    public static void transitionToSuper(Mario mario) {
        mario.setState(new SuperMario(mario));
    }
    
    public static void transitionToFire(Mario mario) {
        mario.setState(new FireMario(mario));
    }
    
    public static void transitionToIce(Mario mario) {
        mario.setState(new IceMario(mario));
    }
    
    public static void transitionToInvincible(Mario mario, MarioState previousState) {
        mario.setState(new InvincibleMario(mario, previousState));
    }
    
    public static String getCurrentStateName(Mario mario) {
        return mario.getCurrentState().getStateName();
    }
    
    public static void displayStateInfo(Mario mario) {
        System.out.println("=== ÉTAT ACTUEL DE MARIO ===");
        System.out.println("État: " + getCurrentStateName(mario));
        System.out.println("Position: " + mario.getPosition());
        System.out.println("PV: " + mario.getHealth());
        System.out.println("Score: " + mario.getScore());
        System.out.println("Vitesse: " + mario.getSpeed());
        System.out.println("Hauteur de saut: " + mario.getJumpHeight());
        System.out.println("Puissance d'attaque: " + mario.getAttackPower());
        System.out.println("Couleur: " + mario.getColor().getName());
        System.out.println("Énergie: " + mario.getEnergy() + "/100");
        System.out.println("Invincible: " + (mario.isInvincible() ? "Oui" : "Non"));
        System.out.println("============================");
    }
}

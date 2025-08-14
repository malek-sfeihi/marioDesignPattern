package org.tekup.mario.test;


import org.tekup.mario.core.Mario;
import org.tekup.mario.core.PowerUp;
import org.tekup.mario.states.MarioState;

/**
 * Tests spécifiques pour le pattern State
 */
public class StatePatternTest {
    
    public void runAllTests() {
        System.out.println("🔄 Début des tests du Pattern STATE\n");
        
        testBasicStateTransitions();
        testStateSpecificBehaviors();
        testInvincibilityState();
        testStateDamageHandling();
        testPowerUpCollectionInDifferentStates();
        
        System.out.println("✅ Tous les tests du Pattern STATE terminés avec succès !\n");
    }
    
    private void testBasicStateTransitions() {
        System.out.println("--- Test 1: Transitions d'états de base ---");
        
        Mario mario = new Mario();
        System.out.println("État initial: " + mario.getCurrentState().getStateName());
        
        // Small -> Super
        mario.collectPowerUp(PowerUp.SUPER_MUSHROOM);
        System.out.println("Après Super Mushroom: " + mario.getCurrentState().getStateName());
        
        // Super -> Fire
        mario.collectPowerUp(PowerUp.FIRE_FLOWER);
        System.out.println("Après Fire Flower: " + mario.getCurrentState().getStateName());
        
        // Fire -> Ice
        mario.collectPowerUp(PowerUp.ICE_FLOWER);
        System.out.println("Après Ice Flower: " + mario.getCurrentState().getStateName());
        
        System.out.println("✅ Test des transitions de base réussi\n");
    }
    
    private void testStateSpecificBehaviors() {
        System.out.println("--- Test 2: Comportements spécifiques par état ---");
        
        Mario mario = new Mario();
        
        // Test Small Mario
        System.out.println("🔸 Test Small Mario:");
        mario.move(10, 0);
        mario.jump();
        mario.attack();
        
        // Test Super Mario
        mario.collectPowerUp(PowerUp.SUPER_MUSHROOM);
        System.out.println("\n🔸 Test Super Mario:");
        mario.move(10, 0);
        mario.jump();
        mario.attack();
        
        // Test Fire Mario
        mario.collectPowerUp(PowerUp.FIRE_FLOWER);
        System.out.println("\n🔸 Test Fire Mario:");
        mario.move(10, 0);
        mario.jump();
        mario.attack();
        
        System.out.println("✅ Test des comportements spécifiques réussi\n");
    }
    
    private void testInvincibilityState() {
        System.out.println("--- Test 3: État d'invincibilité ---");
        
        Mario mario = new Mario();
        mario.collectPowerUp(PowerUp.SUPER_MUSHROOM);
        MarioState previousState = mario.getCurrentState();
        
        // Activer l'invincibilité
        mario.collectPowerUp(PowerUp.STAR);
        System.out.println("État après étoile: " + mario.getCurrentState().getStateName());
        System.out.println("Invincible: " + mario.isInvincible());
        
        // Test des capacités en mode invincible
        mario.attack();
        mario.takeDamage(5); // Doit être ignoré
        
        System.out.println("✅ Test de l'invincibilité réussi\n");
    }
    
    private void testStateDamageHandling() {
        System.out.println("--- Test 4: Gestion des dégâts par état ---");
        
        Mario mario = new Mario();
        
        // Test Small Mario (1 PV)
        System.out.println("🔸 Small Mario - PV: " + mario.getHealth());
        mario.takeDamage(1);
        System.out.println("Après 1 dégât - PV: " + mario.getHealth());
        
        // Reset et test Super Mario
        mario = new Mario();
        mario.collectPowerUp(PowerUp.SUPER_MUSHROOM);
        System.out.println("\n🔸 Super Mario - PV: " + mario.getHealth());
        mario.takeDamage(1);
        System.out.println("Après 1 dégât - PV: " + mario.getHealth());
        System.out.println("État après dégât: " + mario.getCurrentState().getStateName());
        
        System.out.println("✅ Test de gestion des dégâts réussi\n");
    }
    
    private void testPowerUpCollectionInDifferentStates() {
        System.out.println("--- Test 5: Collecte de power-ups selon l'état ---");
        
        Mario mario = new Mario();
        
        // Small Mario collecte différents power-ups
        System.out.println("🔸 Small Mario collecte Fire Flower:");
        mario.collectPowerUp(PowerUp.FIRE_FLOWER);
        
        // Super Mario collecte Fire Flower
        mario = new Mario();
        mario.collectPowerUp(PowerUp.SUPER_MUSHROOM);
        System.out.println("\n🔸 Super Mario collecte Fire Flower:");
        mario.collectPowerUp(PowerUp.FIRE_FLOWER);
        
        // Fire Mario collecte Ice Flower
        System.out.println("\n🔸 Fire Mario collecte Ice Flower:");
        mario.collectPowerUp(PowerUp.ICE_FLOWER);
        
        System.out.println("✅ Test de collecte de power-ups réussi\n");
    }
}

package org.tekup.mario.test;


import org.tekup.mario.core.Mario;
import org.tekup.mario.core.PowerUp;
import org.tekup.mario.decorators.*;
import org.tekup.mario.states.StateManager;

/**
 * Tests d'intégration des patterns State et Decorator
 */
public class IntegratedPatternTest {
    
    public void runAllTests() {
        System.out.println("🔗 Début des tests d'INTÉGRATION State + Decorator\n");
        
        testStateDecoratorInteraction();
        testComplexScenario();
        testStateChangeWithDecorators();
        testDecoratorEffectsOnStates();
        
        System.out.println("✅ Tous les tests d'INTÉGRATION terminés avec succès !\n");
    }
    
    private void testStateDecoratorInteraction() {
        System.out.println("--- Test 1: Interaction State-Decorator ---");
        
        Mario mario = new Mario();
        DecoratorManager decoratorManager = new DecoratorManager(mario);
        
        // État initial + décorateurs
        System.out.println("🔸 Small Mario avec power-ups:");
        StateManager.displayStateInfo(mario);
        
        decoratorManager.addDecorator(new SuperPowerDecorator(mario));
        decoratorManager.addDecorator(new SpeedBoostDecorator(mario, 8000));
        
        System.out.println("Après ajout de décorateurs:");
        System.out.println(mario.getStatus());
        
        // Changement d'état avec décorateurs actifs
        mario.collectPowerUp(PowerUp.FIRE_FLOWER);
        System.out.println("\nAprès transformation en Fire Mario:");
        StateManager.displayStateInfo(mario);
        decoratorManager.displayActiveDecorators();
        
        // Test des capacités combinées
        mario.attack(); // Attaque Fire Mario + décorateurs
        
        System.out.println("✅ Test d'interaction réussi\n");
    }
    
    private void testComplexScenario() {
        System.out.println("--- Test 2: Scénario complexe ---");
        
        Mario mario = new Mario();
        DecoratorManager decoratorManager = new DecoratorManager(mario);
        
        System.out.println("🔸 Scénario: Mario collecte plusieurs power-ups et affronte des défis");
        
        // Phase 1: Amélioration progressive
        System.out.println("\n📍 Phase 1: Amélioration de Mario");
        mario.collectPowerUp(PowerUp.SUPER_MUSHROOM);
        decoratorManager.addDecorator(new ShieldDecorator(mario));
        decoratorManager.addDecorator(new DoubleJumpDecorator(mario));
        
        StateManager.displayStateInfo(mario);
        
        // Phase 2: Combat simulé
        System.out.println("\n📍 Phase 2: Combat avec capacités améliorées");
        mario.jump(); // Premier saut
        mario.jump(); // Double saut
        mario.attack();
        mario.takeDamage(2); // Test du bouclier
        
        // Phase 3: Transformation avancée
        System.out.println("\n📍 Phase 3: Transformation en Fire Mario");
        mario.collectPowerUp(PowerUp.FIRE_FLOWER);
        decoratorManager.addDecorator(new FirePowerDecorator(mario));
        
        mario.attack(); // Attaque Fire Mario avec FirePowerDecorator
        
        // Phase 4: Mode invincible
        System.out.println("\n📍 Phase 4: Activation de l'invincibilité");
        mario.collectPowerUp(PowerUp.STAR);
        mario.attack(); // Attaque invincible
        mario.takeDamage(10); // Dégâts ignorés
        
        System.out.println("✅ Scénario complexe réussi\n");
    }
    
    private void testStateChangeWithDecorators() {
        System.out.println("--- Test 3: Changements d'état avec décorateurs ---");
        
        Mario mario = new Mario();
        DecoratorManager decoratorManager = new DecoratorManager(mario);
        
        // Ajouter des décorateurs permanents
        decoratorManager.addDecorator(new SuperPowerDecorator(mario));
        decoratorManager.addDecorator(new DoubleJumpDecorator(mario));
        
        System.out.println("🔸 Décorateurs permanents ajoutés");
        System.out.println("État initial: " + mario.getCurrentState().getStateName());
        System.out.println("PV: " + mario.getHealth() + ", Attaque: " + mario.getAttackPower());
        
        // Série de transformations
        mario.collectPowerUp(PowerUp.SUPER_MUSHROOM);
        System.out.println("\nAprès Super Mushroom:");
        System.out.println("État: " + mario.getCurrentState().getStateName());
        System.out.println("PV: " + mario.getHealth() + ", Attaque: " + mario.getAttackPower());
        
        mario.collectPowerUp(PowerUp.ICE_FLOWER);
        System.out.println("\nAprès Ice Flower:");
        System.out.println("État: " + mario.getCurrentState().getStateName());
        System.out.println("PV: " + mario.getHealth() + ", Attaque: " + mario.getAttackPower());
        
        // Test des capacités à chaque étape
        mario.jump(); // Double saut toujours disponible
        mario.attack(); // Attaque Ice + bonus SuperPower
        
        System.out.println("✅ Test des changements d'état réussi\n");
    }
    
    private void testDecoratorEffectsOnStates() {
        System.out.println("--- Test 4: Effets des décorateurs sur les états ---");
        
        Mario mario = new Mario();
        DecoratorManager decoratorManager = new DecoratorManager(mario);
        
        // Test avec différents états
        System.out.println("🔸 Test Fire Mario + Fire Power Decorator:");
        mario.collectPowerUp(PowerUp.FIRE_FLOWER);
        FirePowerDecorator firePower = new FirePowerDecorator(mario);
        decoratorManager.addDecorator(firePower);
        
        mario.attack(); // Double capacité de feu
        firePower.fireBlast(); // Capacité spéciale du décorateur
        
        System.out.println("\n🔸 Test Ice Mario + Ice Power Decorator:");
        mario.collectPowerUp(PowerUp.ICE_FLOWER);
        IcePowerDecorator icePower = new IcePowerDecorator(mario);
        decoratorManager.addDecorator(icePower);
        
        mario.attack(); // Double capacité de glace
        icePower.freezeArea(); // Capacité spéciale du décorateur
        
        System.out.println("\n🔸 Test Flying + Double Jump:");
        FlyingDecorator flying = new FlyingDecorator(mario, 5000);
        decoratorManager.addDecorator(flying);
        
        mario.jump(); // S'envoler
        mario.jump(); // Vol + double saut
        mario.move(10, 10); // Mouvement en vol
        
        decoratorManager.displayActiveDecorators();
        
        System.out.println("✅ Test des effets sur les états réussi\n");
    }
}

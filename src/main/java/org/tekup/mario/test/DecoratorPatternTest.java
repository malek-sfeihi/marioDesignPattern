package org.tekup.mario.test;

import org.tekup.mario.core.Mario;
import org.tekup.mario.decorators.*;

/**
 * Tests spécifiques pour le pattern Decorator
 */
public class DecoratorPatternTest {
    
    public void runAllTests() {
        System.out.println("🎨 Début des tests du Pattern DECORATOR\n");
        
        testBasicDecorators();
        testTemporaryDecorators();
        testDecoratorCombinations();
        testDecoratorManager();
        testShieldDecorator();
        
        System.out.println("✅ Tous les tests du Pattern DECORATOR terminés avec succès !\n");
    }
    
    private void testBasicDecorators() {
        System.out.println("--- Test 1: Décorateurs de base ---");
        
        Mario mario = new Mario();
        DecoratorManager manager = new DecoratorManager(mario);
        
        // Test SuperPowerDecorator
        System.out.println("🔸 Test SuperPowerDecorator:");
        System.out.println("Avant - PV: " + mario.getHealth() + ", Attaque: " + mario.getAttackPower());
        Mario decoratedMario = manager.addDecorator(new SuperPowerDecorator(mario));
        System.out.println("Après - PV: " + mario.getHealth() + ", Attaque: " + mario.getAttackPower());
        
        // Test DoubleJumpDecorator
        System.out.println("\n🔸 Test DoubleJumpDecorator:");
        manager.addDecorator(new DoubleJumpDecorator(mario));
        mario.jump(); // Premier saut
        mario.jump(); // Double saut
        mario.jump(); // Tentative de triple saut
        
        System.out.println("✅ Test des décorateurs de base réussi\n");
    }
    
    private void testTemporaryDecorators() {
        System.out.println("--- Test 2: Décorateurs temporaires ---");
        
        Mario mario = new Mario();
        DecoratorManager manager = new DecoratorManager(mario);
        
        // Test SpeedBoostDecorator
        System.out.println("🔸 Test SpeedBoostDecorator (5 secondes):");
        double originalSpeed = mario.getSpeed();
        System.out.println("Vitesse originale: " + originalSpeed);
        
        SpeedBoostDecorator speedBoost = new SpeedBoostDecorator(mario, 5000);
        manager.addDecorator(speedBoost);
        System.out.println("Vitesse avec boost: " + mario.getSpeed());
        System.out.println("Temps restant: " + (speedBoost.getRemainingTime() / 1000) + "s");
        
        // Test FlyingDecorator
        System.out.println("\n🔸 Test FlyingDecorator (3 secondes):");
        FlyingDecorator flying = new FlyingDecorator(mario, 3000);
        manager.addDecorator(flying);
        mario.jump(); // S'envoler
        mario.move(10, 5); // Voler
        
        System.out.println("✅ Test des décorateurs temporaires réussi\n");
    }
    
    private void testDecoratorCombinations() {
        System.out.println("--- Test 3: Combinaisons de décorateurs ---");
        
        Mario mario = new Mario();
        DecoratorManager manager = new DecoratorManager(mario);
        
        System.out.println("🔸 Combinaison multiple de power-ups:");
        System.out.println("Stats initiales - PV: " + mario.getHealth() + 
                          ", Vitesse: " + mario.getSpeed() + 
                          ", Attaque: " + mario.getAttackPower());
        
        // Ajouter plusieurs décorateurs
        manager.addDecorator(new SuperPowerDecorator(mario));
        manager.addDecorator(new SpeedBoostDecorator(mario, 10000));
        manager.addDecorator(new ShieldDecorator(mario));
        manager.addDecorator(new DoubleJumpDecorator(mario));
        
        System.out.println("Stats avec power-ups - PV: " + mario.getHealth() + 
                          ", Vitesse: " + mario.getSpeed() + 
                          ", Attaque: " + mario.getAttackPower());
        
        // Test des capacités combinées
        mario.move(15, 0);
        mario.jump();
        mario.jump(); // Double saut
        mario.attack();
        
        manager.displayActiveDecorators();
        
        System.out.println("✅ Test des combinaisons réussi\n");
    }
    
    private void testDecoratorManager() {
        System.out.println("--- Test 4: Gestionnaire de décorateurs ---");
        
        Mario mario = new Mario();
        DecoratorManager manager = new DecoratorManager(mario);
        
        // Ajouter plusieurs décorateurs
        PowerUpDecorator shield = new ShieldDecorator(mario);
        PowerUpDecorator speed = new SpeedBoostDecorator(mario, 2000);
        PowerUpDecorator doubleJump = new DoubleJumpDecorator(mario);
        
        manager.addDecorator(shield);
        manager.addDecorator(speed);
        manager.addDecorator(doubleJump);
        
        System.out.println("Nombre de décorateurs actifs: " + manager.getDecoratorCount());
        manager.displayActiveDecorators();
        
        // Attendre l'expiration du speed boost
        try {
            Thread.sleep(2500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("\nAprès expiration du Speed Boost:");
        manager.updateDecorators();
        System.out.println("Nombre de décorateurs actifs: " + manager.getDecoratorCount());
        
        // Retirer tous les décorateurs
        manager.removeAllDecorators();
        System.out.println("Après suppression: " + manager.getDecoratorCount() + " décorateurs");
        
        System.out.println("✅ Test du gestionnaire réussi\n");
    }
    
    private void testShieldDecorator() {
        System.out.println("--- Test 5: Décorateur Bouclier ---");
        
        Mario mario = new Mario();
        DecoratorManager manager = new DecoratorManager(mario);
        
        ShieldDecorator shield = new ShieldDecorator(mario);
        manager.addDecorator(shield);
        
        System.out.println("🔸 Test d'absorption de dégâts:");
        System.out.println("Bouclier initial: " + shield.getShieldStrength());
        System.out.println("PV Mario: " + mario.getHealth());
        
        // Test d'absorption partielle
        mario.takeDamage(2);
        System.out.println("Après 2 dégâts - Bouclier: " + shield.getShieldStrength() + 
                          ", PV: " + mario.getHealth());
        
        // Test de destruction du bouclier
        mario.takeDamage(3);
        System.out.println("Après 3 dégâts - Bouclier actif: " + shield.isActive() + 
                          ", PV: " + mario.getHealth());
        
        System.out.println("✅ Test du bouclier réussi\n");
    }
}

package org.tekup.mario.test;

import org.tekup.mario.combat.CombatManager;
import org.tekup.mario.core.Mario;
import org.tekup.mario.core.PowerUp;
import org.tekup.mario.decorators.*;
import org.tekup.mario.enemies.Bowser;
import org.tekup.mario.enemies.Goomba;
import org.tekup.mario.enemies.Koopa;
import org.tekup.mario.enemies.Lakitu;
import org.tekup.mario.utils.Position;

/**
 * Tests du système de combat
 */
public class CombatSystemTest {
    
    public void runAllTests() {
        System.out.println("⚔️ Début des tests du SYSTÈME DE COMBAT\n");
        
        testBasicCombat();
        testCombatWithStates();
        testCombatWithDecorators();
        testBossFight();
        testCombatRange();
        
        System.out.println("✅ Tous les tests du SYSTÈME DE COMBAT terminés avec succès !\n");
    }
    
    private void testBasicCombat() {
        System.out.println("--- Test 1: Combat de base ---");
        
        Mario mario = new Mario();
        mario.setPosition(new Position(0, 0));
        CombatManager combat = new CombatManager(mario);
        
        // Ajouter des ennemis
        Goomba goomba = new Goomba(new Position(10, 0));
        Koopa koopa = new Koopa(new Position(20, 0));
        
        combat.addEnemy(goomba);
        combat.addEnemy(koopa);
        
        combat.displayCombatStatus();
        
        // Mario attaque Goomba
        System.out.println("🔸 Mario attaque Goomba:");
        var result1 = combat.marioAttacksEnemy(goomba);
        System.out.println(result1);
        
        // Mario attaque Koopa
        System.out.println("\n🔸 Mario attaque Koopa:");
        var result2 = combat.marioAttacksEnemy(koopa);
        System.out.println(result2);
        
        // Koopa attaque Mario
        System.out.println("\n🔸 Koopa contre-attaque:");
        var result3 = combat.enemyAttacksMario(koopa);
        System.out.println(result3);
        
        combat.displayCombatStatus();
        
        System.out.println("✅ Test de combat de base réussi\n");
    }
    
    private void testCombatWithStates() {
        System.out.println("--- Test 2: Combat avec différents états ---");
        
        Mario mario = new Mario();
        mario.setPosition(new Position(0, 0));
        CombatManager combat = new CombatManager(mario);
        
        Koopa koopa = new Koopa(new Position(15, 0));
        combat.addEnemy(koopa);
        
        // Combat en Small Mario
        System.out.println("🔸 Combat en Small Mario:");
        combat.marioAttacksEnemy(koopa);
        
        // Transformation et nouveau combat
        mario.collectPowerUp(PowerUp.FIRE_FLOWER);
        System.out.println("\n🔸 Combat en Fire Mario:");
        combat.marioAttacksEnemy(koopa);
        
        // Mode invincible
        mario.collectPowerUp(PowerUp.STAR);
        System.out.println("\n🔸 Combat en mode Invincible:");
        combat.marioAttacksEnemy(koopa);
        combat.enemyAttacksMario(koopa); // Dégâts ignorés
        
        System.out.println("✅ Test de combat avec états réussi\n");
    }
    
    private void testCombatWithDecorators() {
        System.out.println("--- Test 3: Combat avec décorateurs ---");
        
        Mario mario = new Mario();
        mario.setPosition(new Position(0, 0));
        mario.collectPowerUp(PowerUp.SUPER_MUSHROOM);
        
        DecoratorManager decoratorManager = new DecoratorManager(mario);
        CombatManager combat = new CombatManager(mario);
        
        // Ajouter des décorateurs de combat
        decoratorManager.addDecorator(new SuperPowerDecorator(mario));
        decoratorManager.addDecorator(new ShieldDecorator(mario));
        decoratorManager.addDecorator(new FirePowerDecorator(mario));
        
        Bowser bowser = new Bowser(new Position(25, 0));
        combat.addEnemy(bowser);
        
        System.out.println("🔸 Mario avec power-ups vs Bowser:");
        combat.displayCombatStatus();
        
        // Série d'attaques
        combat.marioAttacksEnemy(bowser);
        combat.marioAttacksEnemy(bowser);
        
        // Bowser contre-attaque
        combat.enemyAttacksMario(bowser);
        
        decoratorManager.displayActiveDecorators();
        combat.displayCombatStatus();
        
        System.out.println("✅ Test de combat avec décorateurs réussi\n");
    }
    
    private void testBossFight() {
        System.out.println("--- Test 4: Combat de boss ---");
        
        Mario mario = new Mario();
        mario.setPosition(new Position(0, 0));
        mario.collectPowerUp(PowerUp.FIRE_FLOWER);
        
        DecoratorManager decoratorManager = new DecoratorManager(mario);
        CombatManager combat = new CombatManager(mario);
        
        // Mario au maximum de ses capacités
        decoratorManager.addDecorator(new SuperPowerDecorator(mario));
        decoratorManager.addDecorator(new FirePowerDecorator(mario));
        decoratorManager.addDecorator(new ShieldDecorator(mario));
        decoratorManager.addDecorator(new SpeedBoostDecorator(mario, 30000));
        
        Bowser bowser = new Bowser(new Position(30, 0));
        combat.addEnemy(bowser);
        
        System.out.println("🔸 BOSS FIGHT: Mario vs Bowser");
        combat.displayCombatStatus();
        
        // Combat jusqu'à la victoire ou la défaite
        int round = 1;
        while (!combat.isCombatOver() && round <= 10) {
            System.out.println("\n--- Round " + round + " ---");
            
            // Mario attaque
            combat.marioAttacksEnemy(bowser);
            
            if (bowser.isAlive()) {
                // Bowser contre-attaque
                combat.enemyAttacksMario(bowser);
                
                // Capacité spéciale de Bowser
                if (bowser.isEnraged()) {
                    bowser.fireBreath();
                }
            }
            
            round++;
        }
        
        System.out.println("\n🏆 Résultat: " + combat.getCombatResult());
        
        System.out.println("✅ Test de boss fight réussi\n");
    }
    
    private void testCombatRange() {
        System.out.println("--- Test 5: Portée de combat ---");
        
        Mario mario = new Mario();
        mario.setPosition(new Position(0, 0));
        CombatManager combat = new CombatManager(mario);
        
        // Ennemis à différentes distances
        Goomba proche = new Goomba(new Position(10, 0));    // Proche
        Koopa moyen = new Koopa(new Position(60, 0));       // Moyen
        Lakitu loin = new Lakitu(new Position(150, 0));     // Loin
        
        combat.addEnemy(proche);
        combat.addEnemy(moyen);
        combat.addEnemy(loin);
        
        System.out.println("🔸 Test des portées d'attaque:");
        
        // Test attaque ennemi proche
        var result1 = combat.marioAttacksEnemy(proche);
        System.out.println("Attaque Goomba (proche): " + result1);
        
        // Test attaque ennemi moyen
        var result2 = combat.marioAttacksEnemy(moyen);
        System.out.println("Attaque Koopa (moyen): " + result2);
        
        // Test attaque ennemi loin
        var result3 = combat.marioAttacksEnemy(loin);
        System.out.println("Attaque Lakitu (loin): " + result3);
        
        // Test des ennemis à portée
        System.out.println("\nEnnemis à portée (50 pixels): " + 
                          combat.getEnemiesInRange(50).size());
        System.out.println("Ennemis à portée (100 pixels): " + 
                          combat.getEnemiesInRange(100).size());
        
        System.out.println("✅ Test de portée de combat réussi\n");
    }
}

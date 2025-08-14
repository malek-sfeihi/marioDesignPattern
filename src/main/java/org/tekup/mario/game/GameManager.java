package org.tekup.mario.game;


import org.tekup.mario.combat.CombatManager;
import org.tekup.mario.core.Mario;
import org.tekup.mario.core.PowerUp;
import org.tekup.mario.decorators.*;
import org.tekup.mario.enemies.*;
import org.tekup.mario.utils.Position;

import java.util.List;
import java.util.Random;
import java.util.Scanner;

/**
 * Gestionnaire principal du jeu
 */
public class GameManager {
    private Mario mario;
    private CombatManager combatManager;
    private DecoratorManager decoratorManager;
    private Scanner scanner;
    private boolean gameRunning;
    private int level;
    
    public GameManager() {
        this.mario = new Mario();
        this.combatManager = new CombatManager(mario);
        this.decoratorManager = new DecoratorManager(mario);
        this.scanner = new Scanner(System.in);
        this.gameRunning = true;
        this.level = 1;
    }
    
    public void startGame() {
        System.out.println("🍄 === SUPER MARIO - DESIGN PATTERNS === 🍄");
        System.out.println("Bienvenue dans l'aventure de Mario !");
        System.out.println("Utilisez les patterns State et Decorator pour vaincre vos ennemis !\n");
        
        spawnEnemiesForLevel(level);
        gameLoop();
    }
    
    private void gameLoop() {
        while (gameRunning && mario.getHealth() > 0) {
            displayGameMenu();
            int choice = getPlayerChoice();
            
            switch (choice) {
                case 1: handleMovement(); break;
                case 2: handleJump(); break;
                case 3: handleAttack(); break;
                case 4: handlePowerUpCollection(); break;
                case 5: handlePowerUpManagement(); break;
                case 6: displayStatus(); break;
                case 7: combatManager.processEnemyTurns(); break;
                case 8: gameRunning = false; break;
                default: System.out.println("❌ Choix invalide !");
            }
            
            // Vérifier les conditions de fin
            if (combatManager.isCombatOver()) {
                endGame();
            }
            
            // Passer au niveau suivant si tous les ennemis sont vaincus
            if (combatManager.getAliveEnemies().isEmpty() && mario.getHealth() > 0) {
                nextLevel();
            }
        }
    }
    
    private void displayGameMenu() {
        System.out.println("\n=== ACTIONS DISPONIBLES ===");
        System.out.println("1. Se déplacer");
        System.out.println("2. Sauter");
        System.out.println("3. Attaquer un ennemi");
        System.out.println("4. Ramasser un power-up");
        System.out.println("5. Gérer les power-ups");
        System.out.println("6. Afficher le statut");
        System.out.println("7. Tour des ennemis");
        System.out.println("8. Quitter le jeu");
        System.out.print("Votre choix: ");
    }
    
    private int getPlayerChoice() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine(); // Clear invalid input
            return -1;
        }
    }
    
    private void handleMovement() {
        System.out.print("Déplacement X: ");
        int dx = scanner.nextInt();
        System.out.print("Déplacement Y: ");
        int dy = scanner.nextInt();
        mario.move(dx, dy);
    }
    
    private void handleJump() {
        mario.jump();
    }
    
    private void handleAttack() {
        List<Enemy> enemiesInRange = combatManager.getEnemiesInRange(50);
        if (enemiesInRange.isEmpty()) {
            System.out.println("❌ Aucun ennemi à portée d'attaque !");
            return;
        }
        
        System.out.println("Ennemis à portée:");
        for (int i = 0; i < enemiesInRange.size(); i++) {
            Enemy enemy = enemiesInRange.get(i);
            System.out.println((i + 1) + ". " + enemy.getName() + " (PV: " + enemy.getHealth() + ")");
        }
        
        System.out.print("Choisir l'ennemi à attaquer: ");
        int choice = scanner.nextInt() - 1;
        
        if (choice >= 0 && choice < enemiesInRange.size()) {
            Enemy target = enemiesInRange.get(choice);
            var result = combatManager.marioAttacksEnemy(target);
            System.out.println(result);
        } else {
            System.out.println("❌ Choix invalide !");
        }
    }
    
    private void handlePowerUpCollection() {
        System.out.println("Power-ups disponibles:");
        PowerUp[] powerUps = PowerUp.values();
        for (int i = 0; i < powerUps.length; i++) {
            System.out.println((i + 1) + ". " + powerUps[i].getName() + " - " + powerUps[i].getDescription());
        }
        
        System.out.print("Choisir un power-up: ");
        int choice = scanner.nextInt() - 1;
        
        if (choice >= 0 && choice < powerUps.length) {
            PowerUp selectedPowerUp = powerUps[choice];
            mario.collectPowerUp(selectedPowerUp);
            
            // Ajouter des décorateurs selon le power-up
            addDecoratorForPowerUp(selectedPowerUp);
        } else {
            System.out.println("❌ Choix invalide !");
        }
    }
    
    private void addDecoratorForPowerUp(PowerUp powerUp) {
        Mario decoratedMario = mario;
        
        switch (powerUp) {
            case SPEED_BOOST:
                decoratedMario = decoratorManager.addDecorator(new SpeedBoostDecorator(mario, 15000));
                break;
            case SHIELD:
                decoratedMario = decoratorManager.addDecorator(new ShieldDecorator(mario));
                break;
            case FLYING_FEATHER:
                decoratedMario = decoratorManager.addDecorator(new FlyingDecorator(mario, 20000));
                break;
            case DOUBLE_JUMP:
                decoratedMario = decoratorManager.addDecorator(new DoubleJumpDecorator(mario));
                break;
        }
        
        // Mettre à jour la référence si nécessaire
        if (decoratedMario != mario) {
            // Note: Dans une implémentation complète, il faudrait gérer la chaîne de décorateurs
            System.out.println("✨ Décorateur appliqué avec succès !");
        }
    }
    
    private void handlePowerUpManagement() {
        System.out.println("\n=== GESTION DES POWER-UPS ===");
        System.out.println("1. Afficher power-ups actifs");
        System.out.println("2. Retirer tous les power-ups");
        System.out.print("Votre choix: ");
        
        int choice = scanner.nextInt();
        switch (choice) {
            case 1:
                decoratorManager.displayActiveDecorators();
                break;
            case 2:
                decoratorManager.removeAllDecorators();
                break;
            default:
                System.out.println("❌ Choix invalide !");
        }
    }
    
    private void displayStatus() {
        combatManager.displayCombatStatus();
        decoratorManager.displayActiveDecorators();
    }
    
    private void spawnEnemiesForLevel(int level) {
        System.out.println("\n🎮 === NIVEAU " + level + " === 🎮");
        
        // Nettoyer les ennemis précédents
        combatManager.getEnemies().clear();
        
        Random random = new Random();
        int enemyCount = 2 + level; // Plus d'ennemis à chaque niveau
        
        for (int i = 0; i < enemyCount; i++) {
            Position randomPos = new Position(
                random.nextInt(200) - 100,
                random.nextInt(200) - 100
            );
            
            Enemy enemy;
            int enemyType = random.nextInt(4);
            
            switch (enemyType) {
                case 0: enemy = new Goomba(randomPos); break;
                case 1: enemy = new Koopa(randomPos); break;
                case 2: enemy = new PiranhaPlant(randomPos); break;
                case 3: enemy = new Lakitu(randomPos); break;
                default: enemy = new Goomba(randomPos);
            }
            
            combatManager.addEnemy(enemy);
        }
        
        // Boss au niveau 5
        if (level == 5) {
            Position bossPos = new Position(0, 100);
            combatManager.addEnemy(new Bowser(bossPos));
            System.out.println("👑 BOSS FIGHT ! Bowser apparaît !");
        }
    }
    
    private void nextLevel() {
        level++;
        System.out.println("\n🎉 NIVEAU TERMINÉ ! Passage au niveau " + level);
        mario.addScore(500 * level); // Bonus de niveau
        mario.setEnergy(100); // Recharge complète
        
        if (level <= 5) {
            spawnEnemiesForLevel(level);
        } else {
            System.out.println("🏆 FÉLICITATIONS ! Vous avez terminé tous les niveaux !");
            gameRunning = false;
        }
    }
    
    private void endGame() {
        System.out.println("\n" + combatManager.getCombatResult());
        System.out.println("Score final: " + mario.getScore());
        System.out.println("Niveau atteint: " + level);
        System.out.println("\nMerci d'avoir joué à Super Mario - Design Patterns !");
        gameRunning = false;
    }
    
    // Getters pour les tests
    public Mario getMario() { return mario; }
    public CombatManager getCombatManager() { return combatManager; }
    public DecoratorManager getDecoratorManager() { return decoratorManager; }
    public int getLevel() { return level; }
}

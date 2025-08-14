package org.tekup.mario.combat;



import org.tekup.mario.core.Mario;
import org.tekup.mario.enemies.Enemy;
import org.tekup.mario.utils.Position;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Gestionnaire du système de combat
 */
public class CombatManager {
    private Mario mario;
    private List<Enemy> enemies;
    private Random random;
    private int totalScore;
    
    public CombatManager(Mario mario) {
        this.mario = mario;
        this.enemies = new ArrayList<>();
        this.random = new Random();
        this.totalScore = 0;
    }
    
    public void addEnemy(Enemy enemy) {
        enemies.add(enemy);
        System.out.println("⚔️ " + enemy.getName() + " apparaît en " + enemy.getPosition() + " !");
    }
    
    public void removeEnemy(Enemy enemy) {
        if (enemies.remove(enemy)) {
            System.out.println("💀 " + enemy.getName() + " a été retiré du combat !");
        }
    }
    
    public CombatResult marioAttacksEnemy(Enemy enemy) {
        if (!enemy.isAlive()) {
            return new CombatResult(false, "L'ennemi est déjà vaincu !");
        }
        
        if (!isInRange(mario.getPosition(), enemy.getPosition(), 50)) {
            return new CombatResult(false, "L'ennemi est trop loin pour être attaqué !");
        }
        
        System.out.println("⚔️ COMBAT ! Mario attaque " + enemy.getName() + " !");
        
        // Calcul des dégâts avec variabilité
        int baseDamage = mario.getAttackPower();
        int actualDamage = baseDamage + random.nextInt(3) - 1; // ±1 de variabilité
        actualDamage = Math.max(1, actualDamage); // Minimum 1 dégât
        
        // Attaque spéciale selon l'état de Mario
        String stateBonus = getStateAttackBonus();
        if (!stateBonus.isEmpty()) {
            actualDamage += 1;
            System.out.println(stateBonus);
        }
        
        enemy.takeDamage(actualDamage);
        
        if (!enemy.isAlive()) {
            int scoreGained = calculateScoreReward(enemy);
            mario.addScore(scoreGained);
            totalScore += scoreGained;
            removeEnemy(enemy);
            return new CombatResult(true, "Ennemi vaincu ! +" + scoreGained + " points !");
        }
        
        return new CombatResult(true, "Ennemi blessé ! PV restants: " + enemy.getHealth());
    }
    
    public CombatResult enemyAttacksMario(Enemy enemy) {
        if (!enemy.isAlive()) {
            return new CombatResult(false, "L'ennemi est vaincu et ne peut pas attaquer !");
        }
        
        if (!isInRange(mario.getPosition(), enemy.getPosition(), 60)) {
            return new CombatResult(false, enemy.getName() + " est trop loin pour attaquer !");
        }
        
        System.out.println("💥 " + enemy.getName() + " attaque Mario !");
        
        int damage = enemy.getAttackPower();
        
        // Chance d'esquive selon la vitesse de Mario
        if (random.nextDouble() < (mario.getSpeed() - 1.0) * 0.1) {
            System.out.println("💨 Mario esquive l'attaque grâce à sa vitesse !");
            return new CombatResult(true, "Attaque esquivée !");
        }
        
        mario.takeDamage(damage);
        
        if (mario.getHealth() <= 0) {
            return new CombatResult(true, "💀 GAME OVER ! Mario a été vaincu !");
        }
        
        return new CombatResult(true, "Mario subit " + damage + " dégâts ! PV: " + mario.getHealth());
    }
    
    public void processEnemyTurns() {
        System.out.println("\n=== TOUR DES ENNEMIS ===");
        List<Enemy> aliveEnemies = getAliveEnemies();
        
        for (Enemy enemy : aliveEnemies) {
            if (random.nextDouble() < 0.7) { // 70% de chance d'attaquer
                enemyAttacksMario(enemy);
            } else {
                // L'ennemi se déplace aléatoirement
                int dx = random.nextInt(21) - 10; // -10 à +10
                int dy = random.nextInt(21) - 10;
                enemy.getPosition().move(dx, dy);
                System.out.println("🚶 " + enemy.getName() + " se déplace vers " + enemy.getPosition());
            }
        }
    }
    
    public List<Enemy> getEnemiesInRange(int range) {
        List<Enemy> enemiesInRange = new ArrayList<>();
        for (Enemy enemy : enemies) {
            if (enemy.isAlive() && isInRange(mario.getPosition(), enemy.getPosition(), range)) {
                enemiesInRange.add(enemy);
            }
        }
        return enemiesInRange;
    }
    
    public List<Enemy> getAliveEnemies() {
        return enemies.stream()
                .filter(Enemy::isAlive)
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
    
    public boolean isInRange(Position pos1, Position pos2, int range) {
        int dx = pos1.getX() - pos2.getX();
        int dy = pos1.getY() - pos2.getY();
        double distance = Math.sqrt(dx * dx + dy * dy);
        return distance <= range;
    }
    
    private String getStateAttackBonus() {
        String stateName = mario.getCurrentState().getStateName();
        switch (stateName) {
            case "Fire Mario":
                return "🔥 Attaque enflammée ! Dégâts bonus !";
            case "Ice Mario":
                return "❄️ Attaque glaciale ! Dégâts bonus !";
            case "Invincible Mario":
                return "⭐ Attaque invincible ! Dégâts doublés !";
            default:
                return "";
        }
    }
    
    private int calculateScoreReward(Enemy enemy) {
        int baseScore = 100;
        switch (enemy.getName()) {
            case "Goomba": return baseScore;
            case "Koopa": return baseScore * 2;
            case "Piranha Plant": return baseScore * 3;
            case "Lakitu": return baseScore * 4;
            case "Bowser": return baseScore * 10;
            default: return baseScore;
        }
    }
    
    public void displayCombatStatus() {
        System.out.println("\n=== STATUT DU COMBAT ===");
        System.out.println("Mario: " + mario.getStatus());
        System.out.println("Position: " + mario.getPosition());
        System.out.println("\nEnnemis vivants: " + getAliveEnemies().size());
        for (Enemy enemy : getAliveEnemies()) {
            System.out.println("- " + enemy.getName() + " (PV: " + enemy.getHealth() + ") en " + enemy.getPosition());
        }
        System.out.println("Score total: " + (mario.getScore() + totalScore));
        System.out.println("========================\n");
    }
    
    public boolean isCombatOver() {
        return getAliveEnemies().isEmpty() || mario.getHealth() <= 0;
    }
    
    public String getCombatResult() {
        if (mario.getHealth() <= 0) {
            return "DÉFAITE ! Mario a été vaincu !";
        } else if (getAliveEnemies().isEmpty()) {
            return "VICTOIRE ! Tous les ennemis ont été vaincus !";
        }
        return "Combat en cours...";
    }
    
    // Getters
    public List<Enemy> getEnemies() { return new ArrayList<>(enemies); }
    public int getTotalScore() { return totalScore; }
}

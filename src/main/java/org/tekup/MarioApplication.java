package org.tekup;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.tekup.mario.game.GameManager;
import org.tekup.mario.test.*;

/**
 * Classe principale de démonstration - Point d'entrée du programme
 * Démontre l'utilisation des patterns State et Decorator dans le jeu Super Mario
 */
@SpringBootApplication
public class MarioApplication {

    public static void main(String[] args) {
        System.out.println("🍄 ========================================== 🍄");
        System.out.println("   SUPER MARIO - DESIGN PATTERNS DEMO");
        System.out.println("   Patterns: STATE + DECORATOR");
        System.out.println("   Auteur: [Votre Nom]");
        System.out.println("   Sujet B - TP Design Patterns");
        System.out.println("🍄 ========================================== 🍄\n");

        // Menu de démonstration
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        boolean running = true;

        while (running) {
            displayMainMenu();
            int choice = getChoice(scanner);

            switch (choice) {
                case 1:
                    runStatePatternDemo();
                    break;
                case 2:
                    runDecoratorPatternDemo();
                    break;
                case 3:
                    runIntegratedDemo();
                    break;
                case 4:
                    runCombatDemo();
                    break;
                case 5:
                    runCompleteGameDemo();
                    break;
                case 6:
                    runAutomatedTests();
                    break;
                case 7:
                    running = false;
                    System.out.println("👋 Merci d'avoir testé notre implémentation !");
                    break;
                default:
                    System.out.println("❌ Choix invalide ! Veuillez réessayer.");
            }

            if (running) {
                System.out.println("\nAppuyez sur Entrée pour continuer...");
                scanner.nextLine();
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n=== MENU DE DÉMONSTRATION ===");
        System.out.println("1. 🔄 Démonstration Pattern STATE");
        System.out.println("2. 🎨 Démonstration Pattern DECORATOR");
        System.out.println("3. 🔗 Démonstration INTÉGRÉE (State + Decorator)");
        System.out.println("4. ⚔️ Démonstration SYSTÈME DE COMBAT");
        System.out.println("5. 🎮 Démonstration JEU COMPLET");
        System.out.println("6. 🧪 Tests AUTOMATISÉS");
        System.out.println("7. 🚪 Quitter");
        System.out.print("Votre choix: ");
    }

    private static int getChoice(java.util.Scanner scanner) {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine(); // Clear invalid input
            return -1;
        }
    }

    private static void runStatePatternDemo() {
        System.out.println("\n🔄 === DÉMONSTRATION PATTERN STATE ===");
        StatePatternTest stateTest = new StatePatternTest();
        stateTest.runAllTests();
    }

    private static void runDecoratorPatternDemo() {
        System.out.println("\n🎨 === DÉMONSTRATION PATTERN DECORATOR ===");
        DecoratorPatternTest decoratorTest = new DecoratorPatternTest();
        decoratorTest.runAllTests();
    }

    private static void runIntegratedDemo() {
        System.out.println("\n🔗 === DÉMONSTRATION INTÉGRÉE ===");
        IntegratedPatternTest integratedTest = new IntegratedPatternTest();
        integratedTest.runAllTests();
    }

    private static void runCombatDemo() {
        System.out.println("\n⚔️ === DÉMONSTRATION SYSTÈME DE COMBAT ===");
        CombatSystemTest combatTest = new CombatSystemTest();
        combatTest.runAllTests();
    }

    private static void runCompleteGameDemo() {
        System.out.println("\n🎮 === DÉMONSTRATION JEU COMPLET ===");
        System.out.println("Lancement du jeu interactif...\n");
        GameManager game = new GameManager();
        game.startGame();
    }

    private static void runAutomatedTests() {
        System.out.println("\n🧪 === TESTS AUTOMATISÉS ===");
        AutomatedTestSuite testSuite = new AutomatedTestSuite();
        testSuite.runAllTests();
    }
}

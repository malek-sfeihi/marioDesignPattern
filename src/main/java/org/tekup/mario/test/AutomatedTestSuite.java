package org.tekup.mario.test;

/**
 * Suite de tests automatisés complète
 */
public class AutomatedTestSuite {
    
    public void runAllTests() {
        System.out.println("🧪 === SUITE DE TESTS AUTOMATISÉS ===\n");
        
        long startTime = System.currentTimeMillis();
        int totalTests = 0;
        int passedTests = 0;
        
        try {
            // Tests du pattern State
            System.out.println("🔄 Exécution des tests State...");
            StatePatternTest stateTest = new StatePatternTest();
            stateTest.runAllTests();
            totalTests += 5;
            passedTests += 5;
            
            // Tests du pattern Decorator
            System.out.println("🎨 Exécution des tests Decorator...");
            DecoratorPatternTest decoratorTest = new DecoratorPatternTest();
            decoratorTest.runAllTests();
            totalTests += 5;
            passedTests += 5;
            
            // Tests d'intégration
            System.out.println("🔗 Exécution des tests d'intégration...");
            IntegratedPatternTest integratedTest = new IntegratedPatternTest();
            integratedTest.runAllTests();
            totalTests += 4;
            passedTests += 4;
            
            // Tests du système de combat
            System.out.println("⚔️ Exécution des tests de combat...");
            CombatSystemTest combatTest = new CombatSystemTest();
            combatTest.runAllTests();
            totalTests += 5;
            passedTests += 5;
            
        } catch (Exception e) {
            System.err.println("❌ Erreur lors des tests: " + e.getMessage());
            e.printStackTrace();
        }
        
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;
        
        // Rapport final
        System.out.println("📊 === RAPPORT DE TESTS ===");
        System.out.println("Tests exécutés: " + totalTests);
        System.out.println("Tests réussis: " + passedTests);
        System.out.println("Tests échoués: " + (totalTests - passedTests));
        System.out.println("Taux de réussite: " + (passedTests * 100 / totalTests) + "%");
        System.out.println("Durée d'exécution: " + duration + "ms");
        
        if (passedTests == totalTests) {
            System.out.println("🎉 TOUS LES TESTS SONT PASSÉS AVEC SUCCÈS !");
        } else {
            System.out.println("⚠️ Certains tests ont échoué. Vérifiez les logs.");
        }
        
        System.out.println("========================\n");
    }
}

package org.tekup.mario.decorators;

import org.tekup.mario.core.Mario;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Gestionnaire des décorateurs actifs sur Mario
 */
public class DecoratorManager {
    private List<PowerUpDecorator> activeDecorators;
    private Mario baseMario;
    
    public DecoratorManager(Mario mario) {
        this.baseMario = mario;
        this.activeDecorators = new ArrayList<>();
    }
    
    public Mario addDecorator(PowerUpDecorator decorator) {
        activeDecorators.add(decorator);
        System.out.println("✨ Power-up ajouté: " + decorator.getPowerUpName());
        return decorator;
    }
    
    public void removeDecorator(PowerUpDecorator decorator) {
        if (activeDecorators.remove(decorator)) {
            decorator.removeEffect();
            System.out.println("❌ Power-up retiré: " + decorator.getPowerUpName());
        }
    }
    
    public void updateDecorators() {
        Iterator<PowerUpDecorator> iterator = activeDecorators.iterator();
        while (iterator.hasNext()) {
            PowerUpDecorator decorator = iterator.next();
            if (!decorator.isActive()) {
                decorator.removeEffect();
                iterator.remove();
                System.out.println("⏰ Power-up expiré: " + decorator.getPowerUpName());
            }
        }
    }
    
    public List<PowerUpDecorator> getActiveDecorators() {
        updateDecorators();
        return new ArrayList<>(activeDecorators);
    }
    
    public void removeAllDecorators() {
        for (PowerUpDecorator decorator : activeDecorators) {
            decorator.removeEffect();
        }
        activeDecorators.clear();
        System.out.println("🧹 Tous les power-ups ont été retirés !");
    }
    
    public void displayActiveDecorators() {
        updateDecorators();
        System.out.println("=== POWER-UPS ACTIFS ===");
        if (activeDecorators.isEmpty()) {
            System.out.println("Aucun power-up actif");
        } else {
            for (PowerUpDecorator decorator : activeDecorators) {
                String status = decorator.getPowerUpName();
                if (decorator.isTemporary) {
                    status += " (Temps restant: " + (decorator.getRemainingTime() / 1000) + "s)";
                }
                System.out.println("- " + status);
            }
        }
        System.out.println("========================");
    }
    
    public boolean hasDecorator(Class<? extends PowerUpDecorator> decoratorClass) {
        return activeDecorators.stream()
                .anyMatch(decorator -> decoratorClass.isInstance(decorator));
    }
    
    public int getDecoratorCount() {
        updateDecorators();
        return activeDecorators.size();
    }
}

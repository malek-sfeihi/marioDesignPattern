package org.tekup.mario.combat;

/**
 * Résultat d'une action de combat
 */
public class CombatResult {
    private boolean success;
    private String message;
    
    public CombatResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }
    
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    
    @Override
    public String toString() {
        return (success ? "✅ " : "❌ ") + message;
    }
}

package org.tekup.mario.states;


import org.tekup.mario.core.Mario;
import org.tekup.mario.core.PowerUp;
import org.tekup.mario.utils.Color;

/**
 * État FireMario - Lance des boules de feu
 */
public class FireMario implements MarioState {
    private Mario mario;
    
    public FireMario(Mario mario) {
        this.mario = mario;
        mario.setHealth(2);
        mario.setSpeed(1.2);
        mario.setJumpHeight(1.5);
        mario.setAttackPower(3);
        mario.setColor(Color.ORANGE);
        System.out.println("Transformation en Fire Mario ! Pouvoir du feu activé !");
    }
    
    @Override
    public void move(int dx, int dy) {
        mario.getPosition().move((int)(dx * mario.getSpeed()), dy);
        mario.setEnergy(mario.getEnergy() - 1);
        System.out.println("Fire Mario se déplace avec des flammes de " + (int)(dx * mario.getSpeed()) + ", " + dy);
    }
    
    @Override
    public void jump() {
        if (mario.getEnergy() >= 4) {
            mario.setEnergy(mario.getEnergy() - 4);
            System.out.println("Fire Mario fait un saut enflammé (hauteur: " + mario.getJumpHeight() + ")");
        } else {
            System.out.println("Fire Mario n'a pas assez d'énergie pour sauter !");
        }
    }
    
    @Override
    public void attack() {
        if (mario.getEnergy() >= 8) {
            mario.setEnergy(mario.getEnergy() - 8);
            System.out.println("Fire Mario lance une boule de feu ! (puissance: " + mario.getAttackPower() + ")");
            System.out.println("🔥 BOULE DE FEU lancée ! Dégâts à distance !");
        } else {
            System.out.println("Fire Mario n'a pas assez d'énergie pour lancer une boule de feu !");
        }
    }
    
    @Override
    public void takeDamage(int damage) {
        mario.setHealth(mario.getHealth() - damage);
        System.out.println("Fire Mario subit " + damage + " dégâts ! PV restants: " + mario.getHealth());
        if (mario.getHealth() <= 1) {
            System.out.println("Fire Mario redevient Small Mario !");
            mario.setState(new SmallMario(mario));
        }
    }
    
    @Override
    public void collectPowerUp(PowerUp powerUp) {
        System.out.println("Fire Mario ramasse : " + powerUp.getName());
        switch (powerUp) {
            case SUPER_MUSHROOM:
                mario.addScore(100);
                System.out.println("Fire Mario gagne des points bonus !");
                break;
            case FIRE_FLOWER:
                mario.addScore(200);
                mario.setEnergy(100); // Recharge complète
                System.out.println("Fire Mario recharge son énergie de feu !");
                break;
            case ICE_FLOWER:
                mario.setState(new IceMario(mario));
                mario.addScore(200);
                break;
            case STAR:
                mario.setState(new InvincibleMario(mario, this));
                mario.addScore(300);
                break;
            default:
                System.out.println("Ce power-up ne peut pas être utilisé dans cet état !");
        }
    }
    
    @Override
    public String getStateName() {
        return "Fire Mario";
    }
}

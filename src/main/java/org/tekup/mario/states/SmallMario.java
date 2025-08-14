package org.tekup.mario.states;


import org.tekup.mario.core.Mario;
import org.tekup.mario.core.PowerUp;
import org.tekup.mario.utils.Color;

/**
 * État SmallMario - État de base, vulnérable
 */
public class SmallMario implements MarioState {
    private Mario mario;
    
    public SmallMario(Mario mario) {
        this.mario = mario;
        mario.setHealth(1);
        mario.setSpeed(1.0);
        mario.setJumpHeight(1.0);
        mario.setAttackPower(1);
        mario.setColor(Color.RED);
    }
    
    @Override
    public void move(int dx, int dy) {
        mario.getPosition().move((int)(dx * mario.getSpeed()), dy);
        mario.setEnergy(mario.getEnergy() - 1);
        System.out.println("Small Mario se déplace lentement de " + dx + ", " + dy);
    }
    
    @Override
    public void jump() {
        if (mario.getEnergy() >= 5) {
            mario.setEnergy(mario.getEnergy() - 5);
            System.out.println("Small Mario fait un petit saut (hauteur: " + mario.getJumpHeight() + ")");
        } else {
            System.out.println("Small Mario n'a pas assez d'énergie pour sauter !");
        }
    }
    
    @Override
    public void attack() {
        if (mario.getEnergy() >= 3) {
            mario.setEnergy(mario.getEnergy() - 3);
            System.out.println("Small Mario donne un coup de poing faible (puissance: " + mario.getAttackPower() + ")");
        } else {
            System.out.println("Small Mario n'a pas assez d'énergie pour attaquer !");
        }
    }
    
    @Override
    public void takeDamage(int damage) {
        mario.setHealth(mario.getHealth() - damage);
        System.out.println("Small Mario subit " + damage + " dégâts ! PV restants: " + mario.getHealth());
        if (mario.getHealth() <= 0) {
            System.out.println("GAME OVER ! Small Mario est vaincu !");
        }
    }
    
    @Override
    public void collectPowerUp(PowerUp powerUp) {
        System.out.println("Small Mario ramasse : " + powerUp.getName());
        switch (powerUp) {
            case SUPER_MUSHROOM:
                mario.setState(new SuperMario(mario));
                mario.addScore(100);
                break;
            case FIRE_FLOWER:
                mario.setState(new FireMario(mario));
                mario.addScore(200);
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
        return "Small Mario";
    }
}

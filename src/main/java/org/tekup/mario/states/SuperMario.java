package org.tekup.mario.states;

import org.tekup.mario.core.Mario;
import org.tekup.mario.core.PowerUp;
import org.tekup.mario.utils.Color;

/**
 * État SuperMario - Taille doublée, résiste à un coup
 */
public class SuperMario implements MarioState {
    private Mario mario;
    
    public SuperMario(Mario mario) {
        this.mario = mario;
        mario.setHealth(2);
        mario.setSpeed(1.2);
        mario.setJumpHeight(1.5);
        mario.setAttackPower(2);
        mario.setColor(Color.RED);
        System.out.println("Transformation en Super Mario ! Taille doublée !");
    }
    
    @Override
    public void move(int dx, int dy) {
        mario.getPosition().move((int)(dx * mario.getSpeed()), dy);
        mario.setEnergy(mario.getEnergy() - 1);
        System.out.println("Super Mario se déplace rapidement de " + (int)(dx * mario.getSpeed()) + ", " + dy);
    }
    
    @Override
    public void jump() {
        if (mario.getEnergy() >= 4) {
            mario.setEnergy(mario.getEnergy() - 4);
            System.out.println("Super Mario fait un grand saut (hauteur: " + mario.getJumpHeight() + ")");
        } else {
            System.out.println("Super Mario n'a pas assez d'énergie pour sauter !");
        }
    }
    
    @Override
    public void attack() {
        if (mario.getEnergy() >= 3) {
            mario.setEnergy(mario.getEnergy() - 3);
            System.out.println("Super Mario donne un coup de poing puissant (puissance: " + mario.getAttackPower() + ")");
        } else {
            System.out.println("Super Mario n'a pas assez d'énergie pour attaquer !");
        }
    }
    
    @Override
    public void takeDamage(int damage) {
        mario.setHealth(mario.getHealth() - damage);
        System.out.println("Super Mario subit " + damage + " dégâts ! PV restants: " + mario.getHealth());
        if (mario.getHealth() <= 1) {
            System.out.println("Super Mario redevient Small Mario !");
            mario.setState(new SmallMario(mario));
        }
    }
    
    @Override
    public void collectPowerUp(PowerUp powerUp) {
        System.out.println("Super Mario ramasse : " + powerUp.getName());
        switch (powerUp) {
            case SUPER_MUSHROOM:
                mario.addScore(100);
                System.out.println("Super Mario gagne des points bonus !");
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
        return "Super Mario";
    }
}

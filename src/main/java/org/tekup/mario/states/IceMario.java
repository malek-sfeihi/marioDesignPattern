package org.tekup.mario.states;


import org.tekup.mario.core.Mario;
import org.tekup.mario.core.PowerUp;
import org.tekup.mario.utils.Color;

/**
 * État IceMario - Lance des boules de glace
 */
public class IceMario implements MarioState {
    private Mario mario;
    
    public IceMario(Mario mario) {
        this.mario = mario;
        mario.setHealth(2);
        mario.setSpeed(1.1);
        mario.setJumpHeight(1.6);
        mario.setAttackPower(3);
        mario.setColor(Color.BLUE);
        System.out.println("Transformation en Ice Mario ! Pouvoir de la glace activé !");
    }
    
    @Override
    public void move(int dx, int dy) {
        mario.getPosition().move((int)(dx * mario.getSpeed()), dy);
        mario.setEnergy(mario.getEnergy() - 1);
        System.out.println("Ice Mario glisse sur la glace de " + (int)(dx * mario.getSpeed()) + ", " + dy);
    }
    
    @Override
    public void jump() {
        if (mario.getEnergy() >= 4) {
            mario.setEnergy(mario.getEnergy() - 4);
            System.out.println("Ice Mario fait un saut glacé (hauteur: " + mario.getJumpHeight() + ")");
        } else {
            System.out.println("Ice Mario n'a pas assez d'énergie pour sauter !");
        }
    }
    
    @Override
    public void attack() {
        if (mario.getEnergy() >= 8) {
            mario.setEnergy(mario.getEnergy() - 8);
            System.out.println("Ice Mario lance une boule de glace ! (puissance: " + mario.getAttackPower() + ")");
            System.out.println("❄️ BOULE DE GLACE lancée ! L'ennemi est gelé !");
        } else {
            System.out.println("Ice Mario n'a pas assez d'énergie pour lancer une boule de glace !");
        }
    }
    
    @Override
    public void takeDamage(int damage) {
        mario.setHealth(mario.getHealth() - damage);
        System.out.println("Ice Mario subit " + damage + " dégâts ! PV restants: " + mario.getHealth());
        if (mario.getHealth() <= 1) {
            System.out.println("Ice Mario redevient Small Mario !");
            mario.setState(new SmallMario(mario));
        }
    }
    
    @Override
    public void collectPowerUp(PowerUp powerUp) {
        System.out.println("Ice Mario ramasse : " + powerUp.getName());
        switch (powerUp) {
            case SUPER_MUSHROOM:
                mario.addScore(100);
                System.out.println("Ice Mario gagne des points bonus !");
                break;
            case FIRE_FLOWER:
                mario.setState(new FireMario(mario));
                mario.addScore(200);
                break;
            case ICE_FLOWER:
                mario.addScore(200);
                mario.setEnergy(100); // Recharge complète
                System.out.println("Ice Mario recharge son énergie de glace !");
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
        return "Ice Mario";
    }
}

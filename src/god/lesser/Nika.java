package god.lesser;

import extras.cheif.Location;
import extras.cheif.God;
import extras.intface.Charm;
import extras.cheif.Domain;
import god.higher.Zevs;

public class Nika extends LesserGod implements Charm {

    public Nika(String name, int strength, int health, int wisdom, int speed, int beauty, int godEnergy) {
        super(name, strength, health, wisdom, speed, beauty, godEnergy, Domain.STRENGHT, Domain.SPEED, Domain.VICTORY);
    }

    public void enchant(God target) {
        double change = Math.random();
        double chanceCharm = Math.random();
        int delta = 0;
        if (target instanceof Zevs) {
            chanceCharm = 1;
        }
        if ((target.getLocation() == getLocation()) & ((target.getLocation() == Location.OLYMP) | (target.getLocation() == Location.GOLDENHALLS))) {
            if ((target.getLocation() == Location.OLYMP) && (getLocation() == Location.OLYMP)) {
                if (chanceCharm >= 0.5) {
                    delta = (int) ((getStrength() * target.getStrength()) * (change / 100));

                }
            } else if (((target.getLocation() == Location.GOLDENHALLS) && (getLocation() == Location.GOLDENHALLS))) {
                if (chanceCharm >= 0.25) {
                    delta = (int) ((getStrength() * target.getStrength()) * (change / 80));
                }
            }
            if (delta == 0) {
                System.out.println(getName() + " промахивается чарами на " + target.getName() + ".");
            } else {
                target.changeStrength(delta);
                System.out.println(getName() + " окрыляет " + target.getName() + ", наполняя ощущением победы, силой и стремительной решимостью: повышает силу " + target.getName() + " на " + delta + ".");
            }
        } else {
            System.out.println(getName() + " не может заворжить " + target.getName() + ", так как " + target.getName() + " не в той же локации.");
        }
    }

    public void act() {
        double impact = 1;
        double strength = Math.random();
        double health = Math.random();
        double wisdom = Math.random();
        double speed = Math.random();
        double beauty = Math.random();
        double godEnergy = Math.random();
        changeRandomStrength(strength);
        changeRandomHealth(health);
        changeRandomWisdom(wisdom);
        changeRandomSpeed(speed);
        changeRandomBeauty(beauty);
        changeRandomGodEnergy(godEnergy);
        if (getLocation() == Location.EARTH) {
            impact = 2;
        }
        if (getLocation() == Location.GOLDENHALLS) {
            impact = 0;
        }
        int all = (int) (impact * (3 * strength * getStrength() + health * getHealth() + 2 * wisdom * getWisdom() + 3 * speed * getSpeed() + beauty * getBeauty() + 3 * godEnergy * getGodEnergy()));
        if (all == 0) {
            System.out.println(getName() + " находится в Золотых Чертогах и не может оказывать влияния на людей.");
        } else if (all < 150) {
            System.out.println(getName() + " не оказывает влияния на людей.");
        } else if (all < 300) {
            System.out.println(getName() + ", немного повышая силу и скорость людей, направляет их к победе. ");
        } else if (all < 450) {
            System.out.println(getName() + ", повышая силу и скорость людей, направляет их к победе.");
        } else {
            System.out.println(getName() + ", сильно повышая силу и скорость людей, направляет их к победе. ");
        }
    }
}

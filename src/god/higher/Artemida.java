package god.higher;

import extras.cheif.Location;
import extras.cheif.God;
import extras.intface.Charm;
import extras.cheif.Domain;

public class Artemida extends HigherGod implements Charm {
    public Artemida(String name, int strength, int health, int wisdom, int speed, int beauty, int godEnergy) {
        super(name, strength, health, wisdom, speed, beauty, godEnergy, Domain.HUNTING, Domain.MOON);
    }

    public void enchant(God target) {
        double change = Math.random();
        double chanceCharm = Math.random();
        int delta = 0;
        if ((target instanceof Zevs) || (target instanceof Gefest)) {
            chanceCharm = 1;
        }
        if ((target.getLocation() == getLocation()) & ((target.getLocation() == Location.OLYMP) | (target.getLocation() == Location.GOLDENHALLS))) {
            if ((target.getLocation() == Location.OLYMP) && (getLocation() == Location.OLYMP)) {
                if (chanceCharm >= 0.5) {
                    delta = (int) ((getGodEnergy() * target.getGodEnergy()) * (change / 100));
                }
            } else if (((target.getLocation() == Location.GOLDENHALLS) && (getLocation() == Location.GOLDENHALLS))) {
                if (chanceCharm >= 0.25) {
                    delta = (int) ((getGodEnergy() * target.getGodEnergy()) * (change / 80));
                }
            }
            if (delta == 0) {
                System.out.println(getName() + " промахивается чарами на " + target.getName() + ".");
            } else {
                target.changeGodEnergy(delta);
                System.out.println(getName() + " завораживает " + target.getName() + " холодным лунным светом и точностью в охоте: повышает божественную энергию " + target.getName() + " на " + delta + ".");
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
        int all = (int) (impact * (3 * strength * getStrength() + 3 * health * getHealth() + 2 * wisdom * getWisdom() + 3 * speed * getSpeed() + 2 * beauty * getBeauty() + godEnergy * getGodEnergy()));
        if (all == 0) {
            System.out.println(getName() + " находится в Золотых Чертогах и не может оказывать влияния на людей.");
        } else if (all < 150) {
            System.out.println(getName() + " не оказывает влияния на людей.");
        } else if (all < 300) {
            System.out.println(getName() + ", используя тусклый лунный свет, решает итог охоты: люди добыли мало дичи.");
        } else if (all < 450) {
            System.out.println(getName() + ", используя лунный свет, решает итог охоты: люди добыли срднеее количество дичи.");
        } else {
            System.out.println(getName() + ", используя яркий лунный свет, решает итог охоты: люди добыли много дичи.");
        }
    }
}

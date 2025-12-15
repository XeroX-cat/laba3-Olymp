package god.lesser;

import extras.cheif.Location;
import extras.cheif.God;
import extras.intface.Charm;
import extras.cheif.Domain;
import god.higher.Zevs;

public class Airena extends LesserGod implements Charm {
    public Airena(String name, int strength, int health, int wisdom, int speed, int beauty, int godEnergy) {
        super(name, strength, health, wisdom, speed, beauty, godEnergy, Domain.WORLD);
    }

    public void enchant(God target) {
        double change = Math.random();
        double chanceCharm = Math.random();
        int delta = 0;
        if ((target instanceof Zevs) || (target instanceof Ora)) {
            chanceCharm = 1;
        }
        if ((target.getLocation() == getLocation()) & ((target.getLocation() == Location.OLYMP) | (target.getLocation() == Location.GOLDENHALLS))) {
            if ((target.getLocation() == Location.OLYMP) && (getLocation() == Location.OLYMP)) {
                if (chanceCharm >= 0.5) {
                    delta = (int) ((getWisdom() * target.getWisdom()) * (change / 100));
                }
            } else if (((target.getLocation() == Location.GOLDENHALLS) && (getLocation() == Location.GOLDENHALLS))) {
                if (chanceCharm >= 0.25) {
                    delta = (int) ((getWisdom() * target.getWisdom()) * (change / 80));
                }
            }
            if (delta == 0) {
                System.out.println(getName() + " промахивается чарами на " + target.getName() + ".");
            } else {
                target.changeWisdom(delta);
                System.out.println(getName() + " умиротворяет " + target.getName() + ", наполняя сердце миром и внутренней гармонией: повышает мудрость " + target.getName() + " на " + delta + ".");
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
        if (getLocation() == Location.GOLDENHALLS) {
            impact = 0;
        }
        int all = (int) (impact * (strength * getStrength() + 2 * health * getHealth() + 3 * wisdom * getWisdom() + speed * getSpeed() + 3 * beauty * getBeauty() + 3 * godEnergy * getGodEnergy()));
        if (all == 0) {
            System.out.println(getName() + " находится в Золотых Чертогах и не может оказывать влияния на людей.");
        } else if (all < 150) {
            System.out.println(getName() + " не оказывает влияния на людей.");
        } else if (all < 300) {
            System.out.println(getName() + " умиротворяет людские споры.");
        } else if (all < 450) {
            System.out.println(getName() + " умиротворяет людские распри.");
        } else {
            System.out.println(getName() + " умиротворяет людские смуты.");
        }
    }
}

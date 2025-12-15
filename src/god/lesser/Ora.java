package god.lesser;

import extras.cheif.Location;
import extras.cheif.God;
import extras.intface.Charm;
import extras.cheif.Domain;
import god.higher.Zevs;
import extras.hidden.Clouds;

public class Ora extends LesserGod implements Charm {
    private String text;

    public Ora(String name, int strength, int health, int wisdom, int speed, int beauty, int godEnergy) {
        super(name, strength, health, wisdom, speed, beauty, godEnergy, Domain.ORDER);
    }

    public void manageGate(Clouds gate, Location location, God god) {
        gate.open();
        System.out.println(getName() + " открывает облака для движения " + god.getName() + text);
        switch (location) {
            case OLYMP:
                text = " вверх, к Олимпу.";
                break;
            case EARTH:
                text = " вниз, к Олимпу.";
                break;
        }
        gate.close();
        System.out.println(getName() + " закрывает облака.");
    }

    public void enchant(God target) {
        double change = Math.random();
        double chanceCharm = Math.random();
        int delta = 0;
        if ((target instanceof Zevs) || (target instanceof Airena)) {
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
                System.out.println(getName() + " воздействует на " + target.getName() + " внушая ему уважение к порядку: повышает божественную энергию " + target.getName() + " на " + delta + ".");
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
        int all = (int) (impact * (strength * getStrength() + health * getHealth() + 3 * wisdom * getWisdom() + 3 * speed * getSpeed() + 2 * beauty * getBeauty() + 3 * godEnergy * getGodEnergy()));
        if (all == 0) {
            System.out.println(getName() + " находится в Золотых Чертогах и не может оказывать влияния на людей.");
        } else if (all < 150) {
            System.out.println(getName() + " не оказывает влияния на людей.");
        } else if (all < 300) {
            System.out.println(getName() + " худо-бедно поддерживает порядок и ведает небесными вратами Олимпа. ");
        } else if (all < 450) {
            System.out.println(getName() + " поддерживает порядок и ведает небесными вратами Олимпа.");
        } else {
            System.out.println(getName() + " строго поддерживает порядок и ведает небесными вратами Олимпа. ");
        }
    }
}

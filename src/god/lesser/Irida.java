package god.lesser;

import exception.InvalidNikaActionException;
import exception.LocationSimilarityException;
import exception.NoErrandException;
import exception.UnableLeaveOlympusException;
import extras.cheif.*;
import extras.intface.Charm;
import god.higher.Gera;

public class Irida extends LesserGod implements Charm {
    private Errand errand;
    private Olymp olymp;

    public Irida(String name, int strength, int health, int wisdom, int speed, int beauty, int godEnergy, Olymp olymp) {
        super(name, strength, health, wisdom, speed, beauty, godEnergy, Domain.RAINBOW);
        this.olymp = olymp;
        olymp.setInitialLocation(this, Location.GOLDENHALLS);
    }

    public void move(Location location, Olymp olymp) throws UnableLeaveOlympusException, LocationSimilarityException, InvalidNikaActionException, NoErrandException {
        olymp.moveGod(this, location);
    }

    public void receiveErrand(Errand errand) {
        this.errand = errand;
        System.out.println(getName() + " получает поручение: " + errand);
    }

    public Errand getCurrentErrand() {
        return errand;
    }

    public void completeErrand() {
        this.errand = null;
    }

    public void enchant(God target) {
        double change = Math.random();
        double chanceCharm = Math.random();
        int delta = 0;
        if (target instanceof Gera) {
            chanceCharm = 1;
        }
        if ((target.getLocation() == getLocation()) & ((target.getLocation() == Location.OLYMP) | (target.getLocation() == Location.GOLDENHALLS))) {
            if ((target.getLocation() == Location.OLYMP) && (getLocation() == Location.OLYMP)) {
                if (chanceCharm >= 0.5) {
                    delta = (int) ((getSpeed() * target.getSpeed()) * (change / 100));

                }
            } else if (((target.getLocation() == Location.GOLDENHALLS) && (getLocation() == Location.GOLDENHALLS))) {
                if (chanceCharm >= 0.25) {
                    delta = (int) ((getSpeed() * target.getSpeed()) * (change / 80));
                }
            }
            if (delta == 0) {
                System.out.println(getName() + " промахивается чарами на " + target.getName() + ".");
            } else {
                target.changeSpeed(delta);
                System.out.println(getName() + " очаровывает " + target.getName() + " мягкими переливами света и радужным сиянием, создавая чувство лёгкости и доверия: повышает скорость " + target.getName() + " на " + delta + ".");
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
        int all = (int) (impact * (strength * getStrength() + health * getHealth() + 3 * wisdom * getWisdom() + 3 * speed * getSpeed() + 3 * beauty * getBeauty() + 2 * godEnergy * getGodEnergy()));
        if (all == 0) {
            System.out.println(getName() + " находится в Золотых Чертогах и не может оказывать влияния на людей.");
        } else if (all < 150) {
            System.out.println(getName() + " не оказывает влияния на людей.");
        } else if (all < 300) {
            System.out.println(getName() + " парит по небу, доставляя вести богов с опозданием и оставляя за собой бледную радугу, принося немного радости людям.");
        } else if (all < 450) {
            System.out.println(getName() + " пролетает по небу, доставляя вести богов в срок и оставляя за собой радугу, принося радость людям.");
        } else {
            System.out.println(getName() + " стремительно пролетает по небу, доставляя вести богов раньше срока и оставляя за собой яркую радугу, принося много радости людям.");
        }
    }
}
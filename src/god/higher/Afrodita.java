package god.higher;

import extras.cheif.Location;
import extras.cheif.God;
import extras.intface.Charm;
import extras.cheif.Domain;

public class Afrodita extends HigherGod implements Charm {
    public Afrodita(String name, int strength, int health, int wisdom, int speed, int beauty, int godEnergy) {
        super(name, strength, health, wisdom, speed, beauty, godEnergy, Domain.LOVE, Domain.BEAUTY, Domain.FERTILITY);
    }

    public void enchant(God target) {
        double change = Math.random();
        double chanceCharm = Math.random();
        int delta = 0;
        if (target instanceof Gefest) {
            chanceCharm = 1;
        }
        if ((target.getLocation() == getLocation()) & ((target.getLocation() == Location.OLYMP) | (target.getLocation() == Location.GOLDENHALLS))) {
            if ((target.getLocation() == Location.OLYMP) && (getLocation() == Location.OLYMP)) {
                if (chanceCharm >= 0.5) {
                    delta = (int) ((getBeauty() * target.getBeauty()) * (change / 100));
                }
            } else if (((target.getLocation() == Location.GOLDENHALLS) && (getLocation() == Location.GOLDENHALLS))) {
                if (chanceCharm >= 0.25) {
                    delta = (int) ((getBeauty() * target.getBeauty()) * (change / 80));
                }
            }
            if (delta == 0) {
                System.out.println(getName() + " промахивается чарами на " + target.getName() + ".");
            } else {
                target.changeBeauty(delta);
                System.out.println(getName() + " окутывает " + target.getName() + " чарами любви и красоты, пробуждая влечение: повышает красоту " + target.getName() + " на " + delta + ".");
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
        int all = (int) (impact * (strength * getStrength() + health * getHealth() + 3 * wisdom * getWisdom() + 2 * speed * getSpeed() + 3 * beauty * getBeauty() + 3 * godEnergy * getGodEnergy()));
        if (all == 0) {
            System.out.println(getName() + " находится в Золотых Чертогах и не может оказывать влияния на людей.");
        } else if (all < 150) {
            System.out.println(getName() + " не оказывает влияния на людей." + all);
        } else if (all < 300) {
            System.out.println(getName() + " дарует любовь и красоту людям и приносит плодородие их земле: небольшое количество люди стало иделами красоты, земля принесёт небольшой урожай.");
        } else if (all < 450) {
            System.out.println(getName() + " дарует любовь и красоту людям и приносит плодородие их земле: половина людей стала иделами красоты, земля принесёт средний урожай.");
        } else {
            System.out.println(getName() + " дарует любовь и красоту людям и приносит плодородие их земле: все люди стали идеалами красоты, земля принесёт большой урожай.");
        }
    }
}

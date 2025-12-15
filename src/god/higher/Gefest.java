package god.higher;

import extras.cheif.Domain;
import extras.cheif.Location;

public class Gefest extends HigherGod {
    public Gefest(String name, int strength, int health, int wisdom, int speed, int beauty, int godEnergy) {
        super(name, strength, health, wisdom, speed, beauty, godEnergy, Domain.FIRE);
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
        int all = (int) (impact * (3 * strength * getStrength() + 3 * health * getHealth() + 3 * wisdom * getWisdom() + speed * getSpeed() + beauty * getBeauty() + 2 * godEnergy * getGodEnergy()));
        if (all == 0) {
            System.out.println(getName() + " находится в Золотых Чертогах и не может оказывать влияния на людей.");
        } else if (all < 150) {
            System.out.println(getName() + " не оказывает влияния на людей.");
        } else if (all < 300) {
            System.out.println(getName() + " управляет пламенем, покровительствует кузнечному делу: пламя едва теплится в каждом людском доме, кузнечное дело увядает.");
        } else if (all < 450) {
            System.out.println(getName() + " управляет пламенем, покровительствует кузнечному делу: пламя горит в каждом людском доме, кузнечное дело идёт своим чередом.");
        } else {
            System.out.println(getName() + " управляет пламенем, покровительствует кузнечному делу: пламя неустанно греет каждый людской дом, кузнечное дело процветает.");
        }
    }
}

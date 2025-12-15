package god.higher;

import extras.cheif.Domain;
import extras.cheif.Location;

public class Apollon extends HigherGod {
    public Apollon(String name, int strength, int health, int wisdom, int speed, int beauty, int godEnergy) {
        super(name, strength, health, wisdom, speed, beauty, godEnergy, Domain.ART, Domain.LIGHT, Domain.HEALING);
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
        int all = (int) (impact * (2 * strength * getStrength() + health * getHealth() + 3 * wisdom * getWisdom() + 2 * speed * getSpeed() + 3 * beauty * getBeauty() + 3 * godEnergy * getGodEnergy()));
        if (all == 0) {
            System.out.println(getName() + " находится в Золотых Чертогах и не может оказывать влияния на людей.");
        } else if (all < 150) {
            System.out.println(getName() + " не оказывает влияния на людей.");
        } else if (all < 300) {
            System.out.println(getName() + " тускло освещает пути людей, лечит их от болезней, не угрожающих жизни, и раскрывает красоту искусства.");
        } else if (all < 450) {
            System.out.println(getName() + " освещает пути людей, лечит их от болезней средней тяжести и вдохновляет творить искусство.");
        } else {
            System.out.println(getName() + " ярко освещает пути людей, лечит их от всех, даже смертельных болезней и дарует внутренний свет, из которого рождается искусство. ");
        }
    }
}

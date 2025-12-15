package god.higher;

import exception.*;
import extras.cheif.Domain;
import extras.cheif.Location;
import extras.cheif.Olymp;
import extras.hidden.Throne;
import god.lesser.Nika;

public class Zevs extends HigherGod {
    private Nika nika;

    public Zevs(String name, int strength, int health, int wisdom, int speed, int beauty, int godEnergy, Nika nika) {
        super(name, strength, health, wisdom, speed, beauty, godEnergy, Domain.SKY, Domain.THUNDER, Domain.LIGHTNING);
        this.nika = nika;
    }

    public Nika getNika() {
        return nika;
    }

    public void move(Location location, Olymp olymp) throws UnableLeaveOlympusException, LocationSimilarityException, InvalidNikaActionException, NoErrandException {
        olymp.moveGod(this, location);
        nika.move(location, olymp);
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
        int all = (int) (impact * (3 * strength * getStrength() + 3 * health * getHealth() + 2 * wisdom * getWisdom() + 2 * speed * getSpeed() + beauty * getBeauty() + 3 * godEnergy * getGodEnergy()));
        if (all == 0) {
            System.out.println(getName() + " находится в Золотых Чертогах и не может оказывать влияния на людей.");
        } else if (all < 150) {
            System.out.println(getName() + " не оказывает влияния на людей.");
        } else if (all < 300) {
            System.out.println(getName() + " управляет круговоротом воды в природе.");
        } else if (all < 450) {
            System.out.println(getName() + " повелевает небом.");
        } else {
            System.out.println(getName() + " повелевает небом и электричеством, управляя громом и молниями.");
        }
    }

    public void sitOn(Throne throne) throws EmploymentThroneException {
        throne.sit(this);
    }

    public void leaveThrone(Throne throne) throws FreedomThroneException {
        throne.stand(this);
    }
}

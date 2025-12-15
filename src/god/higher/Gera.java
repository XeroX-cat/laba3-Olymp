package god.higher;

import exception.EmploymentThroneException;
import exception.FreedomThroneException;
import extras.cheif.Errand;
import extras.cheif.Location;
import extras.cheif.God;
import extras.intface.Charm;
import extras.cheif.Domain;
import god.lesser.Irida;
import extras.hidden.Throne;

public class Gera extends HigherGod implements Charm {
    public Gera(String name, int strength, int health, int wisdom, int speed, int beauty, int godEnergy) {
        super(name, strength, health, wisdom, speed, beauty, godEnergy, Domain.MARRIAGE, Domain.FAMILY);
    }

    public void giveErrandIrida(Irida irida, String description, Location location) {
        Errand errand = new Errand(description, location);
        irida.receiveErrand(errand);
        System.out.println(getName() + " поручает Ириде: " + errand);
    }

    public void enchant(God target) {
        double change = Math.random();
        double chanceCharm = Math.random();
        int delta = 0;
        if ((target instanceof Zevs) || (target instanceof Apollon) || (target instanceof Irida)) {
            chanceCharm = 1;
        }
        if ((target.getLocation() == getLocation()) & ((target.getLocation() == Location.OLYMP) | (target.getLocation() == Location.GOLDENHALLS))) {
            if ((target.getLocation() == Location.OLYMP) && (getLocation() == Location.OLYMP)) {
                if (chanceCharm >= 0.5) {
                    delta = (int) ((getHealth() * target.getHealth()) * (change / 100));
                }
            } else if (((target.getLocation() == Location.GOLDENHALLS) && (getLocation() == Location.GOLDENHALLS))) {
                if (chanceCharm >= 0.25) {
                    delta = (int) ((getHealth() * target.getHealth()) * (change / 80));
                }
            }
            if (delta == 0) {
                System.out.println(getName() + " промахивается чарами на " + target.getName() + ".");
            } else {
                target.changeHealth(delta);
                System.out.println(getName() + " воздействует на " + target.getName() + ", пробуждая уважение к браку и стремление к верности: повышает здоровье " + target.getName() + " на " + delta + ".");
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
        int all = (int) (impact * (strength * getStrength() + 3 * health * getHealth() + 3 * wisdom * getWisdom() + speed * getSpeed() + 2 * beauty * getBeauty() + 3 * godEnergy * getGodEnergy()));
        if (all == 0) {
            System.out.println(getName() + " находится в Золотых Чертогах и не может оказывать влияния на людей.");
        } else if (all < 150) {
            System.out.println(getName() + " не оказывает влияния на людей.");
        } else if (all < 300) {
            System.out.println(getName() + " благословляет союз любящих и оберегает семейный покой: браки непрочны, детей рождается мало.");
        } else if (all < 450) {
            System.out.println(getName() + " благословляет союз любящих и оберегает семейный покой: браки средние, детей рождается немного.");
        } else {
            System.out.println(getName() + " благословляет союз любящих и оберегает семейный покой: браки крепки, детей рождается много.");
        }
    }

    public void sitOn(Throne throne) throws EmploymentThroneException {
        throne.sit(this);
    }

    public void leaveThrone(Throne throne) throws FreedomThroneException {
        throne.stand(this);
    }
}

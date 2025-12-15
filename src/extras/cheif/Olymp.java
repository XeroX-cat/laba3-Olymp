package extras.cheif;

import exception.*;
import god.higher.Zevs;
import god.lesser.*;
import extras.hidden.Clouds;

import java.util.*;

public class Olymp {
    private List<God> godsinOlymp = new ArrayList<>();
    private final Clouds gate = new Clouds();
    private Ora ora;
    private Nika nika;
    private Zevs zevs;

    public Olymp(Ora ora) {
        this.ora = ora;
    }

    public void attachNika(Zevs zevs, Nika nika) {
        this.zevs = zevs;
        this.nika = nika;
    }

    public void moveGod(God god, Location location) throws UnableLeaveOlympusException, LocationSimilarityException, InvalidNikaActionException, NoErrandException {
        Location begin = god.getLocation();
        Location zevsLoc = zevs.getLocation();
        if ((god instanceof LesserGod) & (location == Location.EARTH) & (!(god instanceof Nika)) & (!(god instanceof Irida))) {
            throw new UnableLeaveOlympusException(god.getName());
        } else if (god instanceof Nika) {
            if (god.getLocation() == zevs.getLocation()) {
                throw new InvalidNikaActionException(god.getName());
            } else if (!(god.getLocation() == zevs.getLocation())) {
                god.setLocation(zevsLoc);
            }
        } else if (god instanceof Irida) {
            Irida irida = (Irida) god;
            Errand errand = irida.getCurrentErrand();
            if (errand == null) {
                throw new NoErrandException(irida.getName() + " без поручения Геры.");
            }
            if (errand.location() != location) {
                throw new NoErrandException(irida.getName() + " отправилась по поручению Геры не туда.");
            }
        } else if (begin == location) {
            throw new LocationSimilarityException(god.getName());
        } else if ((begin == Location.EARTH) & (location == Location.OLYMP) || ((begin == Location.OLYMP) & (location == Location.EARTH))) {
            if (god instanceof Zevs) {
                System.out.println(god.getName() + " начинает движение, " + nika.getName() + " двигается вместе с ним.");
            }
            System.out.println("Олимп просит Ору открыть облака для " + god.getName() + ".");
            ora.manageGate(gate, location, god);
        } else {
            System.out.println(god.getName() + " не планирует перемещаться на Землю.");
        }
        switch (location) {
            case OLYMP:
                come(god);
                god.setLocation(Location.OLYMP);
                break;
            case EARTH:
                if (begin == Location.GOLDENHALLS) {
                    throw new InvalidGodActionException(god.getName());
                } else {
                    leave(god);
                    god.setLocation(Location.EARTH);
                }
                break;
            case GOLDENHALLS:
                if (begin == Location.EARTH) {
                    throw new InvalidGodActionException(god.getName());
                } else {
                    redeployment(god);
                    god.setLocation(Location.GOLDENHALLS);
                }
                break;
        }
    }

    public void come(God god) {
        if (god.getLocation() == Location.EARTH) {
            godsinOlymp.add(god);
            System.out.println(god.getName() + " пришёл (пришла) на Олимп.");
        } else {
            System.out.println(god.getName() + " вернулся из Чертогов на Олимп.");
        }
    }

    public void leave(God god) {
        godsinOlymp.remove(god);
        System.out.println(god.getName() + " ушёл (ушла) с Олимпа.");
    }

    public void redeployment(God god) {
        System.out.println(god.getName() + " перемещается из Олимпа в Золотые Чертоги.");
    }

    public void newGod(God god) {
        godsinOlymp.add(god);
    }

    public List<God> getGodsinOlymp() {
        return godsinOlymp;
    }

    public Ora getOra() {
        return ora;
    }

    public Clouds getGate() {
        return gate;
    }

    public void setInitialLocation(God god, Location location) {
        god.setLocation(location);
    }
}

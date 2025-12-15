package god.higher;

import exception.InvalidNikaActionException;
import exception.LocationSimilarityException;
import exception.NoErrandException;
import exception.UnableLeaveOlympusException;
import extras.cheif.God;
import extras.cheif.Domain;
import extras.cheif.Location;
import extras.cheif.Olymp;

public abstract class HigherGod extends God {
    public HigherGod(String name, int strength, int health, int wisdom, int speed, int beauty, int godEnergy, Domain... domains) {
        super(name, strength, health, wisdom, speed, beauty, godEnergy, domains);
    }

    @Override
    public void move(Location location, Olymp olymp) throws UnableLeaveOlympusException, LocationSimilarityException, InvalidNikaActionException, NoErrandException {
        olymp.moveGod(this, location);
    }
}
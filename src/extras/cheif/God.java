package extras.cheif;

import exception.InvalidNikaActionException;
import exception.LocationSimilarityException;
import exception.NoErrandException;
import exception.UnableLeaveOlympusException;

import java.util.*;

public abstract class God {
    private final String name;
    private int strength;
    private int health;
    private int wisdom;
    private int speed;
    private int beauty;
    private int godEnergy;
    private final List<Domain> domains;
    private Location location = Location.OLYMP;
    double randomStrength;
    double randomHealth;
    double randomWisdom;
    double randomSpeed;
    double randomBeauty;
    double randomGodEnergy;

    public God(String name, int strength, int health, int wisdom, int speed, int beauty, int godEnergy, Domain... domains) {
        this.name = name;
        this.strength = strength;
        this.health = health;
        this.wisdom = wisdom;
        this.speed = speed;
        this.beauty = beauty;
        this.godEnergy = godEnergy;
        this.domains = new ArrayList<>();
        this.domains.addAll(List.of(domains));
    }

    public final String getName() {
        return this.name;
    }

    public final int getStrength() {
        return this.strength;
    }

    public final int getHealth() {
        return this.health;
    }

    public final int getWisdom() {
        return this.wisdom;
    }

    public final int getSpeed() {
        return this.speed;
    }

    public final int getBeauty() {
        return this.beauty;
    }

    public final int getGodEnergy() {
        return this.godEnergy;
    }

    public Location getLocation() {
        return location;
    }

    public final double getRandomStrength() {
        return this.randomStrength;
    }

    public final double getRandomHealth() {
        return this.randomHealth;
    }

    public final double getRandomWisdom() {
        return this.randomWisdom;
    }

    public final double getRandomSpeed() {
        return this.randomSpeed;
    }

    public final double getRandomBeauty() {
        return this.randomBeauty;
    }

    public final double getRandomGodEnergy() {
        return this.randomGodEnergy;
    }

    public final void changeStrength(int delta) {
        this.strength = this.strength + delta;
    }

    public final void changeHealth(int delta) {
        this.health = this.health + delta;
    }

    public final void changeWisdom(int delta) {
        this.wisdom = this.wisdom + delta;
    }

    public final void changeSpeed(int delta) {
        this.speed = this.speed + delta;
    }

    public final void changeBeauty(int delta) {
        this.beauty = this.beauty + delta;
    }

    public final void changeGodEnergy(int delta) {
        this.godEnergy = this.godEnergy + delta;
    }

    void setLocation(Location location) {
        this.location = location;
    }

    public final void changeRandomStrength(double random) {
        this.randomStrength = random;
    }

    public final void changeRandomHealth(double random) {
        this.randomHealth = random;
    }

    public final void changeRandomWisdom(double random) {
        this.randomWisdom = random;
    }

    public final void changeRandomSpeed(double random) {
        this.randomSpeed = random;
    }

    public final void changeRandomBeauty(double random) {
        this.randomBeauty = random;
    }

    public final void changeRandomGodEnergy(double random) {
        this.randomGodEnergy = random;
    }

    public final List<Domain> getDomains() {
        return this.domains;
    }

    protected abstract void act();

    protected abstract void move(Location location, Olymp olymp) throws UnableLeaveOlympusException, LocationSimilarityException, InvalidNikaActionException, NoErrandException;

    public void speak(String text) {
        System.out.println(name + ": " + text);
    }

    @Override
    public final String toString() {
        return ("God: name - " + name + ", strength = " + strength + ", health = " + health + ", wisdom = " + wisdom + ", speed = " + speed + ", beauty = " + beauty + ", godEnergy = " + godEnergy + ", domains = " + domains);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        God comparable = (God) o;
        if ((Objects.equals(name, comparable.name)) && (Objects.equals(domains, comparable.domains))) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, domains);
    }
}
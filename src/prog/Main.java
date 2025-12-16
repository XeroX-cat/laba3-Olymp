package prog;

import exception.*;
import extras.cheif.GoldenHalls;
import extras.cheif.HallStatus;
import extras.cheif.Location;
import god.higher.*;
import god.lesser.*;
import extras.cheif.Olymp;

public class Main {
    public static void main(String[] args) {
        Afina Afina = new Afina("Афина", 10, 50, 40, 36, 56, 74);
        Afrodita Afrodita = new Afrodita("Афродита", 10, 50, 40, 36, 56, 74);
        Apollon Apollon = new Apollon("Аполлон", 10, 50, 40, 36, 56, 74);
        Artemida Artemida = new Artemida("Артемида", 10, 50, 40, 36, 56, 74);
        Gefest Gefest = new Gefest("Гефест", 10, 50, 40, 36, 56, 74);
        Gera Gera = new Gera("Гера", 10, 50, 40, 36, 56, 74);
        Nika Nika = new Nika("Ника", 10, 50, 40, 36, 56, 74);
        Zevs Zevs = new Zevs("Зевс", 10, 50, 40, 36, 56, 74, Nika);
        Airena Airena = new Airena("Эйрена", 10, 50, 40, 36, 56, 74);
        Ora Ora = new Ora("Ора", 10, 50, 40, 36, 56, 74);
        Olymp olymp = new Olymp(Ora);
        Irida Irida = new Irida("Ирида", 10, 50, 40, 36, 56, 74, olymp);
        GoldenHalls GoldenHalls = new GoldenHalls(HallStatus.EMPTY);
        olymp.newGod(Afina);
        olymp.newGod(Afrodita);
        olymp.newGod(Apollon);
        olymp.newGod(Artemida);
        olymp.newGod(Gefest);
        olymp.newGod(Gera);
        olymp.newGod(Zevs);
        olymp.newGod(Airena);
        olymp.newGod(Irida);
        olymp.newGod(Nika);
        olymp.newGod(Ora);
        olymp.attachNika(Zevs, Nika);
        try {
            Gera.move(Location.GOLDENHALLS, olymp);
            Apollon.act();
            Gefest.move(Location.EARTH, olymp);
            Gera.sitOn(GoldenHalls.getGeraThrone());
            Afina.move(Location.EARTH, olymp);
            Gefest.act();
            Ora.enchant(Apollon);
            Afrodita.act();
            Artemida.enchant(Gefest);
            Nika.enchant(Zevs);
            Zevs.move(Location.EARTH, olymp);
            Nika.act();
            Gefest.move(Location.OLYMP, olymp);
            Afina.move(Location.OLYMP, olymp);
            Gera.act();
            Airena.act();
            Zevs.move(Location.OLYMP, olymp);
            Irida.enchant(Gera);
            Apollon.move(Location.EARTH, olymp);
            Gera.leaveThrone(GoldenHalls.getGeraThrone());
            Nika.enchant(Apollon);
            Airena.move(Location.GOLDENHALLS, olymp);
            Zevs.move(Location.GOLDENHALLS, olymp);
            Artemida.act();
            Ora.act();
            Gera.move(Location.OLYMP, olymp);
            Afina.enchant(Afrodita);
            Zevs.sitOn(GoldenHalls.getZevsThrone());
            Irida.act();
            Ora.move(Location.GOLDENHALLS, olymp);
            Gera.move(Location.EARTH, olymp);
            Afrodita.enchant(Gefest);
            Apollon.act();
            Airena.act();
            Apollon.move(Location.OLYMP, olymp);
            Gera.act();
            Zevs.leaveThrone(GoldenHalls.getZevsThrone());
            GoldenHalls.startFeast(GoldenHalls.getGeraThrone(), GoldenHalls.getZevsThrone());
        } catch (EmploymentThroneException e1) {
            System.out.println(e1.getMessage());
        } catch (FreedomThroneException e2) {
            System.out.println(e2.getMessage());
        } catch (UnableLeaveOlympusException e3) {
            System.out.println(e3.getMessage());
        }catch (InvalidGodActionException e4) {
            System.out.println(e4.getMessage());
        } catch (InvalidNikaActionException e5) {
            System.out.println(e5.getMessage());
        } catch (LocationSimilarityException e6) {
            System.out.println(e6.getMessage());
        } catch (NoErrandException e7) {
            System.out.println(e7.getMessage());
        } catch (ImpossibilityFeastException e8) {
            System.out.println(e8.getMessage());
        }
    }
}
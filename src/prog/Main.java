package prog;

import exception.*;
import extras.cheif.GoldenHalls;
import extras.cheif.HallStatus;
import extras.cheif.Location;
import extras.hidden.Throne;
import god.higher.*;
import god.lesser.*;
import extras.cheif.Olymp;

public class Main {
    public static void main(String[] args) throws UnableLeaveOlympusException {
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
            Gera.sitOn(GoldenHalls.getGeraThrone());
            Zevs.leaveThrone(GoldenHalls.getZevsThrone());
            Zevs.move(Location.EARTH, olymp);
            GoldenHalls.setStatus(HallStatus.FEAST);
        } catch (EmploymentThroneException e1) {
            System.out.println(e1.getMessage());
        } catch (FreedomThroneException e2) {
            System.out.println(e2.getMessage());
        } catch (InvalidGodActionException e4) {
            System.out.println(e4.getMessage());
        } catch (InvalidNikaActionException e5) {
            System.out.println(e5.getMessage());
        } catch (LocationSimilarityException e6) {
            System.out.println(e6.getMessage());
        } catch (NoErrandException e7) {
            System.out.println(e7.getMessage());
        } catch (UnableLeaveOlympusException e8) {
            System.out.println(e8.getMessage());
        }
    }
}
package extras.hidden;

import exception.EmploymentThroneException;
import exception.FreedomThroneException;
import exception.InvalidGodActionException;
import extras.cheif.God;
import god.higher.Gera;
import god.higher.Zevs;

public class Throne {
    String occupant;
    ThroneStatus status = ThroneStatus.EMPTY;
    ThroneType type;

    public Throne(ThroneType type) {
        this.type = type;
    }

    public String getOccupant() {
        if (type == ThroneType.GERA) {
            occupant = "Гера";
        } else {
            occupant = "Зевс";
        }
        return occupant;
    }

    public ThroneStatus getStatus() {
        return status;
    }

    public ThroneType getType() {
        return type;
    }

    public void setStatus(ThroneStatus status) {
        this.status = status;
    }

    public void sit(God god) throws EmploymentThroneException {
        if ((god instanceof Gera) && (getType() == ThroneType.GERA)) {
            if (getStatus() == ThroneStatus.EMPTY) {
                setStatus(ThroneStatus.BUSY);
                System.out.println("Гера села на свой трон в Золотых Чертогах.");
            } else {
                throw new EmploymentThroneException(god.getName());
            }
        } else if ((god instanceof Zevs) && (getType() == ThroneType.ZEVS)) {
            if (getStatus() == ThroneStatus.EMPTY) {
                setStatus(ThroneStatus.BUSY);
                System.out.println("Зевс сел на свой трон в Золотых Чертогах.");
            } else {
                throw new EmploymentThroneException(god.getName());
            }
        } else {
            throw new InvalidGodActionException(god.getName());
        }
    }

    public void stand(God god) throws FreedomThroneException {
        if ((god instanceof Gera) && (getType() == ThroneType.GERA)) {
            if (getStatus() == ThroneStatus.BUSY) {
                setStatus(ThroneStatus.EMPTY);
                System.out.println("Гера покинула свой трон в Золотых Чертогах.");
            } else {
                throw new FreedomThroneException(god.getName());
            }
        } else if ((god instanceof Zevs) && (getType() == ThroneType.ZEVS)) {
            if (getStatus() == ThroneStatus.BUSY) {
                setStatus(ThroneStatus.EMPTY);
                System.out.println("Зевс покинул свой трон в Золотых Чертогах.");
            } else {
                throw new FreedomThroneException(god.getName());
            }
        } else {
            throw new InvalidGodActionException(god.getName());
        }
    }
}
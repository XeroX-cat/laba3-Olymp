package extras.cheif;

import extras.hidden.ThroneStatus;
import extras.hidden.ThroneType;
import exception.ImpossibilityFeastException;
import extras.hidden.Throne;

public class GoldenHalls {
    Throne ZevsThrone = new Throne(ThroneType.ZEVS);
    Throne GeraThrone = new Throne(ThroneType.GERA);
    HallStatus status = HallStatus.EMPTY;

    public GoldenHalls(HallStatus status) {
        this.status = status;
    }

    public HallStatus getStatus() {
        return status;
    }

    public Throne getGeraThrone() {
        return GeraThrone;
    }

    public Throne getZevsThrone() {
        return GeraThrone;
    }

    public void setStatus(HallStatus status) {
        this.status = status;
    }

    public void startFeast(Throne GeraThrone, Throne ZevsThrone) throws ImpossibilityFeastException {
        if ((GeraThrone.getStatus() == ThroneStatus.BUSY) && (ZevsThrone.getStatus() == ThroneStatus.BUSY)) {
            setStatus(HallStatus.FEAST);
            System.out.println("Зевс и Гера на тронах - в Золотых Чертогах начинается пир.");
        } else {
            String thrones = "Троны Золотых Чертогов";
            throw new ImpossibilityFeastException(thrones);
        }
    }

    public void endFeast(Throne GeraThrone, Throne ZevsThrone) {
        setStatus(HallStatus.EMPTY);
        System.out.println("В Золотых Чертогах закончился пир.");
    }
}

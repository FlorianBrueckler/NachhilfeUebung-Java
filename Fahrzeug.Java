import java.time.LocalDate;

public class Fahrzeug {
    private LocalDate zulassung;
    private String marke;
    private int kmStand;

    public Fahrzeug(LocalDate zulassung, String marke, int kmStand) {
        this.zulassung = zulassung;
        this.marke = marke;
        this.kmStand = kmStand;
    }

    @Override
    public String toString() {
        return "Fahrzeug{" +
                "zulassung=" + zulassung +
                ", marke='" + marke + '\'' +
                ", kmStand=" + kmStand +
                '}';
    }

}

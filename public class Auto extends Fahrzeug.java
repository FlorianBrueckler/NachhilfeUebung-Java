public class Auto extends Fahrzeug
{
    public String marke;
    public int baujahr;
    public int geschwindigkeit;
    public double verbrauch;
    public int tankGroesse;


    public Auto(String marke, int baujahr, int geschwindigkeit, double verbrauch,int tankGroesse) {
        this.marke = marke;
        this.baujahr = baujahr;
        this.geschwindigkeit = geschwindigkeit;
        this.verbrauch = verbrauch;
        this.tankGroesse = tankGroesse;
    }

    public int beschleunigung(int wert){
        return wert + geschwindigkeit;
    }
    public int bremsen(int wert){
        if (wert >=0){
            return geschwindigkeit - wert;
        }else{
            throw new IllegalArgumentException("Wert darf nicht kleiner 0 sein");
        }

    }

    public String anzeigen() {
        return "Auto{" +
                "geschwindigkeit=" + geschwindigkeit +
                ", marke='" + marke + '\'' +
                ", baujahr=" + baujahr +
                '}';
    }
    public double tankkosten(double preisLiter){

        return (double) tankGroesse * preisLiter;
    }
    public boolean tauglich (int maxAlter){
        if (baujahr > maxAlter){
            return false;
        }else{
            return true;
        }
    }
}


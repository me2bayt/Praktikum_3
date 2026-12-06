public class Quader implements GeometrischesObjekt{
    private double laenge;
    private double breite;
    private double hoehe;

    public Quader(double laenge, double breite, double hoehe) throws GeometrischesObjektException {

        if (laenge < 0) {
            throw new GeometrischesObjektException(
                    "Quader: Parameter laenge < 0; Wert: " + laenge
            );
        }
        if (breite < 0) {
            throw new GeometrischesObjektException(
                    "Quader: Parameter breite < 0; Wert: " + breite
            );
        }
        if (hoehe < 0) {
            throw new GeometrischesObjektException(
                    "Quader: Parameter hoehe < 0; Wert: " + hoehe
            );
        }

        this.laenge = laenge;
        this.breite = breite;
        this.hoehe = hoehe;
    }

    public double getLaenge() {
        return laenge;
    }

    public double getBreite() {
        return breite;
    }

    public double getHoehe() {
        return hoehe;
    }

    @Override
    public double getVolumen() {
        return getLaenge() * getBreite() * getHoehe();
    }

    @Override
    public double getOberflaeche() {
        return 2 * (getLaenge() * getBreite() + getBreite() * getHoehe() + getLaenge() * getHoehe());
    }

    @Override
    public String toString() {
        return "Quader mit Länge = " + getLaenge() + ", Breite = " + getBreite() + ", Höhe = " + getHoehe() + ", Volumen = " + getVolumen() + ", Oberfläche = " + getOberflaeche();
    }
}

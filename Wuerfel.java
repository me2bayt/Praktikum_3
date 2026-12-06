public class Wuerfel implements GeometrischesObjekt{
    private double seitenlaenge;

    public Wuerfel(double seitenlaenge) throws GeometrischesObjektException{
        if (seitenlaenge < 0) {
            throw new GeometrischesObjektException("Wuerfel: Parameter seitenlaenge < 0; Wert: " + seitenlaenge);
        }

        this.seitenlaenge = seitenlaenge;
    }

    public double getSeitenlaenge(){
        return seitenlaenge;
    }

    @Override
    public double getVolumen(){
        return getSeitenlaenge()*getSeitenlaenge()*getSeitenlaenge();
    }

    @Override
    public double getOberflaeche(){
        return 6.0*getSeitenlaenge()*getSeitenlaenge();
    }

    @Override
    public String toString() {
        return "Würfel mit Seitenlänge = " + getSeitenlaenge() + ", Volumen = " + getVolumen() + ", Oberfläche = " + getOberflaeche();
    }


}

















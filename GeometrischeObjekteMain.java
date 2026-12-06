
public class GeometrischeObjekteMain {
    public static void main(String[] args) {
        GeometrischeObjekte menge = new GeometrischeObjekte();

        try {
            GeometrischesObjekt quad1 = new Quader(3, 4, 5);
            menge.add(quad1);
        } catch (GeometrischesObjektException e) {
            System.out.println(e.getMessage());
        }

        try {
            GeometrischesObjekt quad2 = new Quader(16, -1, 15);
            menge.add(quad2);
        } catch (GeometrischesObjektException e) {
            System.out.println(e.getMessage());
        }

        try {
            GeometrischesObjekt quad3 = new Quader(200, 200, 200);
            menge.add(quad3);
        } catch (GeometrischesObjektException e) {
            System.out.println(e.getMessage());
        }

        try {
            GeometrischesObjekt wurf1 = new Wuerfel(-207.15);
            menge.add(wurf1);
        } catch (GeometrischesObjektException e) {
            System.out.println(e.getMessage());
        }

        try {
            GeometrischesObjekt wurf2 = new Wuerfel(4);
            menge.add(wurf2);
        } catch (GeometrischesObjektException e) {
            System.out.println(e.getMessage());
        }

        try {
            GeometrischesObjekt wurf3 = new Wuerfel(200);
            menge.add(wurf3);
        } catch (GeometrischesObjektException e) {
            System.out.println(e.getMessage());
        }



        menge.ausgeben();
    }
}
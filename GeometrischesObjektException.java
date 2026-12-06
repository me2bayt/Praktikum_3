public class GeometrischesObjektException extends Exception{

    public GeometrischesObjektException(String message) {

        super("GeometrischesObjekt: " + message);
        }

    public GeometrischesObjektException(){
        super("GeometrischesObjekt: ");
    }
}






import java.util.List;
import java.util.ArrayList;

public class GeometrischeObjekte {
    private List<GeometrischesObjekt> lst;

    public GeometrischeObjekte(){
        this.lst = new ArrayList<>();
    }

    public void add(GeometrischesObjekt g){
        lst.add(g);
    }

    public int getAnzahl(){
        return lst.size();
    }

    public double berechneGesamtesVolumen(){
        double result = 0;
        for(GeometrischesObjekt obj : lst){
            result += obj.getVolumen();
        }
        return result;
    }

    public double berechneGesamtesOberflaeche(){
        double result = 0;
        for(GeometrischesObjekt obj : lst){
            result += obj.getOberflaeche();
        }
        return result;
    }

    public void ausgeben(){
        System.out.println("");
        System.out.println(this.getAnzahl());

        for(GeometrischesObjekt obj : lst){
            System.out.println("");
            System.out.println(obj);
        }

        System.out.println("");
        System.out.println(this.berechneGesamtesVolumen());

        System.out.println("");
        System.out.println(this.berechneGesamtesOberflaeche());
    }


}









package kriptoborza;

import java.sql.Struct;

public class KriptoValuta extends Valuta{


    private String algoritem;
    private String zgoscenaVrednost;
    private long trenutnaZaloga;


    public KriptoValuta(String naziv, String oznaka,String algoritem, long trenutnaZaloga){
        super(naziv, oznaka);
        this.algoritem = algoritem;
        this.trenutnaZaloga = trenutnaZaloga;
        this.zgoscenaVrednost = izracunajZgoscenoVrednost();

    }


    @Override
    public String pridobiTip() {
        return "Kripto/Blockchain; "+algoritem+" ["+zgoscenaVrednost+"]";
    }


    private String izracunajZgoscenoVrednost(){
        String stevilo = Long.toString(trenutnaZaloga);
        String oznaka = getOznaka();
        String zadnje_stevilo = "";
        if (stevilo.length() < 2){
            zadnje_stevilo = "0" + stevilo;
        }
        else
        {
            zadnje_stevilo = stevilo.substring(stevilo.length() -2);
        }


        return oznaka + zadnje_stevilo + algoritem;
    }


    public String getZgoscenaVrednost() {
        return zgoscenaVrednost;
    }
}

package kriptoborza;



public class MenjalnoRazmerje {


    private Valuta izvornaValuta;
    private Valuta ciljnaValuta;
    private double tecaj;
    private double provizija;

    public MenjalnoRazmerje(Valuta izvornaValuta, Valuta ciljnaValuta, double tecaj, double provizija){
        this.izvornaValuta = izvornaValuta;
        this.ciljnaValuta = ciljnaValuta;
        this.tecaj  = tecaj;
        this.provizija = provizija;
    }

    @Override
    public String toString(){
        String tec = String.format("%11.6f",tecaj);
        double improvizija = provizija * 100;
        String pro = String.format("%.2f",improvizija);
        return izvornaValuta.getOznaka() + " -> " + ciljnaValuta.getOznaka() + " : " + tec + " (provizija: " + pro + " %)";
    }
    public double pretvori(double kolicina){

        kolicina = kolicina * tecaj - (kolicina * provizija * tecaj);
        return kolicina;

    }

    public String vrniMenjalniPar(){
        return izvornaValuta.getOznaka()+ ":" + ciljnaValuta.getOznaka();
    }

}

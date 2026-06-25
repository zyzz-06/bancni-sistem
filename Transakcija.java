package kriptoborza;

public class Transakcija {
    private int id;
    private String izvor;
    private String cilj;
    private String valuta;
    private double znesek;
    private String cas;

    public Transakcija(int id, String izvor,String cilj,String valuta, double znesek,String cas){
        this.id = id;
        this.izvor = izvor;
        this.cilj  = cilj;
        this.valuta = valuta;
        this.znesek = znesek;
        this.cas = cas;
    }

    public int getId() {
        return id;
    }

    public String getIzvor() {
        return izvor;
    }

    public String getCilj() {
        return cilj;
    }

    public String getValuta() {
        return valuta;
    }

    public double getZnesek() {
        return znesek;
    }

    public String toString(){
        String z1 = String.format("%.2f", znesek);
        String c1 = cas.toString();
        return "["+c1+"] ID: "+id+" | IZVOR: "+izvor+" | CILJ: "+cilj+" | ZNESEK: "+z1+" "+valuta;
    }
    public static void main(String[] args) {
        System.out.println("__________Demonstracija kriptoborze__________");

        FiatValuta evro = new FiatValuta("Evro", "EUR", "Evropska unija");
        KriptoValuta bitcoin = new KriptoValuta("Bitcoin", "BTC", "SHA-256", 19700000);

        System.out.println("\nValute:");
        System.out.println(evro);
        System.out.println(bitcoin);

        MenjalnoRazmerje razmerje = new MenjalnoRazmerje(evro, bitcoin, 0.000016, 0.01);
        System.out.println("\nMenjalno razmerje:");
        System.out.println(razmerje);
        System.out.printf("1000 EUR po menjavi: %.8f BTC%n", razmerje.pretvori(1000));

        Transakcija transakcija = new Transakcija(1, "Ana", "Boris", "BTC", 0.015, "2026-06-14 21:50");
        System.out.println("\nTransakcija:");
        System.out.println(transakcija);

        Borza borza = new Borza("Demo borza");
        System.out.println("\nBorza:");
        borza.izpisiValute();
    }

}

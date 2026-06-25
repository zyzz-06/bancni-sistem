package kriptoborza;

public abstract class Valuta {
    private String naziv;
    private String oznaka;

    public Valuta(String naziv, String oznaka){
        this.naziv = naziv;
        this.oznaka = oznaka;
    }

    public String getOznaka() {
        return oznaka;
    }

    public abstract String pridobiTip();

    @Override
    public String toString(){
        return oznaka+ " "+"("+ pridobiTip() +"; "+naziv+")";

    }
}

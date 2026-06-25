package kriptoborza;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.TreeMap;

public class Borza {


    private String naziv;
    private ArrayList<Valuta> valuta = new ArrayList<>();
    private TreeMap<String, MenjalnoRazmerje> tecajnica = new TreeMap<>();
    private ArrayList<Transakcija> zgodovina = new ArrayList<Transakcija>();
    private int st_transakcij = 0;


    public Borza(String naziv){
        this.naziv = naziv;
    }

    public boolean preberiValute(String vir){
        try (Scanner sc = new Scanner(new File(vir)))
        {
            while (sc.hasNextLine()){
                String[] line =  sc.nextLine().split(";");

                if (line.length < 4)
                    continue;
                if (line.length == 4 && !line[0].equals("F"))
                    continue;
                if (line.length == 5 && !line[0].equals("K"))
                    continue;
                if (!line[0].equals("F") && !line[0].equals("K"))
                    continue;

                boolean obstaja = false;

                for (int i = 0; i < valuta.size(); i++) {
                    if(valuta.get(i).getOznaka().equals(line[2])){
                        obstaja=true;
                    }
                }
                if (obstaja)
                    continue;

                if (line[0].equals("F")){
                    valuta.add(new FiatValuta(line[1], line[2],line[3]));
                }

                else if (line[0].equals("K")) {
                    long stevilo = Long.parseLong(line[4]);
                    valuta.add(new KriptoValuta(line[1],line[2],line[3],stevilo));

                }
                else continue;

            }
        } catch (FileNotFoundException e){
            return false;
        }
        return true;
    }

    public void izpisiValute(){
        StringBuilder sb = new StringBuilder();
        sb.append("Na borzi "+ "'"+naziv+"'"+" so naslednje valute ("+ valuta.size()+"):\n");
        for (int i = 0; i < valuta.size(); i++) {
            sb.append(" - "+ valuta.get(i).toString());
            if (i < valuta.size() - 1) {
                sb.append("\n");
            }
        }
        System.out.println(sb.toString());
    }



    public boolean preberiTecajnico(String vir) {
        try (Scanner sc = new Scanner(new File(vir))) {
            while (sc.hasNextLine()) {
                String[] line = sc.nextLine().split(" ");

                if (line.length < 4) {
                    continue;
                }
                boolean je_in_a = false;
                boolean je_in_b = false;

                Valuta izvorna = null;
                Valuta ciljna = null;

                for (int i = 0; i < valuta.size(); i++) {
                    String a = line[0];
                    String b = line[1];

                    if (valuta.get(i).getOznaka().equals(a)) {
                    je_in_a = true;
                    izvorna = valuta.get(i);
                    }

                    if (valuta.get(i).getOznaka().equals(b)) {
                        je_in_b = true;
                        ciljna = valuta.get(i);
                    }

                }
                if(je_in_a && je_in_b){
                    MenjalnoRazmerje mr = new MenjalnoRazmerje(izvorna,ciljna,Double.parseDouble(line[2]),Double.parseDouble(line[3]));
                    tecajnica.put(line[0]+ ":"+line[1],mr);
                }

            }

            } catch(FileNotFoundException e){
                return false;
            }
            return true;
        }
        public void izpisiTecajnico(){
        StringBuilder sb = new StringBuilder();

        sb.append("Menjalna razmerja na borzi '"+naziv+"':");
            int i = 0;
            for (MenjalnoRazmerje mr : tecajnica.values()) {
                sb.append("\n");
                sb.append(" - ").append(mr.toString());
                i++;
            }
            System.out.print(sb.toString());
        }

        public boolean preberiTransakcije(String vir){
            try (Scanner sc = new Scanner(new File(vir))){
                while (sc.hasNextLine()){
                    String[] line = sc.nextLine().split(",");
                    double znesek = Double.parseDouble(line[3]);
                    Transakcija tr = new Transakcija(st_transakcij++, line[0],line[1],line[2],znesek,line[4]);
                    zgodovina.add(tr);
                }
                return true;
            }
            catch (FileNotFoundException e){return false;}
        }
        void izpisiTransakcije(){
        StringBuilder sb = new StringBuilder();
            for (Transakcija tr : zgodovina) {
                sb.append(tr.toString()+"\n");
            }
            System.out.print(sb.toString());
        }
    }
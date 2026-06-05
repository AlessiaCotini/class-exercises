package rettangoli;
//classe
public class Rettangolo {
    private int base;
    private int altezza;
//costruttore
    public Rettangolo(int base, int altezza){
        this.base = base;
        this.altezza = altezza;
    }
//metodi
    public int getArea (){
        return base * altezza;
    }
    public int getPerimetro (){
        return (base * 2) + (altezza * 2);
    }
    public int printArea(){
        return getArea();
    }
    public int printPerimetro(){
        return getPerimetro();
    }

    @Override
    public String toString() {
        return "Rettangolo{" +
                "base=" + base +
                ", altezza=" + altezza +
                '}';
    }

    public static void stampaDueRettangoli (Rettangolo primo, Rettangolo secondo){
      int areaTotale = primo.getArea() + secondo.getArea();
      int perimetroTotale = primo.getPerimetro() + secondo.getPerimetro();
      int dettagliPrimo = primo.printArea() + primo.printPerimetro();
      int dettagliSecondo = secondo.printArea() + secondo.printPerimetro();
      System.out.println("Dettagli primo :"+ dettagliPrimo);
        System.out.println("Dettagli secondo :"+ dettagliSecondo);
        System.out.println("Area totale :"+areaTotale);
        System.out.println("Perimetro totale :" + perimetroTotale);

    }


}

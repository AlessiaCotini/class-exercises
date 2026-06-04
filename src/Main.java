import cartasim.Phone;
import cartasim.Sim;
import rettangoli.Rettangolo;

public static void main(String[] args) {
    //-------------------------RETTANGOLO------------------------------------------------
    Rettangolo primo = new Rettangolo(5, 6);
    Rettangolo secondo = new Rettangolo(4,3);
    System.out.println("L'area del primo rettangolo è: "+ primo.printArea());
    System.out.println("Il perrimetro del primo rettangolo è :"+ primo.printPerimetro());
    System.out.println("L'area del secondo rettangolo è: "+ secondo.printArea());
    System.out.println("Il perimetro del secondo rettangolo è :"+ secondo.printPerimetro());
    Rettangolo.stampaDueRettangoli(primo,secondo);
    //--------------------------CARTA SIM------------------------------------------------
    Phone nuovo = new Phone("Alessia","+3921901875");
    System.out.println(nuovo);
    Sim nuova = new Sim("3336569112");
    System.out.println(nuova);
    //--------------------------E-COMMERCE-----------------------------------------------



}

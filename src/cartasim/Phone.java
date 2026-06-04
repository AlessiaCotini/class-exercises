package cartasim;

import java.util.Arrays;

public class Phone {
    private String proprietario;
    private String numeroTelefono;
    private int creditoDisponibile;
    public Chiamate listaChiamate= new Chiamate("edo", "+33152455",6,"mamma","333803266",2, "andrea","33193002",5, "gianluca","331930677",4,"michele","39216045",3);
    public String sim;
    //COSTRUTTORE
    public Phone(String proprietario, String numeroTelefono){
        this.proprietario= proprietario;
        this.numeroTelefono = numeroTelefono;
        this.creditoDisponibile = 5;
        this.listaChiamate = listaChiamate;
        this.sim= sim;
    }
    //METODO


    @Override
    public String toString() {
        return "Telefono " +
                "di " + proprietario+ ":"+
                " numero : " + numeroTelefono+
                ", credito: " + creditoDisponibile+
                ", chiamate: " + listaChiamate +
                ", sim :" + sim;
    }
}


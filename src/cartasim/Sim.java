package cartasim;

public class Sim {
private String numero;
private int credito;
public Chiamate chiamate;
public Sim(String numero) {
    this.numero = numero;
    this.credito = 0;
    this.chiamate = new Chiamate("","",0,"","",0,"","",0,"","",0,"","",0);
}

    @Override
    public String toString() {
        return "Sim{" +
                "numero='" + numero + '\'' +
                ", credito=" + credito +
                ", chiamate=" + chiamate +
                '}';
    }
}

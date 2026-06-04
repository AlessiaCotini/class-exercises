package cartasim;

public class Chiamate {
    String nome;
    String numero;
    int durata;
    String nome2;
    String numero2;
    int durata2;
    String nome3;
    String numero3;
    int durata3;
    String nome4;
    String numero4;
    int durata4;
    String nome5;
    String numero5;
    int durata5;
    public Chiamate(String nome, String numero, int durata,String nome2, String numero2, int durata2,String nome5, String numero5, int durata5,String nome3, String numero3, int durata3,String nome4, String numero4, int durata4){
        this.nome = nome;
        this.numero = numero;
        this.durata = durata;
        this.nome2 = nome2;
        this.numero2 = numero2;
        this.durata2 = durata2;
        this.nome3 = nome3;
        this.numero3 = numero3;
        this.durata3 = durata3;
        this.nome4 = nome4;
        this.numero4 = numero4;
        this.durata4 = durata4;
        this.nome5 = nome5;
        this.numero5 = numero5;
        this.durata5 = durata5;
    }
    //metodo

    @Override
    public String toString() {
        return "Chiamate{" +
                "nome='" + nome + '\'' +
                ", numero='" + numero + '\'' +
                ", durata=" + durata +
                ", nome2='" + nome2 + '\'' +
                ", numero2='" + numero2 + '\'' +
                ", durata2=" + durata2 +
                ", nome3='" + nome3 + '\'' +
                ", numero3='" + numero3 + '\'' +
                ", durata3=" + durata3 +
                ", nome4='" + nome4 + '\'' +
                ", numero4='" + numero4 + '\'' +
                ", durata4=" + durata4 +
                ", nome5='" + nome5 + '\'' +
                ", numero5='" + numero5 + '\'' +
                ", durata5=" + durata5 +
                '}';
    }
}



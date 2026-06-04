package ecommerce;

public class Cliente {
    private String codiceCliente;
    private String nomeCliente;
    private String cognomeCliente;
    private String email;
    private String dataIscrizione;
    public Cliente(String codiceCliente, String nomeCliente, String cognomeCliente, String email){
        this.codiceCliente = codiceCliente;
        this.nomeCliente = nomeCliente;
        this.cognomeCliente= cognomeCliente;
        this.email = email;
        this.dataIscrizione = dataIscrizione;
    }
}

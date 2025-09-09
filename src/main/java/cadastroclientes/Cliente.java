package cadastroclientes;

public class Cliente {
    private Integer codigo;
    private String nome;
    private Endereco endereco;
    private String telefone;
    private static Integer numerador = 0;
    
    public Cliente(){
        this.numerador++;
        this.codigo = numerador;
        this.nome = "";
        this.telefone = "";
    }

    public Cliente(String nome, Endereco endereco, String telefone) {
        this.numerador++;
        this.codigo = numerador;
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;
    }
    
    public Integer getCodigo() {
    return codigo;
    }

    public String getNome() {
        return nome;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }  
}

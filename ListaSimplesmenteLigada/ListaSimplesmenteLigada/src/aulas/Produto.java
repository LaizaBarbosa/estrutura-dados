package aulas;

public class Produto {
    private String nome;
    private double preco;
    private int id; // autoincremento
    private static int cont = 1;
    
    public Produto() {

    }
    
    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
        this.id = cont++;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Produto [nome=" + nome + ", preco=" + preco + ", id=" + id + "]";
    }

    

}

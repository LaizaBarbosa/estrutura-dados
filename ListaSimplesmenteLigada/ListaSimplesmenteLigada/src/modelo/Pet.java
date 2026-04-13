package modelo;

public class Pet {
    private static int contador = 1; // auto-incremento
    private int id;
    private String nome;
    private int idade;
    private String especie;

    public Pet(String nome, int idade, String especie) {
        this.id = contador++;
        this.nome = nome;
        this.idade = idade;
        this.especie = especie;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "[ID: " + id + "] " + nome + " | " + especie + " | " + idade + " anos";
    }
}
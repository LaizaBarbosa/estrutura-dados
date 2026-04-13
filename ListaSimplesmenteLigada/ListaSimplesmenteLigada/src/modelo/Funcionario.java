package modelo;

import java.time.LocalDate;

public class Funcionario {

    private int id;
    private String nome;
    private LocalDate dataNascimento;
    private Double salario;
    private static int cont = 1;
    

    public Funcionario(String nome, LocalDate dataNascimento, Double salario) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.salario = salario;
        this.id = cont++;
    }


    public String getNome() {
        return nome;
    }


    public int getId() {
        return id;
    }

        public void setId(int id) {
        this.id = id;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }


    public LocalDate getDataNascimento() {
        return dataNascimento;
    }


    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }


    public Double getSalario() {
        return salario;
    }


    public void setSalario(Double salario) {
        this.salario = salario;
    }


    @Override
    public String toString() {
        return "Funcionario [id=" + id + ", nome=" + nome + ", dataNascimento=" + dataNascimento + ", salario="
                + salario + "]";
    }

    
}

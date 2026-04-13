package lista;

import modelo.Funcionario;

public class No {
    private Funcionario Funcionario;
    private No prox;

    public No(Funcionario Funcionario, No prox) {
        this.Funcionario = Funcionario;
        this.prox = prox;
    }

    public Funcionario getFuncionario() {
        return Funcionario;
    }

    public void setFuncionario(Funcionario Funcionario) {
        this.Funcionario = Funcionario;
    }

    public No getProx() {
        return prox;
    }

    public void setProx(No prox) {
        this.prox = prox;
    }

    
}

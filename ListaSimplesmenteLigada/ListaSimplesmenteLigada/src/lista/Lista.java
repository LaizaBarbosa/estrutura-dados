package lista;

import java.time.LocalDate;

import aulas.Produto;
import modelo.Funcionario;

public class Lista {
    private No inicio, aux, atual;

    /**
     * Insere um nó na lista simplesmente ligada
     * @param Funcionario Funcionario
     */
    public void inserir(Funcionario Funcionario){
        if (inicio==null) {
            inicio = new No(Funcionario, null);
            aux=inicio;
        }else{
            atual = new No(Funcionario, null);
            aux.setProx(atual);
            aux=atual;
        }
    }

    /**
     * Exibe os Funcionarios da lista
     */
    public void exibir(){
        No e = inicio;
        while (e!=null) {
            System.out.println(e.getFuncionario());
            e=e.getProx();
        }
    }

    /**
     * Retorna um Funcionario com base no id
     */
    public Funcionario pesquisar(int id){
        No e = inicio;
        while (e!=null) {
            if (e.getFuncionario().getId() == id) {
                return e.getFuncionario();
            }
                e = e.getProx();
            }
            return null;
    }


        public boolean atualizar(int id, String nome, LocalDate dataNascimento, double salario) {
        No e = inicio;
        while (e != null) {
            if (e.getFuncionario().getId() == id) {
                e.getFuncionario().setNome(nome);
                e.getFuncionario().setDataNascimento(null);
                e.getFuncionario().setSalario(salario);;
                return true;
            }
            e = e.getProx();
        }
        return false;
    }


    public boolean remover(int id){
        No remov = inicio, anterior = inicio;
        while (remov!=null) {
            if (id==remov.getFuncionario().getId()) {
                break;
            }
            anterior = remov;
            remov=remov.getProx();
        }
        if (remov!=null) {
            if (remov==inicio) {
                inicio=remov.getProx();
                remov.setProx(null);
            }else if(remov==atual){
                aux=anterior;
                atual=anterior;
                anterior.setProx(null);
            }else{
                anterior.setProx(remov.getProx());
                remov.setProx(null);
            }
            return true;
        }
        return false;
    }

        public int contarNos() {
        int cont = 0;
        No e = inicio;
 
        while (e != null) {
            cont++;
            e = e.getProx();
        }
 
        return cont;
    }

    public boolean inserirPosicao(Funcionario funcionario, int pos) {
        if (inicio == null || pos <= 1) return false;
 
        No novo = new No(funcionario, null);
        No e = inicio;
        int i = 1;
 
        while (e.getProx() != null && i < pos - 1) {
            e = e.getProx();
            i++;
        }
 
        if (e.getProx() == null) return false;
 
        novo.setProx(e.getProx());
        e.setProx(novo);
 
        return true;
    }

    
}

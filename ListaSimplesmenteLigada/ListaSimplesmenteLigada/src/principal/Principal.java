package principal;

import java.time.LocalDate;

import lista.GerenciadorPets;
import lista.Lista;
import modelo.Funcionario;
import modelo.Pet;

public class Principal {
    public static void main(String[] args) {
        Lista lista = new Lista();
        GerenciadorPets.exibir();
        /*
        lista.inserir(new Funcionario("José Xaropada", LocalDate.of(1959, 12, 02), 2000.00));
        lista.inserir(new Funcionario("Xaropadinha Junior", LocalDate.of(1999, 10, 02), 2500.00));
        lista.inserir(new Funcionario("Maria Xaropada", LocalDate.of(1970, 5, 02), 4000.00));
        lista.inserirPosicao(new Funcionario("Francisco Xaropinho", LocalDate.of(1988, 4, 1), 1300.00), 2);

        lista.exibir();*/



        // System.out.println("Quantidade de nós: " + lista.contarNos());

        // lista.remover(1);
        // System.out.println("\nLista após remoção: ");
        // lista.exibir();


        // System.out.println("pesquisando funcionário por ID: ");
        // System.out.println(lista.pesquisar(3));
        
        // lista.atualizar(3, "Senhora Xaropada", LocalDate.of(1970, 5, 02), 2000);
        
        // System.out.println("\nFuncionário atualizado: ");
        // System.out.println(lista.pesquisar(3));
        


        // Produto p = lista.pesquisar(2);
        // if (p != null) {
        //     System.out.println("Produto encontrado: "+ p);
        // }else{
        //     System.out.println("Não encontrado");
        // }

        // System.out.println("-----Remoção-----");
        // if (lista.remover(3)) {
        //     System.out.println("removido com sucessum");
        // }else{
        //     System.out.println("não removido");
        // }
        // lista.exibir();
        
        // System.out.println("\n-----Remoção-----");
        // if (lista.remover(1)) {
        //     System.out.println("removido com sucessum");
        // }else{
        //     System.out.println("não removido");
        // }
        
        // lista.exibir();
        
        // System.out.println("\n-----Remoção-----");
        // if (lista.remover(2)) {
        //     System.out.println("removido com sucessum");
        // }else{
        //     System.out.println("não removido");
        // }

        // System.out.println("\nApagando a lista: ");
        // lista.apagarLista();



        // lista.exibir();

        
    }
}

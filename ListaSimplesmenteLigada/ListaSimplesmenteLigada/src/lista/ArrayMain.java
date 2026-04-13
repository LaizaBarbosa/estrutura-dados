package lista;

public class ArrayMain {
    public static void main(String[] args) {

        VetorPet vetor = new VetorPet(5);

        // Inserindo pets
        vetor.adicionar(new Pet("Rex", 5, "Cachorro"));
        vetor.adicionar(new Pet("Mimi", 2, "Gato"));
        vetor.adicionar(new Pet("Bob", 3, "Cachorro"));
        vetor.adicionar(new Pet("Luna", 1, "Gato"));

        System.out.println("Lista original:");
        vetor.listar();

        // Ordenar por nome
        vetor.ordenarPorNome();
        System.out.println("\nLista ordenada por nome:");
        vetor.listar();

        // Busca binária por ID
        int idProcurado = 2;
        Pet resultado = vetor.buscaBinaria(0, vetor.getTotal() - 1, idProcurado);

        System.out.println("\nResultado da busca por ID " + idProcurado + ":");
        System.out.println(resultado != null ? resultado : "Pet não encontrado");
    }
}
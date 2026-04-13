package aulas;

public class vetor {
    private Pet[] pets;
    private int total;

    public VetorPet(int capacidade) {
        pets = new Pet[capacidade];
        total = 0;
    }

    public void adicionar(Pet p) {
        if (total < pets.length) {
            pets[total++] = p;
        }
    }

    // Busca binária recursiva
    public Pet buscaBinaria(int inicio, int fim, int id) {
        if (inicio > fim) return null;

        int meio = (inicio + fim) / 2;
        int idMeio = pets[meio].getId();

        if (idMeio == id)
            return pets[meio];
        else if (id < idMeio)
            return buscaBinaria(inicio, meio - 1, id);
        else
            return buscaBinaria(meio + 1, fim, id);
    }

    // c) Ordenação por nome
    public void ordenarPorNome() {
        for (int i = 0; i < total - 1; i++) {
            for (int j = 0; j < total - 1 - i; j++) {
                if (pets[j].getNome()
                        .compareToIgnoreCase(pets[j + 1].getNome()) > 0) {
                    Pet temp = pets[j];
                    pets[j] = pets[j + 1];
                    pets[j + 1] = temp;
                }
            }
        }
    }

    public void listar() {
        for (int i = 0; i < total; i++) {
            System.out.println(pets[i]);
        }
    }

    public int getTotal() {
        return total;
    }
}
public class App {
    public static void main(String[] args) throws Exception {
        Array array = new Array();

        Pet pet1 = new Pet("pitbull", "Mel", 12);
        Pet pet2 = new Pet("lulu da pomerania", "Princesa", 5);
        Pet pet3 = new Pet("bulldogue", "bilu", 12);
        Pet pet4 = new Pet("bulldogue", "daibo", 12);
        Pet pet5 = new Pet("bulldogue", "xaropada", 12);
        Pet pet6 = new Pet("bulldogue", "piriri", 12);
        Pet pet7 = new Pet("bulldogue", "zezinho", 12);
        Pet pet8 = new Pet("bulldogue", "biruta", 12);
        Pet pet9 = new Pet("bulldogue", "julia", 12);

        array.inserir(pet1);
        array.inserir(pet2);
        array.inserir(pet3);
        array.inserir(pet4);
        array.inserir(pet5);
        array.inserir(pet6);
        array.inserir(pet7);
        array.inserir(pet8);
        array.inserir(pet9);

        array.exibir();
        // System.out.println("");
        // System.out.println("==== remover ====");
        
        // if(array.remover(1)){
        //     System.out.println("Removido com sucesso");
        // }else{
        //     System.out.println("Não removido");
        // }

        System.out.println("=================\n");
        
        array.atualizarIdade(1, 21);

        array.exibir();
    }
}

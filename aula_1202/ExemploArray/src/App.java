import java.util.Arrays;
import java.util.Random;

public class App {

// elabore um algoritmo que armazene números inteiros aleatórios em um array
//  e exiba o conteudo desse array

    public static void main(String[] args) throws Exception {
        int[] lista;
        lista = new int[10]; 
        inserir(lista);
        exibir(lista);
    }

    public static void inserir(int[] v){
        Random rd = new Random();

        for(int i = 0; i < v.length; i++){
            v[i] = rd.nextInt(11);
        }
    }
    
    public static void exibir(int [] a){
        // for(int i:a){
        //     System.out.println("lista[" + i + "]=" + a[i]);
        // }

        System.out.println(Arrays.toString(a));

    }

}

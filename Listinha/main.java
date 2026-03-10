package Listinha;
import java.util.Random;

public class main {
    public static void main(String[] args) {
        lista lista = new lista();

            Random nome = new Random();

             int indice = nome.nextInt(lista.nomes.size());

            String sorteado = lista.nomes.get(indice);

        System.out.println("Nome sorteado: " + sorteado);

       

    }

}


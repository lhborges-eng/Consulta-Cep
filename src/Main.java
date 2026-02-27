
import java.io.IOException;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Busca novocep = new Busca();

        System.out.println("Digite o cep(Apenas numeros): ");
        var busca = scanner.nextLine();

        try {
            CepAPI novoender = novocep.buscaend(busca);
            System.out.println(novoender);
            Gerador gerar = new Gerador();
            gerar.salvarjson(novoender);
        } catch (RuntimeException | IOException e){
            System.out.println(e.getMessage());
            System.out.println("Até logo");
        }

    }
}


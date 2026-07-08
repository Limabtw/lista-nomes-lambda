import java.util.Arrays;
import java.util.List;

public class ListaNomes {

    public static void main(String[] args) {

        List<String> nomes = Arrays.asList(
                "Ana",
                "Bruno",
                "Carlos",
                "Amanda",
                "Beatriz"
        );

        FiltroNome filtro = nome -> nome.startsWith("A");

        System.out.println("Nomes que começam com a letra A:");

        nomes.stream()
                .filter(filtro::testar)
                .forEach(System.out::println);
    }
}
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

public class Modelo {
    public static Set<Dev> devs = new HashSet<>();
    public static Set<Conteudo> conteudos = new HashSet<>();
    public static Set<Bootcamp> bootcamps = new HashSet<>();

    public static Optional<Bootcamp> buscarBootcampPorNome(String nome) {
        return bootcamps.stream().filter(d -> d.getNome().equalsIgnoreCase(nome)).findFirst();
    }
}
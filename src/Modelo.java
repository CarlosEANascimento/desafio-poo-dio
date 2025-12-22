import java.util.*;

public class Modelo {
    public static Set<Dev> devs = new HashSet<>();
    public static Set<Bootcamp> bootcamps = new HashSet<>();

    public static Optional<Bootcamp> buscarBootcampPorNome(String nome) {
        return bootcamps.stream().filter(b -> b.getNome().equalsIgnoreCase(nome)).findFirst();
    }

    public static Optional<Conteudo> buscarConteudoPorNome(Bootcamp bootcamp ,String nome) {
        return bootcamp.getConteudos().stream().filter(conteudo -> conteudo.getTitulo().equalsIgnoreCase(nome)).findFirst();
    }

    public static List<Dev> buscarDevsPorNome(String nome) {
        return devs.stream().filter(dev -> dev.getNome().equalsIgnoreCase(nome)).toList();
    }

    public static Optional<Dev> buscarDevPorId(int id) {
        return devs.stream().filter(dev -> dev.getId() == id).findFirst();
    }
}
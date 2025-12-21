import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Controlador {
    public static void criarBootcamp(String nome, String descricao){
        Modelo.buscarBootcampPorNome(nome).
                ifPresent(b->{
                    throw new IllegalArgumentException(
                            "Já existe um bootcamp com o nome: " + nome
                    );
                });

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome(nome);
        bootcamp.setDescricao(descricao);
        System.out.println("Bootcamp criado com sucesso!");
        Modelo.bootcamps.add(bootcamp);
    }

    public static void excluirBootcamp(String nome){
        Bootcamp bootcamp = Modelo.buscarBootcampPorNome(nome)
                .orElseThrow(() ->
                    new IllegalArgumentException("Bootcamp não encontrado!")
                );

        System.out.println("Bootcamp removido com sucesso!");
        Modelo.bootcamps.remove(bootcamp);
    }

    public static void listarBootcamps(){
        List<Bootcamp> lista = new ArrayList<>(Modelo.bootcamps);

        lista.sort(Comparator.comparing(
                Bootcamp::getNome,
                String.CASE_INSENSITIVE_ORDER
        ));

        lista.forEach(Bootcamp::exibirBootcamp);
    }
}

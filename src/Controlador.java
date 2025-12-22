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

    public static void criarConteudo(String nome, Class<? extends Conteudo> tipo, String titulo, String descricao) {
        Modelo.buscarBootcampPorNome(nome).ifPresentOrElse(
                bootcamp -> {
                    Modelo.buscarConteudoPorNome(bootcamp, titulo).ifPresentOrElse(
                            conteudo -> System.out.println("Já há um conteúdo com intitulado " + titulo + " no bootcamp " + nome),

                            () -> {
                                try {
                                    Conteudo cont = tipo.getDeclaredConstructor().newInstance();
                                    cont.setTitulo(titulo);
                                    cont.setDescricao(descricao);
                                    bootcamp.getConteudos().add(cont);
                                } catch (Exception e) {
                                    System.err.println("Erro ao criar conteúdo do tipo " + tipo.getSimpleName());
                                }
                            }
                    );
                },

                () -> System.out.println("Não há nenhum bootcamp cadastrado com esse nome (" + nome + ")")
        );
    }

    public static void excluirConteudo(String nome, String titulo){
        Modelo.buscarBootcampPorNome(nome).ifPresentOrElse(
                bootcamp -> {
                    Modelo.buscarConteudoPorNome(bootcamp, titulo).ifPresentOrElse(
                            conteudo -> {
                                bootcamp.getConteudos().remove(conteudo);
                                System.out.println("Conteudo removido com sucesso!");
                            },

                            () -> System.out.println("Não há nenhum conteudo cadastrado com esse titulo (" + titulo + ")")
                    );
                },

                () -> System.out.println("Não há nenhum bootcamp cadastrado com esse nome (" + nome + ")")
        );
    }

    public static void listarConteudos(Bootcamp bootcamp) {
        List<Conteudo> lista = new ArrayList<>(bootcamp.getConteudos());

        lista.sort(Comparator.comparing(
                Conteudo::getTitulo,
                String.CASE_INSENSITIVE_ORDER
        ));

        lista.forEach(Conteudo::exibirCabecalhoConteudo);
    }

    public static void criarDev(String nome) {
        Dev dev = new Dev();
        dev.setNome(nome);
        Modelo.devs.add(dev);
        System.out.println("Dev criado com sucesso!");
    }

    public static void listarDevsPorNome(String nome) {
        Modelo.buscarDevsPorNome(nome).forEach(Dev::exibirCabecalhoDoDev);
    }

    public static void excluirDev(int id) {
        Modelo.buscarDevPorId(id).ifPresentOrElse(
                dev -> {
                    Modelo.devs.remove(dev);
                    System.out.println("Dev removido com sucesso!");
                },
                () -> System.out.println("Não há nenhum dev com o id " + id)
        );
    }

    public static void listarDevs() {
        List<Dev> lista = new ArrayList<>(Modelo.devs);

        lista.sort(Comparator.comparing(
                Dev::getId
        ));

        lista.forEach(Dev::exibirCabecalhoDoDev);
    }

    public static void matricularDevEmBootcamp(int id, String titulo) {
        Modelo.buscarDevPorId(id).ifPresentOrElse(
                dev -> Modelo.buscarBootcampPorNome(titulo).ifPresentOrElse(
                            bootcamp -> {
                                dev.inscreverBootcamp(bootcamp);
                                System.out.println("Dev inscrito com sucesso!");
                            },
                            () -> System.out.println("Não há bootcamp com esse nome (" + titulo + ")")
                    ),
                () -> System.out.println("Não há dev com esse ID")
        );
    }

    public static void removerDevDeBootcamp(int id, String titulo) {
        Modelo.buscarDevPorId(id).ifPresentOrElse(
                dev -> {
                    Modelo.buscarBootcampPorNome(titulo).ifPresentOrElse(
                            bootcamp -> {
                                dev.getConteudosInscritos().removeAll(bootcamp.getConteudos());
                                bootcamp.getDevsInscritos().remove(dev);
                                System.out.println("Dev removido com sucesso!");
                            },
                            () -> {
                                System.out.println("Não há bootcamp com esse nome (" + titulo + ")");
                            }
                    );
                },
                () -> {
                    System.out.println("Não há dev com esse ID");
                }
        );
    }

    public static void vizualizarDev(int id) {
        Modelo.buscarDevPorId(id).ifPresentOrElse(Dev::exibirPerfilDeDev, () -> System.out.println("Não há dev com esse ID"));
    }
}

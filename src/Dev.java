import java.util.*;

public class Dev {
    private static int AUTO_INCREMENTO = 1;
    private final int id;
    private String nome;
    private Set<Conteudo> conteudosInscritos = new LinkedHashSet<>();
    private Set<Conteudo> conteudosConcluidos = new LinkedHashSet<>();

    public Dev() {
        this.id = AUTO_INCREMENTO++;
    }

    public void inscreverBootcamp(Bootcamp bootcamp) {
        this.conteudosInscritos.addAll(bootcamp.getConteudos());
        bootcamp.getDevsInscritos().add(this);
    }

    public void progredir() {
        Optional<Conteudo> conteudo = this.conteudosInscritos.stream().findFirst();
        if (conteudo.isPresent()) {
            this.conteudosConcluidos.add(conteudo.get());
            this.conteudosInscritos.remove(conteudo.get());
        } else {
            System.err.println("Você não está inscrito em nenhum conteudo");
        }
    }

    public double calcularTotalXP() {
        Iterator<Conteudo> iterator = this.conteudosConcluidos.iterator();
        double totalXP = 0;
        while (iterator.hasNext()) {
            double proximo = iterator.next().calcularXp();
            totalXP += proximo;
        }

        return totalXP;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Set<Conteudo> getConteudosInscritos() {
        return conteudosInscritos;
    }

    public void setConteudosInscritos(Set<Conteudo> conteudos) {
        this.conteudosInscritos = conteudos;
    }

    public Set<Conteudo> getConteudosConcluidos() {
        return  conteudosConcluidos;
    }

    public void setConteudosConcluidos(Set<Conteudo> conteudosConcluidos) {
        this.conteudosConcluidos = conteudosConcluidos;
    }

    public void exibirCabecalhoDoDev() {
        System.out.printf("%-4s | %s", getId(), getNome());
    }

    public void exibirPerfilDeDev() {
        System.out.printf("%-4s | %s", getId(), getNome());
        System.out.println("XP: " + calcularTotalXP());
        System.out.println("Conteúdos concluídos:");
        getConteudosConcluidos().forEach(Conteudo::exibirCabecalhoConteudo);
        System.out.println("Conteúdos inscritos:");
        getConteudosInscritos().forEach(Conteudo::exibirCabecalhoConteudo);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Dev dev)) return false;
        return id == dev.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

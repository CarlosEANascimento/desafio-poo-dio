public abstract class Conteudo {
    protected static final double XP = 10d;
    private String titulo;
    private String descricao;

    public abstract double calcularXp();

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void exibirCabecalhoConteudo() {
        System.out.println("Titulo: " + this.titulo);
        System.out.println("Descricao: " + this.descricao);
        System.out.println();
    }
}

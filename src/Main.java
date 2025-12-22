import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        boolean flag = true;
        int option = -1;

        while (flag) {
            System.out.println("\n\n(  0 ) Criar Bootcamp");
            System.out.println("(  1 ) Excluir Bootcamp");
            System.out.println("(  2 ) Listar Bootcamp");
            System.out.println("(  3 ) Adicionar Curso/Mentoria em bootcamp");
            System.out.println("(  4 ) Remover Curso/Mentoria em bootcamp");
            System.out.println("(  5 ) Listar Curso/Mentoria de bootcamp");
            System.out.println("(  6 ) Cadastrar Dev");
            System.out.println("(  7 ) Excluir Dev");
            System.out.println("(  8 ) Listar Devs");
            System.out.println("(  9 ) Matricular Dev em Bootcamp");
            System.out.println("( 10 ) Remover Dev de Bootcamp");
            System.out.println("( 11 ) Visualizar Perfil de Dev");
            System.out.println("( 12 ) Finalizar Programa");

            do{
                try {
                    System.out.print("Código da funcionalidade > ");
                    input.nextLine();
                    option = input.nextInt();
                    input.nextLine();
                } catch (Exception e) {
                    System.out.println("Entrada inválida. Digite apenas números.");
                    input.nextLine();
                }
            }while(option < 0 || option > 12);

            switch (option) {
                case 0: {
                    System.out.print("Insira o nome do Bootcamp: ");
                    String nome = input.nextLine();
                    System.out.print("Insira a descrição do Bootcamp: ");
                    String descricao = input.nextLine();
                    try {
                        Controlador.criarBootcamp(nome, descricao);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 1: {
                    System.out.print("Insira o nome do Bootcamp que deseja excluir: ");
                    String nome = input.nextLine();
                    try {
                        Controlador.excluirBootcamp(nome);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 2: {
                    Controlador.listarBootcamps();
                    break;
                }

                case 3: {
                    System.out.print("Insira o nome do Bootcamp que deseja adicionar conteúdo: ");
                    String nome = input.nextLine();

                    System.out.print("Insira o titulo do curso / mentoria que deseja criar: ");
                    String titulo = input.nextLine();
                    System.out.print("Insira a descrição do curso / mentoria que deseja criar: ");
                    String descricao = input.nextLine();
                    System.out.println("O conteúdo a ser criado é: ");

                    System.out.println("( 0 ) CURSO | ( 1 ) MENTORIA");
                    int categoriaConteudo;

                    do{
                        System.out.print(">");
                        categoriaConteudo = input.nextInt();
                        input.nextLine();
                    } while (categoriaConteudo < 0 || categoriaConteudo > 1);

                    try {
                        if (categoriaConteudo == 0) {
                            Controlador.criarConteudo(nome, Curso.class, titulo, descricao);
                        } else {
                            Controlador.criarConteudo(nome, Mentoria.class, titulo, descricao);
                        }

                        System.out.println("Criado com sucesso!");
                    } catch (Exception e) {
                        System.out.println("Algo inesperado aconteceu. Tente novamente");
                    }
                    break;
                }

                case 4: {
                    System.out.print("Insira o nome do Bootcamp que deseja remover conteúdo: ");
                    String nome = input.nextLine();
                    System.out.print("Insira o titulo do conteúdo que deseja remover: ");
                    String titulo = input.nextLine();

                    try {
                        Controlador.excluirConteudo(nome, titulo);
                        System.out.println("Removido com sucesso!");
                    } catch (Exception e) {
                        System.out.println("Algo inesperado aconteceu. Tente novamente");
                    }
                    break;
                }

                case 5: {
                    System.out.print("Insira o nome do Bootcamp que deseja listar conteúdo: ");
                    String nome = input.nextLine();

                    Modelo.buscarBootcampPorNome(nome).ifPresentOrElse(
                            Controlador::listarConteudos,
                            () -> System.out.println("Não há nenhum bootcamp cadastrado com esse nome (" + nome + ")")
                    );
                    break;
                }

                case 6: {
                    System.out.println("Insira o nome do Dev: ");
                    String nome = input.nextLine();
                    Controlador.criarDev(nome);
                    System.out.println("Criado com sucesso!");
                    break;
                }

                case 7: {
                    System.out.println("Insira o nome do Dev que deseja excluir: ");
                    String nome = input.nextLine();
                    input.nextLine();

                    if(Modelo.buscarDevsPorNome(nome).isEmpty()) {
                        System.out.println("Não há devs com o nome " + nome);
                    } else {
                        Controlador.listarDevsPorNome(nome);
                        System.out.println("Insira o ID do Dev que deseja excluir: ");
                        int id = input.nextInt();
                        Controlador.excluirDev(id);
                    }
                    break;
                }

                case 8: {
                    Controlador.listarDevs();
                    break;
                }

                case 9: {
                    System.out.println("Insira o nome do Dev que deseja matricular: ");
                    String nome = input.nextLine();
                    input.nextLine();

                    if(Modelo.buscarDevsPorNome(nome).isEmpty()) {
                        System.out.println("Não há devs com o nome " + nome);
                    } else {
                        Controlador.listarDevsPorNome(nome);
                        System.out.println("Insira o ID do Dev que deseja matricular em bootcamp: ");
                        int id = input.nextInt();
                        input.nextLine();

                        System.out.println("Insira o nome do bootcamp que deseja matricular: ");
                        String bootcamp =  input.nextLine();

                        Controlador.matricularDevEmBootcamp(id, bootcamp);
                    }
                    break;
                }

                case 10: {
                    System.out.println("Insira o nome do Dev que deseja remover matricula de bootcamp: ");
                    String nome = input.nextLine();
                    input.nextLine();

                    if(Modelo.buscarDevsPorNome(nome).isEmpty()) {
                        System.out.println("Não há devs com o nome " + nome);
                    } else {
                        Controlador.listarDevsPorNome(nome);
                        System.out.println("Insira o ID do Dev que deseja remover matricula de bootcamp: ");
                        int id = input.nextInt();
                        input.nextLine();

                        System.out.println("Insira o nome do bootcamp que deseja remover matricula: ");
                        String bootcamp =  input.nextLine();

                        Controlador.removerDevDeBootcamp(id, bootcamp);
                    }
                    break;
                }

                case 11:
                    System.out.println("Insira o nome do Dev que visualizar perfil: ");
                    String nome = input.nextLine();
                    input.nextLine();

                    if(Modelo.buscarDevsPorNome(nome).isEmpty()) {
                        System.out.println("Não há devs com o nome " + nome);
                    } else {
                        Controlador.listarDevsPorNome(nome);
                        System.out.println("Insira o ID do Dev que deseja visualizar perfil: ");
                        int id = input.nextInt();

                        Controlador.vizualizarDev(id);
                    }
                    break;

                case 12:
                    flag = false;
                    break;
            }
        }

        System.exit(0);
    }
}
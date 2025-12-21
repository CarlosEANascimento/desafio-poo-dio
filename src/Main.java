import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        boolean flag = true;
        int option;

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
                System.out.print("Código da funcionalidade > ");
                option = input.nextInt();
                input.nextLine();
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

                case 2:
                    Controlador.listarBootcamps();
                    break;

                case 3:
                    System.out.println("Adicionar Curso/Mentoria em bootcamp");
                    break;

                case 4:
                    System.out.println("Remover Curso/Mentoria em bootcamp");
                    break;

                case 5:
                    System.out.println("Listar Curso/Mentoria de bootcamp");
                    break;

                case 6:
                    System.out.println("Cadastrar Dev");
                    break;

                case 7:
                    System.out.println("Excluir Dev");
                    break;

                case 8:
                    System.out.println("Listar Devs");
                    break;

                case 9:
                    System.out.println("Matricular Dev em Bootcamp");
                    break;

                case 10:
                    System.out.println("Remover Dev de Bootcamp");
                    break;

                case 11:
                    System.out.println("Visualizar Perfil de Dev");
                    break;

                case 12:
                    flag = false;
                    break;
            }
        }

        System.exit(0);
    }
}
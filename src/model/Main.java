package model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PortalRHService service = new PortalRHService();

        int opcao;

        do {
            System.out.println("Portal RH");
            System.out.println("1- Cadastrar Funcionario");
            System.out.println("2- Demitir Funcionario");
            System.out.println("3- Registrar Ponto");
            System.out.println("4- Listar Funcionarios");
            System.out.println("0- Sair");

            opcao = scanner.nextInt();

            switch (opcao){
                case 1:
                    System.out.println("ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.println("Cargo (1-Gerente, 2-Coordenador, 3-Analista, 4-Assistente,5-Estagiario ");
                    int tipo = scanner.nextInt();

                    Funcionario funcionario = null;

                    switch (tipo){
                        case 1 -> funcionario = new Gerente(id, nome);
                        case 2 -> funcionario = new Coordenador(id, nome);
                        case 3 -> funcionario = new Analista(id, nome);
                        case 4 -> funcionario = new Assistente(id, nome);
                        case 5 -> funcionario = new Estagiario(id, nome);
                        default -> System.out.println("Tipo inválido.");
                    }
                    if (funcionario != null){
                        service.adicionarFuncionario(funcionario);
                    }
                    break;


                case 2:
                    System.out.println("ID para demitir: ");
                    service.removerFuncionario(scanner.nextInt());
                    break;

                case 3:
                    System.out.println("ID do funcionario: ");
                    int idRegistro = scanner.nextInt();

                    System.out.println("Ano: ");
                    int ano = scanner.nextInt();

                    System.out.println("Mes: ");
                    int mes = scanner.nextInt();

                    System.out.println("Dia: ");
                    int dia = scanner.nextInt();

                    System.out.println("Horario de entrada: ");
                    int hEntrada = scanner.nextInt();

                    System.out.println("Horario de saida: ");
                    int hSaida = scanner.nextInt();

                    service.registrarPonto(
                            idRegistro,
                            LocalDate.of(ano, mes, dia),
                            LocalTime.of(hEntrada, 0),
                            LocalTime.of(hSaida, 0)
                    );
                    break;

                case 4:
                    service.listarFuncionarios();
                    break;

                case 0:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção incalida");
            }

        }while(opcao != 0);
        scanner.close();
    }
}

import Entidades.ContaBancaria;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean continuar = true;

        System.out.println("-------------Seja-benvindo(a) ao SanterBank-------------");
        System.out.println();
        System.out.print("Me informe o seu nome: ");
        String nome = sc.nextLine();
        System.out.print("Digite seu CPF (000.000.000-00): ");
        String cpf = sc.nextLine();
        System.out.print("Por fim, informe qual será o valor do depósito inicial: ");
        double depositoInicial = sc.nextDouble();
        System.out.println();

        ContaBancaria cb = new ContaBancaria(depositoInicial);

        System.out.println("Cadastro realizado com sucesso!! ");
        System.out.println();

        do {

            System.out.println("Menu de operações:");
            System.out.println("1. Consultar saldo.");
            System.out.println("2. Consultar cheque especial.");
            System.out.println("3. Depositar dinheiro.");
            System.out.println("4. Sacar dineiro.");
            System.out.println("5. Verificar se o chegue especial está em uso.");

            System.out.println();
            System.out.print("Digite o número correspondente a operação de interesse: ");
            int opcao = sc.nextInt();
            System.out.println("");

            switch (opcao) {

                case 1 -> cb.consultarSaldo();
                case 2 -> cb.consultarCheque();
                case 3 -> {

                    System.out.print("Digite o valor do depósito: ");

                    float depositos = sc.nextFloat();
                    cb.depositar(depositos);
                    cb.consultarSaldo();
                }

                case 4 -> {
                    System.out.print("Digite o valor que deseja sacar: ");

                    float saque = sc.nextFloat();
                    cb.sacar(saque);
                }
                case 5 -> {
                    cb.verificarCheque();
                }
                default -> System.out.println("Opção inválida.");

            }

            System.out.println(" ");
            System.out.println("Você deseja fazer uma nova movimentação? (SIM/NAO)");
            sc.nextLine();
            String decisao = sc.nextLine();


        if(decisao.equalsIgnoreCase("nao")) {
            continuar = false;
        }

        System.out.println(" ");

        }while(continuar == true);

        sc.close();


    }
}


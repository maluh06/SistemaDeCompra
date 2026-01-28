import Entities.Produto;

import javax.swing.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char opcao = 's';

        System.out.println("-----------------------------Seja bem-vindo(a) ao STORE AMERICAN!-----------------------------");
        System.out.println();

        System.out.print("Insira seu limite de crédito: ");
        double limite = Double.parseDouble(sc.next());

        Produto produto = new Produto(limite);

        do{
        System.out.println();
        System.out.print("Nome do produto: ");
        String nome = (sc.next());
        sc.nextLine();
        System.out.print("Preço do produto: ");
        double preco = Double.parseDouble(sc.nextLine());
        produto.Add(nome,preco);
        System.out.println();

        produto.Saldo(preco);

        System.out.print("Deseja continuar a compra? (S/N): ");
        opcao = sc.nextLine().charAt(0);

        }while(opcao == 's' || opcao == 'S');

        System.out.println();
        produto.ListarItens();
    }
}
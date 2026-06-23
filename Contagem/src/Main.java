import Entities.Produto;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {

        Produto produto = new Produto();
        LinkedList<Produto> list = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        int contagem = 0, quant;
        String nome;
        double preco;
        char prosseguir;

        System.out.println("------------------- Bem-vindo ao sistema de contagem -------------------");
        System.out.println("OBS: é necessário inserir, respectivamnete, o NOME, QUANTIDADE e PREÇO do produdo:");

        do{
            contagem++;
            System.out.printf("%d° produto: " , contagem);

            String prod = sc.nextLine();

            String[] vect = prod.split(" - ");
            nome = vect[0];
            quant = Integer.parseInt(vect[1]);
            preco = Double.parseDouble(vect[2]);

            list.add(new Produto(nome, quant, preco));

            System.out.println();
            System.out.print("Para continuar a contagem digite: p; para finalizar digite: f -> ");
            prosseguir = sc.next().charAt(0);
            sc.nextLine();

        } while(prosseguir == 'p' || prosseguir == 'P');

        FileWriter fw = new FileWriter("arquivo.txt");
        BufferedWriter bw = new BufferedWriter(fw);

        try{
            for(Produto x : list){
                bw.write(x.toString());
                bw.newLine();
            }

        }catch (Exception e){
            System.out.println("Erro: " + e.getMessage());
        }finally {
            if(bw != null){
            bw.close();
            }
        }

    }
}
package Entities;

import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;
import static java.lang.System.in;

public class Produto {

    @Getter @Setter
    String nome;
    @Getter @Setter
    double preco;
    @Getter @Setter
    double limite;
    List<Produto> produtos = new ArrayList<>();


    public Produto (String nome, double preco){
        this.nome = nome;
        this.preco = preco;
    }
    public Produto(double limite){
        this.limite = limite;
    }

    public void Add (String nome, double preco){
        produtos.add(new Produto(nome, preco));
    }

    public double Saldo(double preco){

        if(preco <= limite) {
           limite -= preco;
        }
        else{
            System.out.println("Saldo insuficiente!");
            System.out.println();
        }

        System.out.print("Saldo disponível: ");
        System.out.println(limite);
        return limite;

    }

    public void ListarItens(){

        if(produtos.size() != 0) {
            for (Produto x : produtos) {

                System.out.println(x.nome + " -  R$" + x.preco);
            }
        }
        else{
            System.out.println("Seu carrinho se encontra sem produtos!");
        }
    }
}

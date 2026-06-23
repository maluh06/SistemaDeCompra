package Entities;
import lombok.Setter;
import lombok.Getter;

import java.util.LinkedList;

public class Produto {

    @Getter @Setter
    public String Nome;
    @Getter @Setter
    public int Quant;
    @Getter @Setter
    public double Preco;

    public Produto(){}
    public Produto(String nome, int quant, double preco){
        Nome = nome;
        Quant = quant;
        Preco = preco;
    }

    public double TotalUni (){
        return Preco * (double) Quant;
    }

    @Override
    public String toString(){
        return  Nome + ": há " +Quant+ " unidades, " +Preco+ " reais cada. Ao total temos " + TotalUni() + " reais em estoque.";
    }

}

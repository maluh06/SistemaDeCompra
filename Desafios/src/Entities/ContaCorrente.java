package Entities;

import lombok.Getter;
import lombok.Setter;

public class ContaCorrente extends AbstractContaBancaria {

    @Getter @Setter
    private double ValorChegue;
    @Getter @Setter
    private double Gastado;

    public void Retirada(double retirar){

        if(retirar <= ValorChegue ) {
            // testar para ver se vai funcionar essa subtração, por não estarmos retornando ela(return)
            Gastado = ValorChegue -= retirar;
        }
        else {
            System.out.print("Valor de chegue especial insuficiente.");
        }
    }

//    public double APagar{
//        double taxa = Gastado* 0.2;
//        return setGastado(); += taxa;
//    }

//    public double Pagar(double valor){
//        return APagar - valor;
//    }
}
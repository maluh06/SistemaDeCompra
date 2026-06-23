package Entidades;
import lombok.Setter;
import lombok.Getter;

public class ContaBancaria {

    @Getter
    private double saldo;
    @Getter
    private double chequeEspecial;
    @Getter
    private double limiteCheque;

    public ContaBancaria(double saldo){
        this.saldo = saldo;

        if(saldo <= 500.00){
            chequeEspecial = 50.0;
        }
        else{
            chequeEspecial = saldo /2.0;
        }

        limiteCheque = saldo + chequeEspecial;
    }


    public void consultarSaldo(){
        System.out.print("O saldo atual é de R$" + limiteCheque);
    }

    public void consultarCheque(){

        System.out.println("O limite do cheque especial é de R$" + chequeEspecial);
        System.out.println("Ao total (cheque especial + saldo) você possui um crédito de R$" + limiteCheque);
    }

    public double depositar(double valorDeposito){

        return limiteCheque  += valorDeposito;

    }

    public void sacar(double valorSaque){

        if(valorSaque > limiteCheque){
            System.out.print("Saldo insuficiênte!\n");
            System.out.print("Saldo atual: R$" + limiteCheque + "\n");
        }

        else {
            limiteCheque -= valorSaque;
            System.out.print("Saldo atual: R$" + limiteCheque);
        }
    }

    public void verificarCheque(){
        if (chequeEspecial > limiteCheque){
            System.out.println("Você está usando seu cheque especial. Há disponível para uso R$" + limiteCheque);
        }
        else{
            System.out.println("O cheque especial não está em uso.");
        }
    }


}

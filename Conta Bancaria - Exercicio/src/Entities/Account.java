package Entities;

import lombok.Getter;
import lombok.Setter;

public class Account {
    @Getter @Setter
    private int number;
    @Getter @Setter
    private String holder;
    @Getter @Setter
    private double value;

     public Account(int number, String holder){
         this.number = number;
         this.holder = holder;
     }
    public Account(int number, String holder, double value){
        this.number = number;
        this.holder = holder;
        this.value = value;
    }

    public void Deposit(double deposit){
        value += deposit;
    }
    public void Withdraw (double withdraw){
         if(withdraw <= value) {
             value -= (withdraw+5.0);
         }
         else{
             System.out.println("Saldo insuficiente");
         }
    }

    @Override
    public String toString() {
        return "Account %d, Holder: %s, Balance: $ %.2f".formatted(number,holder,value);
    }
}

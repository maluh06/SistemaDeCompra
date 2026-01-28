import lombok.Getter;
import lombok.Setter;

public class Account {
    @Getter @Setter
    private int number;
    @Getter @Setter
    public String holder;
    @Getter @Setter
    public double balance;
    @Getter @Setter
    public double withdrawLimit;

    public Account(int number, String holder, double balance, double withdrawLimit){
        this.number = number;
        this.holder = holder;
        this.balance = balance;
        this.withdrawLimit = withdrawLimit;
    }
    public Account(){}

    public void Withdraw(double amount) {
        if (amount > withdrawLimit) {
            throw new DomainException("The amount exceeds withdraw limit.");
        }
        if(amount > balance){
            throw new DomainException("Not enough balance.");
        }
        else{
            balance -= amount;
            System.out.println("New balance: %.2f".formatted(balance));
        }
    }
}

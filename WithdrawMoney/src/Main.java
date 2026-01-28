import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Account account = new Account();

        try {
            System.out.println("Enter account data");
            System.out.print("Number: ");
            int number = Integer.parseInt(sc.nextLine());
            System.out.print("Holder: ");
            String holder = (sc.nextLine());
            System.out.print("Initial balance: ");
            double balance = Double.parseDouble(sc.nextLine());
            System.out.print("Withdraw limit: ");
            double withdraw = Double.parseDouble(sc.nextLine());
            account = new Account(number,holder,balance, withdraw);

            System.out.println();
            System.out.print("Enter amount for withdraw: ");
            double amount = Double.parseDouble(sc.nextLine());
            account.Withdraw(amount);

        } catch (RuntimeException e){
             System.out.println("Unexpection erro");
        }
        catch (DomainException e) {
            System.out.println("Error in reservation: " + e.getMessage());
        }    }
}

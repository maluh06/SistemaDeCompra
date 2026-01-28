import Entities.Account;

import java.util.Locale;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter account number: ");
        int number = Integer.parseInt(sc.nextLine());
        System.out.print("Enter account holder: ");
        String holder = sc.nextLine();

        Account account = new Account(number,holder);

        System.out.print("Is there na initial deposit (y/n)? ");
        char option = sc.nextLine().charAt(0);
        char optionMin = Character.toLowerCase(option);
        if(optionMin == 'y') {
           System.out.print("Enter initial deposit value: ");
           double value = Double.parseDouble(sc.nextLine());

           account = new Account(number,holder,value);
        }

        System.out.println("");
        System.out.println("Account data:");
        System.out.println(account);

        System.out.println("");
        System.out.print("Enter a deposit value: ");
        double deposit = Double.parseDouble(sc.nextLine());
        account.Deposit(deposit);
        System.out.println("Updated account data: ");
        System.out.println(account);

        System.out.println("");
        System.out.print("Enter a withdraw value: ");
        double withdraw = Double.parseDouble(sc.nextLine());
        account.Withdraw(withdraw);
        System.out.print("Updated account data: ");
        System.out.println(account);
    }
}
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        WorkerLevel workerLevel = new WorkerLevel();

         System.out.print("Enter department's name: ");
         String department = sc.nextLine();

        System.out.println("");
        System.out.println("Enter worker data:");
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Level: ");
        String level = sc.nextLine();
        workerLevel.valueof(level);
        




    }
}
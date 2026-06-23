import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       //Primeiro exercicio

        int mutiplicacao = 0;

        System.out.println("-------Primeiro exercicio-------");
        System.out.print("Insira um valor qualquer: ");
        int radomNumber = sc.nextInt();

        System.out.printf("Segue a taduada de %s:\n", radomNumber);

        for(int i =1; i <=10; i++){
            mutiplicacao = i * radomNumber;
            System.out.printf("%s x %s = %s\n", i, radomNumber, mutiplicacao);
        }
        System.out.println(" ");

        //Segundo exercicio
        System.out.println("-------Segundo exercicio-------");
        System.out.print("Digite sua altura: ");
        double altura = sc.nextDouble();
        System.out.print("Digite seu peso: ");
        double peso = sc.nextDouble();

        double imc = peso/(altura*altura);

        if(imc <= 18.5){
            System.out.print("Abaixo do peso");
        }
        else if(imc < 29.9){
            System.out.print("Levemente acima do peso");
        }
        else if(imc < 34.9){
            System.out.print("Obesidade grau I");
        }
        else if(imc < 24.9){
            System.out.print("Peso ideal");
        }
        else if(imc < 39.9){
            System.out.print("Obesidade grau II");
        }
        else if(imc > 40.0){
            System.out.print("Obesidade grau III (Mobida)");
        }

        System.out.println(" ");

        //Terceiro exercicio
        System.out.println("-------Terceiro exercicio-------");
        System.out.print("Insira o primeiro valor: ");
        int primero = sc.nextInt();
        System.out.print("Insira o segundo valor: ");
        int segundo = sc.nextInt();

        System.out.println("Você deseja ver o intervalo de valores impares (i) ou pares (p)?");
        char escolha = sc.next().charAt(0);

        var par = new ArrayList<Integer>();
        var impar = new ArrayList<Integer>();

            for (int i = primero + 1; i < segundo; i++){
                var ternario = (i%2==0)? par.add(i) : impar.add(i);
        }

            if(escolha == 'p'){
                for(var x : par){
                    System.out.print(x + " - ");
                }
            }
            else{
                for(var x : impar){
                    System.out.print(x + " - ");
                }
            }

        System.out.println(" ");

        //Quarto exercicio
        System.out.println("-------Quarto exercicio-------");
        System.out.print("Insira um valor: ");
        int primeroValor = sc.nextInt();
        int radom, resto;

        while(true){
            System.out.print("Digite qualquer número: ");
            radom = sc.nextInt();

            if(radom < primeroValor){
                System.out.printf("Número menor que %s.\n", primeroValor);
                System.out.println(" ");
                continue;
            }

            resto = radom % primeroValor;

            if(resto != 0){
                System.out.println("O resto é diferente de 0.");
                break;
            }
            else{
                System.out.println("O resto é igual á 0.");
                System.out.println(" ");
            }

        }
    }
}
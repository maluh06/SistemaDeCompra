import Modelos.Product;
import Modelos.paymente;
import Modelos.service;

import javax.sound.midi.SysexMessage;
import javax.swing.text.DateFormatter;
import java.lang.reflect.Array;
import java.text.DateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Main {
    public static void main(String[] args) {

       /* Scanner sc = new Scanner(System.in);

        System.out.print("Digite o código de acesso: ");
        int código = Integer.parseInt(sc.nextLine());

        System.out.print("Digite o nível de permissão: ");
        int nivel = Integer.parseInt(sc.nextLine());

        System.out.println();
        sc.close();

        boolean codivoValido = (código == 2023);
        boolean nivelValido = (nivel == 1 || nivel == 2 || nivel == 3);

        if(codivoValido && nivelValido){
            System.out.println("Acesso permitido. Bem-vindo ao sistema!");
        }
        else{
            if(!codivoValido & !nivelValido){
                System.out.println("Acesso negado. Informações inválidas");
            }
            if (!nivelValido){
                System.out.println("Acesso negado. Nível de permissão inválido");
            }
            else{
                System.out.println("Acesso negado. Código de acesso inválido");
            }
        }


        Scanner sc = new Scanner(System.in);
        String informes = null;

        List<String> nomes = new ArrayList<>();

        do {
            System.out.print("Digite o nome do convidado (ou 'ver' para visualizar a lista, 'sair' para terminar): ");
             informes = sc.nextLine();

            if (informes.equalsIgnoreCase("ver")) {
                System.out.print("Lista atualizada de convidados: [");
                for (String x : nomes) {
                    System.out.print("%s, ".formatted(x));
                }
                System.out.println("]");
                System.out.println("");
            }
            else if (informes.equalsIgnoreCase("fim")) {
                break;
            }
            else {
                for (String y : nomes) {
                    if (y.equalsIgnoreCase(informes)) {
                        System.out.println("O nome ana já está na lista de convidados.");
                        System.out.println();
                    } else {
                        nomes.add(informes);
                        System.out.println("%s foi adicionado à lista de convidados.".formatted(informes));
                        System.out.println();
                    }
                }
            }
        }while(!informes.equals("fim"));


            Scanner sc = new Scanner(System.in);

            System.out.print("Insira a data inicial do projeto: ");
            DateTimeFormatter formt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate dataInicial = LocalDate.parse(sc.nextLine(), formt);

            System.out.print("Insira o prazo em dias: ");
            int prazo = Integer.parseInt(sc.nextLine());

            LocalDate datafinal = (dataInicial.plusDays(prazo));
            LocalDate datafinalformt = LocalDate.parse(datafinal.format(formt));
            System.out.println("Data de entrega do projeto: " + datafinalformt);

         Scanner sc = new Scanner(System.in);
         DateTimeFormatter formt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

         System.out.print("Insira o vencimento original: ");
;        LocalDate dataVencimento = LocalDate.parse(sc.nextLine(),formt);

        System.out.println();
        System.out.print("Adicione o adiantamento: ");
        int mes = Integer.parseInt(sc.nextLine());

        System.out.println();
        LocalDate dataAdiantamento = (dataVencimento.plusMonths(mes));
        System.out.print("Nova data de vencimento: "+ dataAdiantamento.format(formt));


        LocalDate dataEvento = LocalDate.of(2025,03,10);
        LocalDate dataAtual = LocalDate.now();
        DateTimeFormatter formt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("Data do evento: " + dataEvento.format(formt));
        System.out.println("Data atual: " + dataAtual.format(formt));

        boolean comparacao = dataAtual.isAfter(dataEvento);

        if(comparacao == false){
            System.out.println("Ainda está por vir.");
        } else{
            System.out.println("Já ocorreu.");
        }


        Scanner sc = new Scanner(System.in);
        DateTimeFormatter formt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.print("Insira a data de vencimento: ");
        LocalDate vencimento = LocalDate.parse(sc.nextLine(), formt);
        System.out.print("Insira o período de antecedência: ");
        int antecedencia = Integer.parseInt(sc.nextLine());

        LocalDate lembrete = vencimento.minusDays(antecedencia);
        System.out.println("Data do lembrete: " + lembrete.format(formt));
*/

        Scanner sc = new Scanner(System.in);
        LocalDate agora = LocalDate.now();
        ZoneId fuso = ZoneId.of("Asia/Tokyo");

        ZonedDateTime horario = ZonedDateTime.of(agora,fuso);




    }
}
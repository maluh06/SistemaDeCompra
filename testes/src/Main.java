import Modelos.Product;
import Modelos.paymente;
import Modelos.service;

import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Product p2 = new paymente();
        paymente p1 = new paymente();
        Product p5 = new service();
        service p4 = new service();

        p4.processar();
        p5.processar();
        p1.processar();
        p2.processar();
    }
}
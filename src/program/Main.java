package program;

import entities.Bill;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Bill person = new Bill();

        System.out.print("Sexo: ");
        person.gender = Character.toUpperCase(sc.next().charAt(0));
        System.out.print("Quantidade de cerveja: ");
        person.beer = sc.nextInt();
        System.out.print("Quantidade de refrigerantes: ");
        person.softDrink = sc.nextInt();
        System.out.print("Quantidade de espetinhos: ");
        person.barbecue = sc.nextInt();
        System.out.println();

        System.out.println("RELATÓRIO:");
        System.out.println("Consumo = R$" + String.format("%.2f",person.feeding()));
        if (person.couver() > 0) {
            System.out.println("Couvert = R$" + String.format("%.2f", person.couver()));
        }
        else {
            System.out.println("Insento de Couvert");
        }
        System.out.println("Ingresso = R$" + String.format("%.2f",person.ticket()));

        System.out.println();
        System.out.print("Valor a pagar = R$" + String.format("%.2f",person.total()));

        sc.close();
    }
}
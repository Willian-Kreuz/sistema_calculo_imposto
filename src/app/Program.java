package app;

import entities.Company;
import entities.Individual;
import entities.TaxPayer;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Sistema de Cálculo de Impostos para Contribuintes!");
        System.out.println();

        System.out.print("Insira o número de Contribuíntes: ");
        int n = sc.nextInt();
        sc.nextLine();

        List<TaxPayer> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.println("Digite os dados do " + (i + 1) + "º contribuinte:");

            System.out.print("Código de validação: Pessoa Física ou Jurídica (f/j)? ");
            char option = sc.next().charAt(0);
            sc.nextLine();

            System.out.print("Nome: ");
            String nome = sc.nextLine();
            System.out.print("Renda Anual: ");
            double renda = sc.nextDouble();

            if (option == 'f') {
                System.out.print("Despesas com saúde: ");
                double saude = sc.nextDouble();
                list.add(new Individual(nome, renda, saude));
            } else {
                System.out.print("Número de funcionários: ");
                int funcionarios = sc.nextInt();
                list.add(new Company(nome, renda, funcionarios));
            }
        }

        System.out.println();
        System.out.println("Impostos pagos: ");
        double totalImposto = 0.0;

        for (TaxPayer taxa : list) {
            System.out.println(taxa);
            totalImposto += taxa.tax();
        }

        System.out.printf("Total de taxas pagas: R$ %.2f%n", totalImposto);
    }


}
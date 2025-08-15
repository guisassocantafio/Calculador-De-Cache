package com.calculadoracache;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Calculadora de Cachê DJ ===");

        System.out.print("Distância até o evento (km): ");
        double distancia = sc.nextDouble();

        System.out.print("Consumo de combustível médio (km/L): ");
        double consumoCombustivel = sc.nextDouble();

        System.out.print("Valor do litro de combustível: ");
        double custoCombustivel = sc.nextDouble();

        System.out.print("Horas tocando: ");
        double horasTocando = sc.nextDouble();

        System.out.print("Valor da sua hora de trabalho: R$ ");
        double valorHora = sc.nextDouble();

        System.out.print("Custo extra (alimentação, hospedagem, etc.): R$ ");
        double custoExtra = sc.nextDouble();

        System.out.print("Margem de lucro desejada (%): ");
        double margemLucro = sc.nextDouble();

        //Calculos

        double valorTransporte = (distancia / consumoCombustivel) * custoCombustivel;
        double valorTrabalho = horasTocando * valorHora;
        double valorTotal = valorTransporte + valorTrabalho + custoExtra;
        double custoTotal = valorTransporte + custoExtra;

        double cacheMin = valorTotal;
        double cacheIdeal = valorTotal * (1 + margemLucro / 100);
        double lucroMin = cacheMin - custoExtra;
        double lucroIdeal = cacheIdeal - custoExtra;

        System.out.println("\n--- Resultado ---");
        System.out.printf("Custo total: R$ %.2f%n", custoTotal);
        System.out.printf("Cachê mínimo sugerido: R$ %.2f%n", cacheMin);
        System.out.printf("Cachê ideal (%.0f%% lucro): R$ %.2f%n", margemLucro, cacheIdeal);
        System.out.printf("Lucro mínimo: R$ %.2f%n", lucroMin);
        System.out.printf("Lucro ideal (%.0f%% lucro): R$ %.2f%n", margemLucro, lucroIdeal);
    }
}

package pctExemplo02;

import java.util.Scanner;

public class Ex02 {

	public static void main(String[] args) {
		Scanner receba = new Scanner(System.in);

        double altura;
        double peso;
        double IMC;

        System.out.println("Digite seu peso (kg): ");
        peso = receba.nextDouble();

        System.out.println("Digite sua altura (em metros, ex: 1,70): ");
        altura = receba.nextDouble();

        IMC = peso / (altura * altura);

        System.out.printf("Seu IMC é: %.2f%n", IMC);

        if (IMC < 18.5) {
            System.out.println("Abaixo do peso");
        } else if (IMC < 25) {
            System.out.println("Peso normal");
        } else if (IMC < 30) {
            System.out.println("Sobrepeso");
        } else if (IMC < 40) {
            System.out.println("Obesidade");
        } else {
            System.out.println("Obesidade mórbida");
        }

        receba.close();

	}

}

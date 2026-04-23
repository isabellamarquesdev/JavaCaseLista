package pctExemplo09;

import java.util.Scanner;

public class Ex09 {

	public static void main(String[] args) {
		Scanner receba = new Scanner(System.in);
		int num;
		System.out.println("Digite um número");
		 num = receba.nextInt();
		 
		if (num >=10 && num<=50) {
			System.out.println("Dentro do intervalo");
		} else {
			System.out.println("Fora do intervalo");
		}

	}

}

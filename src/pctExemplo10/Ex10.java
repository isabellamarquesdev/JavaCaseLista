package pctExemplo10;

import java.util.Scanner;

public class Ex10 {

	public static void main(String[] args) {
		Scanner receba = new Scanner(System.in);
		int num;
		System.out.println("Informe seu IMC");
		num = receba.nextInt();
		
		if (num < 18 ) {
			System.out.println("Magro");
		} else if (num > 18 && num < 25) {
			System.out.println("Normal");
		} else if (num > 25 ) {
			System.out.println("Acima do peso");
		}
	}

}

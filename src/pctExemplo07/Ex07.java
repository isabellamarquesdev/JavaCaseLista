package pctExemplo07;

import java.util.Scanner;

public class Ex07 {

	public static void main(String[] args) {
		Scanner receba = new Scanner(System.in);	
		int num;
		System.out.println("Informe o valor da sua compra");
		num = receba.nextInt();
		
		if ( num > 100) {
			System.out.println("Você recebeu 10 % de desconto, o total da sua compra é: " + num * 0.90);
		} else {
			System.out.println("O valor da sua compra é " + num );
		
		}
	}

}
 
package pctExemplo12;

import java.util.Scanner;

public class Ex12 {

	public static void main(String[] args) {
		Scanner receba= new Scanner (System.in);
		int num;
		System.out.println("Digite um número");
		num = receba.nextInt();
		
		if (num/3 == 0 && num/5 == 0) {
			System.out.println(num + "é múltiplo de 3 e 5");
		
		} else if (num/3 == 0 && num/5 != 0) {
			System.out.println(num + "é multiplo de 3");
		
		} else if (num/3 != 0 && num/5 == 0) {
			System.out.println("É multiplo de 5");
		}else 
			System.out.println("Não é múltiplo de nenhum");
		
		receba.close ();
	}

}

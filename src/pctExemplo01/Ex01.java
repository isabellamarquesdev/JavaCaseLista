package pctExemplo01;

import java.util.Scanner;

public class Ex01 {

	public static void main(String[] args) {
		
			Scanner receba = new Scanner (System.in);
			System.out.println("Digite um número");
			int num;
			num = receba.nextInt();
			
			if (num % 10 == 0) {
				System.out.println("Seu número é divisível por 10, 5, e 2");
			}else if(num % 5 == 0) {
				System.out.println("Seu número é divisível por 5");			
			}else if(num % 2  == 0) {
				System.out.println("Seu número é divisível por 2");	
			}else {
				System.out.println("Seu número não é divisível por nenhum dos números 10, 5 e 2");	

	}

	}
}

package pctExemplo06;

import java.util.Scanner;

public class Ex06 {

		public static void main(String[] args) {
			Scanner receba = new Scanner(System.in);
			
			System.out.println("Digite um número");
			int n1 = receba.nextInt();
			
			System.out.println("Digite outro número");
			int n2 = receba.nextInt();
			
			System.out.println("Escolha uma das operações abaixo");
			System.out.println("1- +");
			System.out.println("2- -");
			System.out.println("3- /");
			System.out.println("4- *");
			int optionnum = receba.nextInt();
			
			switch (optionnum) {
			case 1: System.out.println("O resultado da sua soma é "+ (n1+n2));
			case 2 : System.out.println("O resultado da sua subtração é " + (n1-n2));
			case 3 : System.out.println("O resultado da sua divisão é " + (n1/n2));
			case 4 : System.out.println("O resultado da sua multiplicação é " + (n1*n2));
			
			receba.close();
			
			}
			
			}
			

}

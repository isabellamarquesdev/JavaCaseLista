package pctExemplo13;

import java.util.Scanner;

public class Ex13 {

	public static void main(String[] args) {
		Scanner receba = new Scanner(System.in);
		int a = receba.nextInt();
		int b = receba.nextInt();
		int c = receba.nextInt(); 
		
		System.out.println("Digite o lado A do seu triângulo");
	
		
		System.out.println("Digite o lado B do seu triângulo");
		
		System.out.println("Digite o lado C do seu triângulo");
	   
	    
		String tipo = (a == b && b == c) ? "Equilátero"
	             : (a == b || a == c || b == c) ? "Isósceles"
	             : "Escaleno";

	System.out.println("Seu triângulo é : " + tipo);
	    receba.close();
	}
	
}



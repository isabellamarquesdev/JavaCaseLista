package pctExemplo04;

import java.util.Scanner;

public class Ex04 {

	public static void main(String[] args) {
		Scanner receba = new Scanner (System.in);
		int caloriasprato = 0;
		int totaldecalorias;
		System.out.println("Menu dos pratos principais");
		System.out.println("1-Vegetariano");
		System.out.println("2-Peixe");
		System.out.println("3-Frango");
		System.out.println("4-Carne");
		System.out.println("Informe seu prato principal");
		int optionprato = receba.nextInt();
		
		switch (optionprato) {
	     case 1:
	    	 System.out.println("O seu prato tem 180 cal");
	    	break;
	     case 2:
	    	 System.out.println("O seu prato tem 230 cal");
	    	break;
	     case 3:
	    	 System.out.println("O seu prato tem 250 cal");
	    	break;
	     case 4:
	    	 System.out.println("O seu prato tem 350 cal");
	    	break;
	    	default : 
	    		System.out.println("Não reconhecemos esse prato");
	     }
		
		int caloriasdoce= +0;
		System.out.println("\nMenu de sobremesas");
		System.out.println("1-Abacaxi");
		System.out.println("2-Sorvete diet");
		System.out.println("3-Mouse diet");
		System.out.println("4- Mouse chocolate");
		System.out.println("Informe sua sobremesa");
		int optiondoce = receba.nextInt();
		
		switch (optiondoce) {
	     case 1:
	    	 System.out.println("A sua sobremesa tem 75 cal");
	    	break;
	     case 2:
	    	 System.out.println("A sua sobremesa tem 110 cal");
	    	break;
	     case 3:
	    	 System.out.println("A sua sobremesa tem 170 cal");
	    	break;
	     case 4:
	    	 System.out.println("A sua sobremesa tem 200 cal");
	    	break;
	    	default : 
	    		System.out.println("Não reconhecemos essa sobremesa");
	     }
	     
		
		int caloriasbebida= +0;
		System.out.println("\nMenu de bebidas");
		System.out.println("1-Chá");
		System.out.println("2-Suco de Laranja");
		System.out.println("3-Suco de limão");
		System.out.println("4-Refrigerante diet");
		System.out.println("Informe sua bebida");
		int optionbebida = receba.nextInt();
		
		switch (optionbebida) {
	     case 1:
	    	 System.out.println("A sua bebida tem 20 cal");
	    	break;
	     case 2:
	    	 System.out.println("A sua bebida tem 70 cal");
	    	break;
	     case 3:
	    	 System.out.println("A sua bebida tem 100 cal");
	    	break;
	     case 4:
	    	 System.out.println("A sua bebida tem 65 cal");
	    	break;
	    	default : 
	    		System.out.println("Não reconhecemos essa sobremesa");
	     }
		
		totaldecalorias = caloriasprato + caloriasdoce + caloriasbebida;
		System.out.println("Total de calorias : " + totaldecalorias);
	     receba.close();

	}

}

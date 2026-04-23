package pctExemplo11;

import java.util.Scanner;

public class Ex11 {

	public static void main(String[] args) {
    Scanner receba = new Scanner (System.in);
    int num;
    double deposito;
    System.out.println("Menu");
    System.out.println("1- Ver saldo");
    System.out.println("2- Depositar");
    System.out.println("3- Sair");
    int option = receba.nextInt();
    
    switch (option) {
        case 1: System.out.println("O seu saldo é R$ 1300");
        break;
        
        case 2: System.out.println("Quanto você quer depositar?");
        deposito = receba.nextDouble();
        System.out.println("Voce depositou " + deposito + "reais");
        break;
        
        case 3: System.out.println("Você saiu");
        break;
    

    
    }
	}

}

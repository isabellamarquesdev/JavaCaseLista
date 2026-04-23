package pctExemplo03;

import java.util.Scanner;

public class Ex03 {

	public static void main(String[] args) {
		Scanner receba = new Scanner (System.in);
		double saldo;
		double credito = 0;
		
		System.out.println("Digite o saldo médio durante o ano");
				saldo = receba.nextDouble();
				
				if (saldo <= 500) {
					credito = 0;
				} else if (saldo <= 1000) {
					credito = saldo * 0.30;
				} else if ( saldo <= 3000) {
					credito = saldo * 0.40;
				} else {
					credito = saldo * 0.50;
				}
				System.out.println("Saldo médio : R$ " + saldo);
				System.out.println("Valor do crédito: R$ " + credito);
				
				receba.close();
	}

}

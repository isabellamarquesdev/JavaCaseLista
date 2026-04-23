package pctExemplo14;

import java.util.Scanner;

public class Ex14 {

	public static void main(String[] args) {
		Scanner receba = new Scanner (System.in);
		double valorUnitario;
		int quantidade;
		double ipi;
		double totalSemImposto;
		double totalComImposto;
		
		System.out.println("Digite o valor unitário do produto:");
		valorUnitario = receba.nextDouble();
		
		System.out.println("Digite a quantidade");
		quantidade = receba.nextInt();
		
		System.out.println("Digite o percentual de IPI (%)");
		ipi = receba.nextDouble();
		
		totalSemImposto = valorUnitario * quantidade;
		totalComImposto = totalSemImposto + (totalSemImposto * ipi/ 100);
		receba.close();
		
	}

}

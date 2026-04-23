package pctExemplo08;

import java.util.Scanner;

public class Ex08 {

	public static void main(String[] args) {
		Scanner receba = new Scanner(System.in);
		String usuário;
		int senha;
		System.out.println("Informe seu usuário");
		usuário = receba.next();
		System.out.println("Informe sua senha");
		senha = receba.nextInt();
		
		if (usuário == "admin" && senha == 123) {
			System.out.println("Acesso permitido");
			} else {
				System.out.println("Acesso negado");
			}
	}

}
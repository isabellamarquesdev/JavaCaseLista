package pctExemplo05;

import java.util.Scanner;

public class Exemplo05 {

	public static void main(String[] args) {
		Scanner receba = new Scanner(System.in);
		System.out.println("Escolha um número de 1 a 7");
		int option = receba.nextInt();
		
		switch (option) {
		case 1: System.out.println("Dia útil, segunda feira");
		        break;
		case 2: System.out.println("Dia útil, terça feira");
		        break;
		case 3: System.out.println("Dia útil, quarta feira");
                break;
        case 4: System.out.println("Dia útil, quinta feira");
                break;
        case 5: System.out.println("Dia útil, sexta feira");
                break;
        case 6: System.out.println("Dia não útil,sábado");
                break;
        case 7: System.out.println("Dia não útil, domingo");
                break;
          
		}
		receba.close();
	}
}

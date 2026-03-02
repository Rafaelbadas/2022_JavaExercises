//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex17 {
	public static void main (String[] args) {
		String rept = "S";
		boolean verdade = true;
		do{
		Scanner ler = new Scanner(System.in);
		System.out.println("Nota da primeira avaliação: ");
		int avali1 = ler.nextInt();
		System.out.println("Nota da segunda avaliação: ");
		int avali2 = ler.nextInt();
		if(avali1 < 0 || avali1 > 10 || avali2 < 0 || avali2 > 10){
			do{
				System.out.println("Digite as notas corretas: ");
				verdade = false;
				System.out.println("Nota da primeira avaliação: ");
				avali1 = ler.nextInt();
				System.out.println("Nota da segunda avaliação: ");
				avali2 = ler.nextInt();
				if(avali1 < 0 || avali1 > 10 || avali2 < 0 || avali2 > 10){
					verdade = false;
				}
				else{
					verdade = true;
				}
			}while(verdade == false);
		}
		int media = (avali1+avali2)/2;
		System.out.println("A média aritmética do aluno é: " + media);
		System.out.println("Deseja novo cálculo? (S/N)");
		ler.nextLine();
		rept = ler.nextLine();
		}while(rept.equalsIgnoreCase("s"));
	}
}


//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex6{
	public static void main(String[] args){
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite uma frase: ");
		String frase = ler.nextLine();
		System.out.println("Digite o caractere a ser contado: ");
		char letr = ler.next().charAt(0);
		int cont = 0;
		for(int i = 0;i< frase.length();i++){
			int letrmai = (int) letr;
			if((int) letr >= 97 && letr <= 122){
				letrmai = letr - 32;
			}else
			if((int) letr <= 90 && letr >= 65){
				letrmai = letr + 32;
			}
			if(frase.charAt(i) == letr || frase.charAt(i) == (char) letrmai){
				cont++;
			}
		}
		System.out.print("A frase é: " + frase + "\nE a quantidade de "+letr+"'s é: " + cont);
	}
}

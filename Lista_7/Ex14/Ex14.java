//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex14{
	public static void main(String[] args){
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite uma frase: ");
		String frase = ler.nextLine();
		System.out.println("Digite o caractere a ser substituído: ");
		char letr = ler.next().charAt(0);
		System.out.print("A frase é: " + frase + "\nA frase com o caracter substituído é: " +frase.replace(letr,'*'));
	}
}

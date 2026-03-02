//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex5{
	public static void main(String[] args){
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite uma frase, sera contada a quantidade de a's: ");
		String frase = ler.nextLine();
		int cont = 0;
		for(int i = 0;i< frase.length();i++){
			if(frase.charAt(i) == 'a'  || frase.charAt(i) == 'A'){
				cont++;
			}
		}
		System.out.print("A frase é: " + frase + "\nE a quantidade de a's é: " + cont);
	}
}

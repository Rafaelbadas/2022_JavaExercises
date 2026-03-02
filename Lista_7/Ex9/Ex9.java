//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex9{
	public static void main(String[] args){
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite uma frase, sera contada a quantidade de espaços: ");
		String frase = ler.nextLine();
		int cont = 0;
		for(int i = 0;i< frase.length();i++){
			if(frase.charAt(i) == ' '){
				cont++;
			}
		}
		System.out.print("A frase é: " + frase + "\nE a quantidade de espaços é: " + cont);
	}
}

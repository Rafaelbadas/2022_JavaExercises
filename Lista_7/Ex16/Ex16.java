//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex16{
	public static void main(String[] args){
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite uma frase, sera contada a quantidade de espaços: ");
		String frase = ler.nextLine();
		int cont = 0;
		for(int i = 0;i< frase.length();i++){
			if( (int) frase.charAt(i) < 65 || (int) frase.charAt(i) >90){
				cont++;
			}
		}
		System.out.printf("A frase: " + frase + (cont == 0 ? " são so letras maiúsculas!" : " tem letras minúsculas") );
	}
}

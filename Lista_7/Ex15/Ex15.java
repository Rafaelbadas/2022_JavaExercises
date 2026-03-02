//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex15{
	public static void main(String[] args){
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite uma frase, sera contada a quantidade de espaços: ");
		String frase = ler.nextLine();
		boolean verifnum = false;
		int cont = 0;
		for(int i = 0;i< frase.length();i++){
			if( (int) frase.charAt(i) >= 48 && (int) frase.charAt(i) <= 57 ){
				verifnum = true;
				}
			}
		System.out.printf("A frase: " + frase + (verifnum == true ? " tem números!" : " não tem números") );
	}
}

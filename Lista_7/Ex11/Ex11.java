//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex11{
	public static void main(String[] args){
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite uma frase, sera contada a quantidade de espaços: ");
		String frase = ler.nextLine();
		int contnum = 0;
		int cont = 0;
		for(int j = 48; j<=122; j++){
			char valletr = (char)j;
			if(j <= 57){
				for(int i = 0;i< frase.length();i++){
					if(frase.charAt(i) == valletr){
						contnum++;
					}
				}
			}else 
			if(j >= 65 && j <= 90 || j >= 97 && j<=122){
				for(int i = 0;i< frase.length();i++){
					if(frase.charAt(i) == valletr){
						cont++;
					}
				}	
			}

		}
		System.out.print("A frase é: " + frase + "\nA quantidade de letras do alfabeto é: " + cont +
		"\nA quantidade de números na frase é: " + contnum);
	}
}

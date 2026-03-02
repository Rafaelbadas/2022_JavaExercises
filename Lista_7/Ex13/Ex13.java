//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex13{
	public static void main(String[] args){
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite uma frase, sera contada a quantidade de espaços: ");
		String frase = ler.nextLine();
		int cont = 0;
		for(int j = 65; j<=122; j++){
			char valletr = (char)j;
			if(j != 65 && j != 97 && j != 69 && j != 101 && j != 73 && j != 105 && j != 79 && j != 111 && j != 85 && j != 117){
				for(int i = 0;i< frase.length();i++){
					if(frase.charAt(i) == valletr){
						cont++;
					}
				}
			}
		}
		System.out.print("A frase é: " + frase + "\nA quantidade de letras do alfabeto é: " + cont);
	}
}

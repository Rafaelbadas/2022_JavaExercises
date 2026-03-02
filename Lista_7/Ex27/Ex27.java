//Rafael Augsto Sabino da Silva
import java.util.Scanner;
public class Ex27 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite uma palavra: ");
		String palavra = ler.nextLine();
		System.out.println("Digite outra palavra: ");
		String palavra2 = ler.nextLine();
		palavra = palavra.trim();
		palavra2 = palavra2.trim();
		String concate = "";
		if(palavra.length() != palavra2.length()){
			do{
				System.out.println("Erro! Entradas de tamanhos diferentes. Digite uma nova palavra: ");
				palavra = ler.nextLine();
				System.out.println("Digite outra palavra: ");
				palavra2 = ler.nextLine();
			}while(palavra.length() != palavra2.length());
		}
		if(palavra.length() == palavra2.length()){
			for(int i=0;i<palavra.length();i++){
				concate += palavra.charAt(i);
				concate += palavra2.charAt(i);
			}
		}
		System.out.println(concate);
	}
}


//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex19{
	public static void main(String[] args){
		Scanner ler = new Scanner(System.in);
		System.out.print("Digite uma palavra: ");
		String palav = ler.nextLine();
		boolean palind = true;
		for(int i = 0;(i < palav.length() && palind == true);i++){
			if(palav.charAt(i) != palav.charAt(palav.length() - i - 1) || palav.charAt(i) == ' '){
				palind = false;
			}
		}
		System.out.print("A palavra digitada" + (palind ? " é palindroma" : " não é palindroma"));
	}
}

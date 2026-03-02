//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex20{
	public static void main(String[] args){
		Scanner ler = new Scanner(System.in);
		System.out.print("Digite uma palavra: ");
		String palav = ler.nextLine();
		int cont = 1;
		int indc = 0;
		boolean veria = false;
		boolean outro = false;
		boolean outr2 = false;
		for(int i = 0;i < palav.length() ;i++){
			for(int j = 65; j<=122; j++){
				if(palav.charAt(i) == (char) j){
					if(cont == 0){
						cont++;
					}
					outr2 = true;
					continue;
				}else 
				if(palav.charAt(i) == ' ' && outro == false){
					if(outr2 == false){
						cont = 0;
					}
					outro = true;
				}
			}
			if(palav.charAt(i) == ' ' && cont != 0 && outr2 == true){
				cont++;
				outr2 = false;
			}
		}
		int forlas = palav.length();
		if(palav.charAt(forlas-1) == ' ' && cont != 0){
			veria = false;
		}
		else{
			veria = true;
		}
		if(veria == false){
			cont--;
		}
		System.out.print("A quantidade de palavras é: " + cont);
	}
}

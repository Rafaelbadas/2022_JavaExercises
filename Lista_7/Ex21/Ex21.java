//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex21{
	public static void main(String[] args){
		Scanner ler = new Scanner(System.in);
		System.out.print("Digite uma palavra: ");
		String palav = ler.nextLine();
		String frasconc = "";
		String eusla = "";
		char letr = ' ';
		int limita1 = 0;
		int limita2 = 0;
		boolean quebr = false;
		boolean quebr2 = false;
		do{
			for(int k = limita1;k<palav.length();k++){
				if(palav.charAt(k) == ' ' && quebr == false){
					limita1++;
					limita2++;
					quebr2 = true;
				}else
				if(palav.charAt(k) != ' '){
					quebr = true;
					limita2++;
					quebr2 = false;
				}
				if(palav.charAt(k) == ' ' && quebr == true){
					quebr = false;
					break;
				}

			}
			for(int l=limita1;l<limita2;l++){
				if(palav.charAt(l)!=' '){
					for(int j = 65; j<=122; j++){
						if(palav.charAt(l) == (char) j){
							letr = palav.charAt(l);
							eusla += letr;
						}
					}
				}
				else{
					continue;
				}
			}
			String temp = palav.substring(limita1,limita2);
			if(eusla.equals(temp)){
				if(quebr2 == false){
					frasconc += eusla +"\n";
				}
				eusla = "";	
				limita1 = limita2;
			}
		}while(limita1!= palav.length());
		System.out.print("\nAs palavras são: " + frasconc);
	}
}

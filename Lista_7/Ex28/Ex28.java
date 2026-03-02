//Rafael Augsto Sabino da Silva
import java.util.Scanner;
public class Ex28 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite uma palavra: ");
		String frase = ler.nextLine();
		frase = frase.trim();
		String dobrada = "";
		int somimp = 1;
		char apenasse = ' ';
		boolean verf = false;
		if(frase.length()-2 <= 0){
			if(frase.length() == 2){
				frase = frase + apenasse;
			}
			if(frase.length() == 1){
				apenasse = ' ';
				frase = frase + apenasse + apenasse;
			}
		}
		if((frase.length()-2)%2 == 0){
			frase = frase.trim();
			for(int i=0;i<frase.length()/2;i++){
				dobrada += frase.charAt(i);
				if(frase.charAt((frase.length()-somimp)-i) == ' '){
					if(((frase.length()-somimp)-i) == frase.length()/2){
						somimp--;
					}
					somimp++;
					verf = true;
				}
				dobrada += frase.charAt((frase.length()-somimp)-i);
			}
		}
		else
		{
			if(frase.length() != 1){
				frase.trim();
			}
			for(int i=0;i<frase.length()/2;i++){
				dobrada += frase.charAt(i);
				if(frase.charAt((frase.length()-somimp)-i) == ' '){
					if(((frase.length()-somimp)-i) == frase.length()/2){
						somimp--;
					}
					somimp++;
					verf = true;
				}
				dobrada += frase.charAt((frase.length()-somimp)-i);
			}
		}
		System.out.println(dobrada);
	}
}


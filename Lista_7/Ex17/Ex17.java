//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex17 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite duas frases: ");
		String frase1 = ler.nextLine();
		System.out.println("Digite duas frases: ");
		String frase2 = ler.nextLine();
		boolean verifi = false;
			for(int i=0;i<frase1.length();i++){
				for(int j=0;j<frase2.length();j++){
					if(frase1.charAt(i) == frase2.charAt(j)){
						verifi = true;
						i++;
					}
					else 
					if(frase1.charAt(i) != frase2.charAt(j)){
						verifi = false;
						break;
					}
					else{
						verifi = false;
						break;			
					}
					if(i == frase1.length()){
						i--;
					}
				}
			}
		System.out.print( (verifi == true) ? "Frase 1 igual a frase 2." : "Não são iguais!");
	}
}


//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex22 {
    public static void main(String[] args) {
        
        Scanner ler = new Scanner(System.in);
		System.out.println("Digite uma frase: ");
		String frase = ler.nextLine();
		frase = frase.trim();
        System.out.println("Digite uma palavra: ");
        String palav = ler.nextLine();
		palav = palav.trim();
        int quant = 0;
        int vzs = 0;

		for(int i = 0;i < frase.length();i++){
            quant = 0;
			if(i >= palav.length()-1){
                for (int j = 0; j < palav.length(); j++) {
                    if(frase.charAt(i-(palav.length()-1)+j) == palav.charAt(j)){
                        quant++;
                    }
                }
                if(quant == palav.length()) {
                    vzs++;
                }
            }
		}
        System.out.print("A palavra " + palav + " apareceu " + vzs + " vezes na frase:\n" + frase);
    }
}

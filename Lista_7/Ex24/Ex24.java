//Rafael Augsto Sabino da Silva
import java.util.Scanner;
import java.lang.Math;
public class Ex24 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite uma sequência de bits (apenas 0 e 1): ");
		String seqbits = ler.nextLine();
		boolean trav = false;
		boolean trav2 = false;
		boolean trav3 = false;
		do{
			for(int i=0;i<seqbits.length();i++){
				if(seqbits.charAt(i) == '0'){
					trav = true;
					if(i == seqbits.length()-1 && trav3 == false){
						trav2 = true;
					}
				}
				else
				if(seqbits.charAt(i) == '1'){
					trav2 = true;
					if(i == seqbits.length()-1 && trav3 == false){
						trav = true;
					}
				}
				else{
					trav = false;
					trav2 = false;
					System.out.println("Digite apenas números de bit (0 ou 1): ");
					seqbits = ler.nextLine();
					trav3 = true;
				}
			}
			trav3 = false;
		}while(trav == false && trav2 == false);
		seqbits = seqbits.trim();
		int tamanho = 0;
		boolean seq = false;
		int total = 0;
		for(int i = 0; i<seqbits.length();i++){
			if(seqbits.charAt(i) == '1'){
				tamanho++;
			}
			else{
				tamanho = 0;
			}
			total = Math.max(total, tamanho);
		}
		System.out.println("A sequência de bits é: " + seqbits + "\nA quantidade de um's seguidos é: " + total);
	}
}


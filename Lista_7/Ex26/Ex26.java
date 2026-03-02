//Rafael Augsto Sabino da Silva
import java.util.Scanner;
import java.lang.Math;
public class Ex26 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		String letrasalea = "";
		String letrasnseq = "";
		String seqalf = "";
		String seqletralf = "";
		char maiorlet = ' ';
		char maiorletv = ' ';
		boolean adic = true;
		int cont = 0, contv = 0, maiorcont = 0, maiorcontv = 0;
		int somseq = 1, contseq = 0, maiorseqalf = 0;
		for(int i=0;i<100;i++){
			letrasalea += (char)(Math.random()*(122-97)+97);
		}
		System.out.println(letrasalea);
		System.out.println(letrasalea.length());
		for(int i=97;i<=122;i++){
			//Letras fora da sequência
			for(int j=0;j<letrasalea.length();j++){
				if((char)i == letrasalea.charAt(j)){
					adic = false;
					continue;
				}
			}
			if(adic == true){
				letrasnseq += (char)i;
			}
			else{
				adic = true;
			}
			//A letra mais repetitida
			for(int j=0;j<letrasalea.length();j++){
				if((char)i == letrasalea.charAt(j)){
					cont++;
				}
			}
			if(cont > maiorcont){
				maiorcont = Math.max(maiorcont, cont);
				maiorlet =(char)i;
			}
			cont = 0;
			//A vogal mais repetitida
			for(int j=0;j<letrasalea.length();j++){
				if((char) i == 'a' || (char) i == 'e' || (char) i == 'i' || (char) i == 'o' || (char) i == 'u'){
					if((char)i == letrasalea.charAt(j)){
						contv++;
					}
				}
			}
			if(contv > maiorcontv){
				maiorcontv = Math.max(maiorcontv, contv);
				maiorletv =(char)i;
			}
			contv = 0;
			//Maior sequência alfabetica
			
			for(int j=0;j<letrasalea.length();j++){
				if(letrasalea.charAt(j) == (char)(i+somseq)){
					seqalf += letrasalea.charAt(j);
					contseq++;
					somseq++;
				}
				else{
					if(contseq > maiorseqalf){
						seqletralf = seqalf;
					}
					somseq = 1;
					maiorseqalf = Math.max(maiorseqalf, contseq);
					contseq = 0;
					seqalf = "";
				}
			}
		}
		System.out.println("Letras do alfabeto que não estão nas rândomicas: " + letrasnseq);
		System.out.println("Letra com a maior quantidade repetida: " + maiorlet + "\nQuantidade da letra: " + maiorcont);
		System.out.println("Vogal com a maior quantidade repetida: " + maiorletv + "\nQuantidade da letra: " + maiorcontv);
		System.out.println("Maior sequência alfabética: " + seqletralf + "\nQuantidade da letra: " + maiorseqalf);
	}
}


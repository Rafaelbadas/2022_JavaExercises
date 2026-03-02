//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex65 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.print("Digite a quantidade de termos a serem impressos: ");
		int quant = ler.nextInt();
		int fatorial = -1;
		int lok = 1;
		int numprim = 1;
		int quantimpress = 0;
		double soma = 0;
		boolean primo = true;
		boolean troca = true;
		for(int i = 1;i < quant;i++){
			if(numprim == 1){
				numprim++;
			}
			for(int j = numprim;quantimpress<quant; j++){
				for(int l = 2;l < j;l++){
					if(j % l == 0){
						primo = false;
					}
				}
				if(primo == true){
					numprim = j;
					quantimpress++;
					if(troca == true){
						soma += (double)fatorial/(double)numprim;
						System.out.printf(fatorial + "/" + numprim  + ((quantimpress == quant)? "" : " + "));
						troca = false;
					}
					else{
						soma -= (double)fatorial/(double)numprim;
						System.out.printf(fatorial + "/" + numprim  + ((quantimpress == quant)? "" : " - "));
						troca = true;
					}
					if(fatorial == -1){
						fatorial = -fatorial;
					}
					else{
						lok++;
						fatorial *=lok;
					}
				}
				else{
					primo = true;
				}
			}
		}
		System.out.print("\nA soma dos termos impressos é: " + soma);
	}
}


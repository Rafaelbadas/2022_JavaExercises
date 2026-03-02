//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex63 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.print("Digite a quantidade de termos a serem impressos: ");
		int quant = ler.nextInt();
		int aux = 0;
		int num1 = 0;
		int num2 = 1;
		int numprim = 1;
		int quantimpress = 0;
		double soma = 0;
		boolean primo = true;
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
					aux = num2;
					num2 += num1;
					num1 = aux;
					
					numprim = j;
					quantimpress++;
					soma += (double)(num2)/(double)numprim;
					System.out.printf(num1 + "/" + numprim  + ((quantimpress == quant)? "" : " + "));
				}
				else{
					primo = true;
				}
			}
		}
		System.out.print("\nA soma dos termos impressos é: " + soma);
	}
}


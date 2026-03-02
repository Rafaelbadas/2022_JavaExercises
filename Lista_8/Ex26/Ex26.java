//Rafael Augusto Sabino da Silva
import java.util.Scanner;
import java.util.Arrays;
public class Ex26{
	public static void main(String[] args){
		Scanner ler = new Scanner(System.in);
        System.out.print("Digite a quantidade de elementos: ");
        int quant  = ler.nextInt();
		int[] a = new int[quant];
		int primos = 0;
		boolean verif = true;
		for(int i = 0;i < quant;i++){
			verif = true;
			System.out.print("Digite o elemento da posição " + i + " do vetor: ");
			a[i] = ler.nextInt();
			for(int j = 2; j < a[i]; j++ ){
				if(a[i] % j == 0){
					verif = false;
				}
			}
			if(verif){
				primos++;
			}
		}
		System.out.println("Primo: " + primos);
		int[] aprim = new int[primos];
		int aux = 0;
		for(int i = 0;i < quant;i++){
			verif = true;
			for(int j = 2; j < a[i]; j++ ){
				if(a[i] % j == 0){
					verif = false;
				}
			}
			if(verif){
				aprim[aux] = a[i];
				aux++;
			}
		}
		Arrays.sort(aprim);
		for(int i = 0;i < aprim.length;i++){
			System.out.println("Primo: " + aprim[i]);
		}
		aux = 0;
		for(int i = 0;i < quant;i++){
			verif = true;
			for(int j = 2; j < a[i]; j++ ){
				if(a[i] % j == 0){
					verif = false;
				}
			}
			if(verif){
				a[i] = aprim[aux];
				aux++;
			}
		}
        System.out.print("Os elementos do vetor são: ");
        for(int i = 0;i < quant;i++){
            System.out.print(a[i] + " ");
        }
	}
}

//Rafael Augusto Sabino da Silva
import java.util.Scanner;
import java.util.Arrays;
public class Ex24{
	public static void main(String[] args){
		Scanner ler = new Scanner(System.in);
        System.out.print("Digite a quantidade de elementos: ");
        int quant  = ler.nextInt();
		int[] vet = new int[quant];
		int impa = 0;
		for(int i = 0;i < quant;i++){
			System.out.print("Digite o elemento da posicao " + i + " do vetor: ");
			vet[i] = ler.nextInt();
			if(vet[i] % 2 != 0){
				impa++;
			}
		}
		int[] vetimpa = new int[impa];
		int aux = 0;
		for(int i = 0;i < quant;i++){
			if(vet[i] % 2 != 0){
				vetimpa[aux] = vet[i];
				aux++;
			}
		}
		Arrays.sort(vetimpa);
		aux = vetimpa.length-1;
		for(int i = 0;i < quant;i++){
			if(vet[i] % 2 != 0){
				vet[i] = vetimpa[aux];
				aux--;
			}
		}
        System.out.print("Os elementos do vetor sao: ");
        for(int i = 0;i < quant;i++){
            System.out.print(vet[i] + " ");
        }

	}
}

//Rafael Augusto Sabino da Silva
import java.util.Scanner;
import java.lang.Math;
public class Ex17 {
	public static void main(String[] args){
		Scanner ler = new Scanner(System.in);
		boolean prim = true;
		int quantprim = 0, quantimpre = 0;
		while(quantprim > 20 || quantprim < 1){
			System.out.print("Digite de 1 a 20 posicoes para o vetor P: ");
			quantprim = ler.nextInt();
			if(quantprim > 20 || quantprim < 1){
				System.out.print("Valor invalido. ");
			}
		}
		int[] X = new int[quantprim];
		for(int i = 2;quantimpre < quantprim;i++){
			for(int j = 2;j < i;j++){
				if(i % j == 0){
					prim = false;
				}
			}
			if(prim == true){
				X[quantimpre] = i;
				quantimpre++;
			}
			prim = true;
		}
		System.out.print("Os elementos do vetor X sao:");
		for(int i = 0;i < quantprim;i++){
			System.out.print(" " + X[i]);
		}
	}
}


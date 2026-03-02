//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex30{
	public static void main(String[] args){
		double aux = 0, dimens = 0;
		Scanner ler = new Scanner(System.in);
		do{
			System.out.print("Digite a dimensao do vetor:\t");
			dimens = ler.nextDouble();
			if(dimens <= 0 && (dimens * 10) % 10 != 0){
				System.out.print("Valor inválido. ");
			}
		}while(dimens <= 0 && (dimens * 10) % 10 != 0);
		double[] AK = new double[(int) dimens], AL = new double[(int) dimens * 2 - 1];
		for(int i = 0;i < dimens;i++){
			System.out.print("Digite o elemento da posicao " + (i + 1) + " do vetor:\t");
			AK[i] = ler.nextDouble();
			for(int j = 0;j < i;j++){
				if(AK[i] < AK[j]){
					aux = AK[i];
					AK[i] = AK[j];
					AK[j] = aux;
				}
			}
		}
		System.out.print("Vetor AL:\t");
		aux = 0;
		for(int i = 0;i < dimens * 2 - 1;i++){
			if(i % 2 == 1){
				AL[i] = (AK[(int) aux] + AK[(int) aux + 1]) / 2;
				++aux;
			}
			else{
				AL[i] = AK[i / 2];
			}
			System.out.print(" " + AL[i]);
		}
	}
}

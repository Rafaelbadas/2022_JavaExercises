//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class VerificaValorProduto {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite os valores do produto 1 e produto 2, respecitvamente: ");
		int precoProduto1 = ler.nextInt();
		if(precoProduto1 < 0 || precoProduto1 > 1000){
			System.out.println("Valor invalido");
			System.exit(0);
		}
		int precoProduto2 = ler.nextInt();
		if(precoProduto2 < 0 || precoProduto2 > 1000){
			System.out.println("Valor invalido");
		}
		else{
			if(precoProduto1 < precoProduto2){
				System.out.println("O produto 1 é mais barato");
			}
			else if(precoProduto1 == precoProduto2){
				System.out.println("O preço do dois produtos são iguais");
			}
			else{
				System.out.println("O produto 2 é mais barato");
			}
		}
	}
}

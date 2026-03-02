//Rafael Augusto Sabino da Silva
import java.lang.Math;
public class VerificaValorProdutoRandom {
	public static void main (String[] args) {
		int precoProduto1 = (int)(Math.random() * 1000);
		int precoProduto2 = (int)(Math.random() * 1000);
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


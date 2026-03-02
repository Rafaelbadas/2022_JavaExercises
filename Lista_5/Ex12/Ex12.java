//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex12 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite o preço do produto: ");
		double prod = ler.nextInt();
		System.out.println("Digite o código de origem do produto: ");
		int codorigem = ler.nextInt();
		String regiao = "";
		double frete = 0;
		double valorcfret = 0;
		double valordofret = 0;
		if(codorigem == 1){
			regiao = "Norte";
			frete = 0.10;
			valordofret = prod * frete;
			valorcfret = prod + valordofret;
		}else
		if(codorigem == 2 || codorigem == 5 || codorigem == 9){
			regiao = "Sul";
			frete = 0.03;
			valordofret = prod * frete;
			valorcfret = prod + valordofret;
		}else
		if(codorigem == 3 || codorigem == 10 || codorigem == 15){
			regiao = "Leste";
			frete = 0.012;
			valordofret = prod * frete;
			valorcfret = prod + valordofret;
		}else
		if(codorigem == 7 || codorigem == 20){
			regiao = "Oeste";
			frete = 0.073;
			valordofret = prod * frete;
			valorcfret = prod + valordofret;
		}
		else{
			regiao = "Importado";
			frete = 0.222;
			valordofret = prod * frete;
			valorcfret = prod + valordofret;
		}
		System.out.println("Preço do produto: R$" + prod + "\nRegião de Procedência: " + regiao 
		+ "\nValor calculado do frete: R$" + valordofret + "\nValor final: R$" + valorcfret);
	}
}


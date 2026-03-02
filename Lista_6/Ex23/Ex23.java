//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex23 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		int salario = 0;
		double medias = 0;
		double mediaf = 0;
		double mediamn150 = 0;
		int soma = 0;
		int somaf = 0;
		double menorq150 = 0;
		int quant = 0;
		int maior = 0;
		int filhos = 0;
		do{
			System.out.println("Digite seu salário: ");
			salario = ler.nextInt();
			System.out.println("Digite quantos filhos você tem: ");
			filhos = ler.nextInt();
			if(salario >= 0){
				soma += salario;
			}
			if(filhos > 0){
				somaf += filhos;
			}
			if(maior <= salario){
				maior = salario;
			}
			if(salario <= 150){
				menorq150++;
			}
			if(salario >= 0 || filhos > 0){
				quant++;
			}
		}while(salario >= 0 && filhos >= 0);
		medias = soma/quant;
		mediaf = somaf/quant;
		mediamn150 = menorq150/quant;
		System.out.println("Média se salário: R$" + medias + "\nMédia dos números de filhos: " + String.format("%.2f", mediaf) 
		+ "\nMaior salário dos habitantes: R$" + maior + "\nPercentual de pessoas com salário menor que R$150,00: " 
		+ String.format("%.2f", (mediamn150*100))+"%");
	}
}


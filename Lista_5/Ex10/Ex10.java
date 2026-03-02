//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex10 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite seu salário fixo: ");
		double salarfixo = ler.nextDouble();
		System.out.println("Digite o valor das vendas efetuadas: ");
		double vendasefet = ler.nextDouble();
		double salariotot = 0;
		if(vendasefet <= 1500){
			double comissao = vendasefet * 0.03;
			salariotot = salarfixo + comissao;
		}
		else{
			double comissao = vendasefet * 0.05;
			salariotot = salarfixo + comissao;			
		}
		System.out.println(salariotot);
	}
}


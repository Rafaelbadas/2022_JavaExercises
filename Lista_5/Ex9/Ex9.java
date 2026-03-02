//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex9 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		int horasemana = 40;
		int semanas = 4;
		System.out.println("Digite as horas extras trabalhadas em um mês: ");
		double horaextra = ler.nextDouble();
		System.out.println("Digite seu salário: ");
		double salario = ler.nextDouble();
		double salariohora = ((salario/semanas)/horasemana);
		double salariotot = 0;
		if(horaextra <= 0){
			salariotot = salario;
		}
		else{
			double valorextra = (horaextra * salariohora)*0.50;
			salariotot = salario + valorextra;
		}
		System.out.println("Seu salário total é: " + salariotot);
		
	}
}


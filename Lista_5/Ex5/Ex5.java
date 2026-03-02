//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex5 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		int anoatual = 2022;
		System.out.println("Digite o ano que você nasceu");
		int anonasc = ler.nextInt();
		int idade = anoatual - anonasc;
		if(idade <18){
			System.out.println("Não é necessario votar!");
		}
		else{
			System.out.println("Você precisara votar!");
		}
	}
}


//Rafael Augusto Sabino da Silva
import java.util.Scanner;
import java.lang.Math;
public class Saudacao {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		int[] hora = {0,0};
		int temp = 0;
		
		System.out.println("Caso deseje escolha randomica, digite R, ou manual, digite M");
		String esclh = ler.nextLine();
		if(esclh.toUpperCase().equals("M")){
			System.out.println("Digite dois horarios do dia seguidos: ");
			hora[0] = ler.nextInt();
			if(hora[0] < 0 || hora[0] > 23){
				System.out.println("Horas invalidas");
				System.exit(0);
			}
			hora[1] = ler.nextInt();
			if(hora[1] < 0 || hora[1] > 23){
				System.out.println("Horas invalidas");
				System.exit(0);
			}
			if(hora[0] >= hora[1]){
				temp = hora[1];
				hora[1] = hora[0];
				hora[0] = temp;
			}
			if(hora[0] >= 0 && hora[1] >= 0 && hora[0] <= 6 && hora[1] <= 6){
				System.out.println("Zzzzz");
			}else 
			if(hora[0] > 6 && hora[1] > 6 && hora[0] <= 11 && hora[1] <= 11){
				System.out.println("Bom dia");
			}else 
			if(hora[0] > 11 && hora[1] > 11 && hora[0] <= 17 && hora[1] <= 17){
				System.out.println("Boa tarde");
			}else 
			if(hora[0] > 17 && hora[1] > 17 && hora[0] <= 23 && hora[1] <= 23){
				System.out.println("Boa noite");
			}
			else{
				System.out.println("Horarios fora do intervalo");
			}
		}
		else if(esclh.toUpperCase().equals("R")){
			hora[0] = (int)(Math.random() * 23);
			hora[1] = (int)(Math.random() * 23);
			if(hora[0] >= hora[1]){
				temp = hora[1];
				hora[1] = hora[0];
				hora[0] = temp;
			}
			if(hora[0] >= 0 && hora[1] >= 0 && hora[0] <= 6 && hora[1] <= 6){
				System.out.println("Zzzzz");
			}else 
			if(hora[0] > 6 && hora[1] > 6 && hora[0] <= 11 && hora[1] <= 11){
				System.out.println("Bom dia");
			}else 
			if(hora[0] > 11 && hora[1] > 11 && hora[0] <= 17 && hora[1] <= 17){
				System.out.println("Boa tarde");
			}else 
			if(hora[0] > 17 && hora[1] > 17 && hora[0] <= 23 && hora[1] <= 23){
				System.out.println("Boa noite");
			}
			else{
				System.out.println("Horarios fora do intervalo " + hora[0] + " " + hora[1]);
			}
		}
		else{
			System.out.println("Escolha não existente");
		}
	}
}


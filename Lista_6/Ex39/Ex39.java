//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex39 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite um valor maior que 0: ");
		int valor = ler.nextInt();
		int auto = valor;
		int ext = 0;
		double soma = 0;
		if(valor == 0){
			ext=1;
		}else
		if(valor < 0){
			ext = (-valor)*3;
		}
		for(int i = 1;i <= valor+ext;i++){
			if(valor <0 ){
				System.out.println("Digite um valor maior que 0!");
				valor = ler.nextInt();
				i=0;
				if(valor < 0){
					ext = (-valor)*3;
				}
				else{
					ext = 0;
				}
			}else
			if(valor==0){
				System.out.println("Programa encerrado.");
				System.exit(0);
			}
			else{
				System.out.printf("%d/%d ", i,auto);
				soma += (double) i / (double) auto;
				auto--;
			}
		}
		System.out.println("\nA soma dos termos é: " + soma);
	}
}


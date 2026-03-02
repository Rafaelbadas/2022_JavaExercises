//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex32 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite um valor maior que 0: ");
		int valor = ler.nextInt();
		int ext = 0;
		if(valor == 0){
			ext=1;
		}else
		if(valor < 0){
			ext = (-valor)*3;
		}
		for(int i = 0;i < valor*2+ext;i+=2){
			if(valor <0 ){
				System.out.println("Digite um valor maior que 0!");
				valor = ler.nextInt();
				i=-1;
				if(valor < 0){
					ext = (-valor)*4;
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
				System.out.printf("%d, ", i);
			}
		}	
	}
}


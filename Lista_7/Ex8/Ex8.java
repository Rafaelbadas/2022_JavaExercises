//Rafael Augusto Sabino da Silva
import java.util.Scanner;
public class Ex8{
	public static void main(String[] args){
		Scanner ler = new Scanner(System.in);
		System.out.println("Digite uma frase: ");
		String frase = ler.nextLine();
		int cont = 0;
		String contletr = "";
		for(int i=97;i<=122;i++){
			char alfabe = (char) i;
			for(int j=0; j<frase.length();j++){
				if(frase.charAt(j) == alfabe || frase.charAt(j) == (char)(alfabe - 32)){
					cont++;
				}
			}
			if(cont != 0){
				if(i==97){
					contletr += "Quantidade de ocorrências de cada letra -> " + alfabe + ": " + cont + " | ";
				}
				else{
					contletr += alfabe + ": " + cont + " | ";
				}
			}
			cont = 0;
		}
		System.out.print("A frase é: " + frase + "\n" + contletr);
	}
}

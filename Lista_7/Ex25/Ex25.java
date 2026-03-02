//Rafael Augsto Sabino da Silva
import java.util.Scanner;
import java.lang.Math;
public class Ex25 {
	public static void main (String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.print("Senha: ");
		String senha = "";
		String ultima = "";
		int letracont = 0;
		int numsom = 0;
		int especsom = 0;
		boolean longasen = false;
		boolean maiscsen = false;
		boolean minuscsen = false;
		boolean numsen = false;
		boolean specialsen = false;
		boolean tresletr = false;
		boolean tresnum = false;
		boolean doisespc = false;
		boolean volta = false;
		do{
			if(volta == true){
				longasen = false;
				maiscsen = false;
				minuscsen = false;
				numsen = false;
				specialsen = false;
				tresletr = false;
				tresnum = false;
				doisespc = false;
				volta = false;
				letracont = 0;
				numsom = 0;
				especsom = 0;
			}
			System.out.println();
			senha = ler.nextLine();
			if(senha.length()-1 < 10){
				longasen = false;
			}
			else{
				longasen = true;
			}
			for(int i=0;i<senha.length();i++){
				for(int j = 65;j<=90;j++){
					if(senha.charAt(i) == (char)j){
						maiscsen= true;
						letracont++;
					}
				}
			}
			for(int i=0;i<senha.length();i++){
				for(int j = 97;j<=122;j++){
					if(senha.charAt(i) == (char)j){
						minuscsen= true;
						letracont++;
					}
				}
			}
			if(letracont < 3){
				tresletr = false;
			}
			else{
				tresletr = true;
			}
			for(int i=0;i<senha.length();i++){
				for(int j = 48;j<=57;j++){
					if(senha.charAt(i) == (char)j){
						numsen= true;
						numsom++;
					}
				}
			}
			if(numsom < 3){
				tresnum = false;
			}
			else{
				tresnum = true;
			}
			for(int i=0;i<senha.length();i++){
				if(senha.charAt(i) == (char)33){
					specialsen= true;
					especsom++;
				}else
				if(senha.charAt(i) == (char)35){
					specialsen= true;
					especsom++;
				}else
				if(senha.charAt(i) == (char)36){
					specialsen= true;
					especsom++;
				}else
				if(senha.charAt(i) == (char)37){
					specialsen= true;
					especsom++;
				}else
				if(senha.charAt(i) == (char)38){
					specialsen= true;
					especsom++;
				}else
				if(senha.charAt(i) == (char)40){
					specialsen= true;
					especsom++;
				}else
				if(senha.charAt(i) == (char)41){
					specialsen= true;
					especsom++;
				}else
				if(senha.charAt(i) == (char)42){
					specialsen= true;
					especsom++;
				}else
				if(senha.charAt(i) == (char)43){
					specialsen= true;
					especsom++;
				}else
				if(senha.charAt(i) == (char)64){
					specialsen= true;
					especsom++;
				}
			}
			if(especsom < 2){
				doisespc = false;
			}
			else{
				doisespc = true;
			}
			if(longasen == true && maiscsen == true && minuscsen == true && doisespc == true && numsen == true
			&& specialsen == true && tresletr == true && tresnum == true){
				ultima = "Senha aprovada! Parabéns!";
			}
			else{
				ultima = "Senha reprovada! Tente novamente.";
				volta = true;
			}
			System.out.print("\nRegras\nTamanho: " + senha.length() + (longasen == true ? " (ok)" : " (x)")
			+"\nLetra maiúscula: " + (maiscsen == true ? "(ok)" : "(x)") 
			+"\nLetra minúscula: " + (minuscsen == true ? "(ok)" : "(x)")
			+"\nLetras 3: " + letracont + (tresletr == true ? " (ok)" : " (x)")
			+"\nNúmeros 3: " + numsom + (tresnum == true ? " (ok)" : " (x)")
			+"\nSímbolos 2: " + especsom + (doisespc == true ? " (ok)" : " (x)") +"\n\n"+ ultima);
		}while(longasen == false || maiscsen == false || minuscsen == false || doisespc == false
		 || numsen == false || specialsen == false || tresletr == false || tresnum == false);
		System.out.println();
	}
}

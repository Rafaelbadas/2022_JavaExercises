//Rafael Augusto Sabino da Silva
public class OperadoresLogico {	
	public static void main (String[] args) {
		int a = 1;
		int b = 2;
		int c = 3;
		int d = 4;
		
		System.out.println(a > b | c < d);
		System.out.println(a > b || c < d);
		System.out.println(a > b && c < d);
		System.out.println(a > b & c < d);
		System.out.println(!(a > b && c < d));
	}
}


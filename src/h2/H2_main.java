package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int jahr = 1900;
		int a = 4;
		int b = 400;
		int c = 100;
		boolean schalt = false ;

		if (jahr % a == 0 && jahr % c != 0 || jahr % b == 0) {
		    schalt = true;
		} else {
		    schalt = false;
		}
		System.out.println("schalt ist: " + schalt);


	}

}

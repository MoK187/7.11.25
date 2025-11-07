package h3;

public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int max = 5;
		int fix = 2;
		int wartend = 12;
		boolean istVoll = false;

		int frei = max - fix;

		if (frei > 0) {
			
		    if (wartend >= frei) {
		    	
		        // alle freien Plätze  werden hier aufgefüllt
		        
		    	fix = fix + frei;
		        wartend = wartend - frei;
		        
		    } else {
	
		    	// alle Wartenden werden hier  aufgenommen 
		        
		    	fix = fix + wartend;
		        wartend = 0;
		    }
		}

		//  wenn Kurs voll?
		if (fix == max) {
			istVoll = true;
			
		} else {
			
		    istVoll = false;
		}

		System.out.println("fix = " + fix);
		System.out.println("wartend = " + wartend);
		System.out.println("istVoll = " + istVoll);

	}

}

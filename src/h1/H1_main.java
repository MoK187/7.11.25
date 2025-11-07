package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double guthaben = -100, monEingang = 200;
		int rating = -2;
		boolean warnhinweis = false; boolean negativ = true;
		
		if (guthaben < 0) { negativ = true;} else { negativ = false;}
		
		if (guthaben > 0) { rating+= 3;}
		
		else if (guthaben == 0) { rating+= 2;}
		
		else if ( guthaben < 0 && monEingang + guthaben >= guthaben ) {rating+= 1;}
		
		else if ( guthaben < 0 && monEingang + guthaben < guthaben ) {rating-= -1;}
		
		else if ( guthaben < 0 && monEingang + guthaben < guthaben && rating < 0 ) { warnhinweis = true;}
		
		else { warnhinweis = false;}
		
		System.out.println("Rating ist : " + rating);
		System.out.println("Negativ ist : " + negativ);
		System.out.println("Warnhinweis ist : " + warnhinweis);
	}

}

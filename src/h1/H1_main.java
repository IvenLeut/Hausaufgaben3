package h1;

public class H1_main {

	public static void main(String[] args) {
		double guthaben = -100 , monEingang = 200 ; 
		int rating = -2; 
		boolean warnhinweis = false , negativ = false ; 
		if (guthaben > 0) {
			rating +=3;
			warnhinweis = false;
			negativ = false;
		}
		else if (guthaben == 0) {
			rating +=2;
			warnhinweis = false;
			negativ = false;
		}
		else if (guthaben < 0) {
			negativ = true; 
			double guthaben_betrag = -guthaben;
			if (monEingang < guthaben_betrag) {
				rating -=1;
				if (rating < 0 ) {
					warnhinweis = true;
				}
			}else {
				rating +=1;
				warnhinweis = false; 
			}
			
		}
		System.out.println(warnhinweis);
		System.out.println(rating);
		System.out.println(negativ);
	}

}

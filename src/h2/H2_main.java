package h2;

public class H2_main {
	public static void main (String[]args) {
		boolean schalt = false;
		int jahr = 2007;
		if (jahr % 4 == 0) {
			if (jahr % 100 != 0) {
				schalt =  true; 
			}else if (jahr % 100 == 0 ) {
				if (jahr % 400 == 0 ) {
					schalt = true; 
				}
				else {
					schalt = false;
				}
				
			}
		}else {
			schalt = false;
		}
		System.out.println(schalt);
	}
}

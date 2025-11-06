package h3;

public class H3_main {

	public static void main(String[] args) {
		int max = 5, fix = 2, wartend = 2; 
		boolean istVoll = true; 
		if (max == fix) {
			istVoll = true;
		}else {
			if (wartend < (max - fix)) {
				fix = fix + wartend;
				wartend = 0; 
				istVoll = false;
			}else if (wartend == (max-fix)) {
				fix = fix + wartend; 
				wartend = 0; 
				istVoll = true;
			}else if (wartend > (max-fix)) {
				wartend = wartend -(max-fix);
				fix = max;
				istVoll = true; 
			}
		}
		System.out.println(istVoll);
		System.out.println("max=" + max + ",wartend =" + wartend + ",fix=" + fix);
	}

}

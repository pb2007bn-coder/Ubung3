package h2;

public class H2_main {
	public static void main(String[] args) {
		int jahr = 1200;
		boolean schaltjahr = false;
		
		if (jahr % 4 == 0) {
			schaltjahr = true;
			if (jahr % 100 == 0 && jahr % 400 != 0) {
				schaltjahr = false;
			}else if(jahr % 100 == 0 && jahr % 400 == 0){
				schaltjahr = true;
			}
		}else {
			schaltjahr = false;
		}
		
		
		System.out.println(jahr + " ist Schaltjahr: " + schaltjahr);
	
	
	}
}


package h2;

public class H2_main {
	public static void main(String[] args) {
		int jahr = 1992;
		boolean schaltjahr = false;
		
		if (jahr % 4 == 0) {
			schaltjahr = true;
		}else {
			schaltjahr = false;
		}
		
		System.out.println (schaltjahr);
	
	
	}
}


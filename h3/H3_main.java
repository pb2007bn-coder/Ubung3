package h3;

public class H3_main {
	
	public static void main(String[] args) {
		int max = 10;
		int fix = 3;
		int wartend = 6;
		boolean istVoll = false;
	
		while (wartend != 0 && max != fix) {
			wartend--;
			fix++;
		}
	
		istVoll = (max == fix);
		
		System.out.println(istVoll);
	}
}

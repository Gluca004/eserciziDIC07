package dic07;

public class Fibonacci {
	
	public int n;
	public int i;
	
	public void mostraSequenza() {
		
		System.out.print(n + " ");
		System.out.print(i + " ");
		System.out.print(i + n + " ");
		
		while (i + n < 100) {
			if (n > i) {
				i = i + n;
			} else {
				n = i + n;
			}
			if (i + n > 100) {
				break;
			}
			System.out.print(i + n + " ");
		}
	}
}

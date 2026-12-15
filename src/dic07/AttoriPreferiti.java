package dic07;

import java.util.ArrayList;
import java.util.Scanner;

public class AttoriPreferiti {
	Scanner sc = new Scanner(System.in);
	ArrayList<String> attori = new ArrayList<>();
	
		public void impostaLista() {
			do {
				System.out.print("Scrivi un attore: ");
				String attore = sc.nextLine();
				attori.add(attore);
				System.out.println(attori);
				System.out.print("continuare? (scrivi 'stop' per terminare): ");
				
			} while (!sc.nextLine().equals("stop"));
		}
		
		public void stampaLista() {
			for (int i = 0; i < attori.size(); i++) {
    			System.out.println("* " + attori.get(i));
		}
    }
}

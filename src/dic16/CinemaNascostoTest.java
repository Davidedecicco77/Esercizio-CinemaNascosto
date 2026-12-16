package dic16;

import java.util.Scanner;

public class CinemaNascostoTest {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		
		int capienza;
		do {
			System.out.print("Quanti posti ha la sala? ");
			capienza = input.nextInt();
			if (capienza <= 0) {
				System.out.println("Capienza non valida! Deve essere maggiore di 0. Riprova.");
			}
		} while (capienza <= 0);
		
		CinemaNascosto cinema = new CinemaNascosto(capienza);
		
		System.out.println("Sala da " + cinema.getCapienza() + " posti. (0 per finire)");
		
		while (cinema.getPostiLiberi() > 0) {
			System.out.print("Quanti biglietti vuoi acquistare? (liberi: " + cinema.getPostiLiberi() + ") ");
			int n = input.nextInt();
			
			if (n == 0) {
				break;
			}
			
			cinema.vendiBiglietti(n);
		}
		
		cinema.stampaSpettacolo();
		cinema.stampaMappaPosti();
		
		if (cinema.getTotaleSpettatori() >= 0) {
			System.out.println("Totale spettatori inseriti: " + cinema.getTotaleSpettatori());
			System.out.println("Spettatori in sala: " + (cinema.getZonaSinistra().size() + cinema.getZonaCentrale().size() + cinema.getZonaDestra().size()));
		}
		
		input.close();
		System.exit(0);
	}

}

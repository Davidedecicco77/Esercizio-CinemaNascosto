package dic16;

import java.util.ArrayList;

public class CinemaNascosto {
	private int capienza;
	private int prossimoBiglietto;
	private int totaleSpettatori;
	private ArrayList<Integer> zonaSinistra;
	private ArrayList<Integer> zonaCentrale;
	private ArrayList<Integer> zonaDestra;
	
	public CinemaNascosto() {
		this(100);
	}
	
	public CinemaNascosto(int capienza) {
		this.totaleSpettatori = 0;
		this.prossimoBiglietto = 1;
		this.zonaSinistra = new ArrayList<>();
		this.zonaCentrale = new ArrayList<>();
		this.zonaDestra = new ArrayList<>();
		setCapienza(capienza);
	}
		
	public void setCapienza(int capienza) {
		if (capienza <= 0) {
			System.out.println("Capienza non valida! Deve essere maggiore di 0");
			this.capienza = 100;
		} else {
			this.capienza = capienza;
		}
	}
	
	public void setZonaSinistra(int biglietto) {
		this.zonaSinistra.add(biglietto);
	}
	
	public void setZonaCentrale(int biglietto) {
		this.zonaCentrale.add(biglietto);
	}
	
	public void setZonaDestra(int biglietto) {
		this.zonaDestra.add(biglietto);
	}
	
	public int getCapienza() {
		return capienza;
	}
	
	public int getTotaleSpettatori() {
		return totaleSpettatori;
	}
	
	public int getPostiLiberi() {
		return capienza - totaleSpettatori;
	}
	
	public ArrayList<Integer> getZonaSinistra() {
		return zonaSinistra;
	}
	
	public ArrayList<Integer> getZonaCentrale() {
		return zonaCentrale;
	}
	
	public ArrayList<Integer> getZonaDestra() {
		return zonaDestra;
	}
	
	
	public boolean vendiBiglietti(int n) {
		if (n <= 0) {
			System.out.println("Errore: devi comprare almeno un biglietto!");
			return false;
		}
		
		if (n > getPostiLiberi()) {
			System.out.println("Errore: non ci sono abbastanza posti liberi! liberi: " + getPostiLiberi());
			return false;
		}
		
		for (int i = 0; i < n; i++) {
			int biglietto = prossimoBiglietto;
			prossimoBiglietto++;
			int resto = biglietto % 3;
			
			if (resto == 1) {
				setZonaCentrale(biglietto);
			} else if (resto == 2) {
				setZonaSinistra(biglietto);
			} else {
				setZonaDestra(biglietto);
			}
			totaleSpettatori++;
		}
		
		System.out.println("Venduti " + n + " Biglietti.");
		return true;
	}
	
	public void stampaSpettacolo() {
		System.out.print("Zona sinistra: ");
		for (int i = 0; i < getZonaSinistra().size(); i++) {
			System.out.print(getZonaSinistra().get(i) + " "); 
		}
		System.out.println();
		
		System.out.print("Zona centrale: ");
		for (int i = 0; i < getZonaCentrale().size(); i++) {
			System.out.print(getZonaCentrale().get(i) + " ");
		}
		System.out.println();
		
		System.out.print("Zona destra: ");
		for (int i = 0; i < getZonaDestra().size(); i++) {
			System.out.print(getZonaDestra().get(i) + " ");
		}
		System.out.println();
		
		System.out.println("Assegnati " + getZonaSinistra().size() + " posti a sinistra, " + getZonaCentrale().size() + " posti al centro e " + getZonaDestra().size() + " posti a destra; " + "Totale " + getTotaleSpettatori() + " spettatori, " + "liberi " + getPostiLiberi() + ".");
	}	
	
	public void stampaMappaPosti() {
		
		System.out.println("------------- MAPPA SALA (vista dall'alto) --------------");
		System.out.println("   ================== SCHERMO ===================");
		
		int postiPerFila = 18;
		int numFile = (getCapienza() + postiPerFila - 1) / postiPerFila;
		
		for (int fila = 0; fila < numFile; fila++) {
			for (int k = 0; k < 6; k++) {
				int posto = fila * 18 + 2 + k * 3;
				 
				if (posto > getCapienza()) 
					System.out.print("   "); 
				else if (posto <= getTotaleSpettatori()) System.out.print("[O]");
				else System.out.print("[ ]");
			}  
			
			System.out.print("  ");
			
			for (int k = 0; k < 6; k++) {
				int posto = fila * 18 + 1 + k * 3;
				if (posto > getCapienza()) 
					System.out.print("   ");  
				else if (posto <= getTotaleSpettatori()) System.out.print("[O]");
				else System.out.print("[ ]");
			}
			
			System.out.print("  ");
			
			for (int k = 0; k < 6; k++) {
				int posto = fila * 18 + 3 + k * 3;
				if (posto > getCapienza()) 
					System.out.print("   ");  
				else if (posto <= getTotaleSpettatori()) System.out.print("[O]");
				else System.out.print("[ ]");
			}
			
			System.out.println();
	}  
		
		System.out.println("Legenda: [O] = occupato  [ ] = libero");
	}
}

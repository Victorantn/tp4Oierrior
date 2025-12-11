package tp4Oierrior;

public class Plateau {
	private static int NB_CASES = 63;
	private Case[] cases;
	
	public Plateau() {
		cases = new Case[NB_CASES];
		for(int i = 1; i < NB_CASES; i++) {
			cases[i] = new Case(i);
		}
	}
	
	private void initialisationCasesSpecifique() {
		
	}
	
	public Case caseDebutPartie() {
		return cases[0];
	}
	
	public Case donnerCase(int numCase) {
		return cases[numCase];
	}
}

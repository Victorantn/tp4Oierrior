package tp4Oierrior;

public class Oie {
	
	
	private Couleur couleur;
	private Plateau plateau;
	private De de;
	private Case casePlateau;
	private Journal journal;
	
	
	public Oie(Couleur couleur, Plateau plateau, De de) {
		this.couleur = couleur;
		this.plateau = plateau;
		this.de = de;
	}
	
	
	
	public Plateau getPlateau() {
		return this.plateau;
	}
	
	
	public Couleur getCouleur() {
		return couleur;
	}
	
	
}

package tp4Oierrior;

public class JeuOie {
	
	private Oie[] oies ; //TODO arraylist<E> ?
	private int nbOie = 0;
	private Plateau plateau = new Plateau();
	private De de = new De();
	
	
	public JeuOie(int nbOieMax) {
		oies = new Oie[nbOieMax];
	}
	
	public void ajouterOie(String couleur) {
		Couleur c = Couleur.valueOf(couleur.toUpperCase());
		if(nbOie < oies.length) {
			oies[nbOie] = new Oie(c, plateau, de);
			nbOie++;
			
		} else {
			System.out.println("Impossible : Trop de joueur");
		}
	}
	
	
	public void jouer() {
		//TODO ...
	}
}

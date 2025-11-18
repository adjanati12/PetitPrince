package jeu;

public enum Shifumi {
	FEUILLE("Feuille"),
	CISEAUX("Ciseaux"),
	PIERRE("Pierre");
	
	private String type;
	
	private Shifumi(String type) {
		this.type=type;
	}
	
	public String toString() {
		return this.type;
	}
}

package jeu;

public class JeuShifumi extends JeuSimple {
	
	public JeuShifumi() {
		
	}
	
	@Override
	public int arbitrer(String c1, String c2) {
		if(Integer.parseInt(c1)>Integer.parseInt(c2)) {
			return -1;
		}else if (Integer.parseInt(c1)<Integer.parseInt(c2)) {
			return +1;
		}else {
			return 0;
		}
	}

	@Override
	public String jouerUnTour() {
		Shifumi[] choixPoss=Shifumi.values();
		java.util.Random rand = new java.util.Random();
		int resultat = rand.nextInt(0, choixPoss.length);
		return choixPoss[resultat].toString();
	}

}

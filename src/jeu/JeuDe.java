package jeu;
import java.util.random.*;
public class JeuDe extends JeuSimple {
	
	public JeuDe() {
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
		String s="";
		java.util.Random rand = new java.util.Random(); 
		int resultat = rand.nextInt(1, 7);
		return s+=resultat + "\n";
	}

}

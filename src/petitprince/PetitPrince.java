package petitprince;
import asteroide.Sujet;
import asteroide.console.ConsoleJavaBoy;

public class PetitPrince implements Sujet{
	private String nom;
	private int argent;
	private ConsoleJavaBoy console;
	private int cpt;
	
	public PetitPrince(String nom) {
		this.nom=nom;
		this.cpt=0;
		this.console=new ConsoleJavaBoy(this);
	}

	@Override
	public String getNom() {
		return this.nom;
	}

	@Override
	public int getArgent() {
		return this.argent;
	}

	@Override
	public void run() {
		this.console.parler("Hi !");
		this.console.seDirigerVers(0);
		cpt++;
	}

}

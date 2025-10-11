package ej.blocs;

import ej.PorteVerrouilleException;


public class Porte extends Bloc {

	private boolean verrouillee;

	public Porte(final int longueur, final int largeur, final int hauteur, final boolean verrouillee) {
		super(longueur, largeur, hauteur);
		this.verrouillee = verrouillee;
		this.couleur = Couleur.BLEU;

	}


	public boolean estVerrouillee() {
		return verrouillee;
	}

    public void Verouiller() throws PorteVerrouilleException {
        if (!this.verrouillee) {
            this.verrouillee = true;
        }else{
            throw new PorteVerrouilleException() ;
        }
    }
	
}

package ej;

import ej.blocs.Mur;
import ej.blocs.Porte;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {

    private static Logger logger = LogManager.getLogger(Main.class);

	public static void main(String[] args){
//		Kit kitDeDemarrage = new Kit();
//		kitDeDemarrage.afficherKit();

        logger.error("Test de logging");

        Porte PorteVerrouille = new Porte(1,1,1,false);
        Mur unMur = new Mur(1,1,1,false);
        try{
            PorteVerrouille.Verouiller();
            System.out.println("Effectué !!");
        }catch(PorteVerrouilleException e){
            logger.error("essaye de verrouiller une porte deja verouillée");
            System.out.println("La porte est deja Verrouillé hein bro !");
        }
	}
	
}

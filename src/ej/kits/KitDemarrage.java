package ej.kits;

import java.io.*;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Consumer;

import ej.blocs.IBloc;
import ej.exceptions.IllegalBlocException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class KitDemarrage {

	private Set<IBloc> blocs = new LinkedHashSet<IBloc>();
	private Set<String> motsCles = new LinkedHashSet<String>();

    private static Logger logger = LogManager.getLogger(KitDemarrage.class);

	public Set<IBloc> getBlocs() {
		return blocs;
	}
	
	public Set<String> getMotsCles() {
		return motsCles;
	}

	public KitDemarrage(final Set<IBloc> blocs) throws IllegalBlocException {
		this.blocs.addAll(blocs);

		motsCles.add("Cabane");
		motsCles.add("Muraille");
		motsCles.add("Maison");
	}

	public void afficherKit() {
		System.out.println("Nombre de blocs dans le kit : " + blocs.size());
		System.out.print("Liste des mots clés du kit : ");
        Consumer<String> fonctionAnnonyme = (motCle) -> System.out.print(motCle + " ");
        motsCles.forEach(fonctionAnnonyme);
//		for (String motCle : motsCles) {
//			System.out.print(motCle + " ");
//		}
	}

    public void Sauvegarder(){
        StringBuilder Builder = new StringBuilder();
        Builder.append("Kit de demarrage\n");
        for(String motCle : motsCles ){
            Builder.append(motCle + " ");
        }

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("Kit.txt"));
            writer.write(Builder.toString());
            writer.close();
        } catch (IOException e) {
            logger.error("impossible d'ecrire dans le fichier");
        }
    }

    public void charger(){
        try(BufferedReader reader = new BufferedReader(new FileReader("Kit.txt"))){
            String line = null;
            while((line = reader.readLine()) != null ){
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {

            logger.error("Le fichier kit.txt n'existe pas.");

        } catch (IOException e) {

            logger.error("Impossible de lire le fichier kit.txt");

        }
    }

}
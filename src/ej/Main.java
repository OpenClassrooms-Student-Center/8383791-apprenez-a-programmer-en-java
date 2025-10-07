package ej;

public class Main {

	public static void main(String[] args){
//		Kit kitDeDemarrage = new Kit();
//		kitDeDemarrage.afficherKit();
        Porte PorteVerrouille = new Porte(1,1,1,false);
        try{
            PorteVerrouille.Verouiller();
            System.out.println("Effectué !!");
        }catch(PorteVerrouilleException e){
            System.out.println("La porte est deja Verrouillé hein bro !");
        }
	}
	
}

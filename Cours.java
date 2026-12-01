package ecole;
import java.util.ArrayList;
import java.util.List;

public class Cours {
	 private String intitule;
	    private Enseignant responsable;
	    private List<Etudiant> etudiants = new ArrayList<>();

	    public Cours(String intitule, Enseignant responsable) {
	        this.intitule = intitule;
	        this.responsable = responsable;
	    }

	    public void inscrire(Etudiant e) {
	        etudiants.add(e);
	    }

	    public void afficherMeilleurEtudiant() {
	        if (etudiants.isEmpty()) {
	            System.out.println("Aucun étudiant inscrit.");
	            return;
	        }
	        Etudiant meilleur = etudiants.get(0);
	        for (Etudiant e : etudiants) {
	            if (e.calculerMoyenne() > meilleur.calculerMoyenne()) {
	                meilleur = e;
	            }
	        }
	        System.out.println("Meilleur étudiant du cours " + intitule + " : "
	            + meilleur.getPrenom() + " " + meilleur.getNom()
	            + " (moyenne " + meilleur.calculerMoyenne() + ")");
	    }

}

package ecole;

public class Etudiant extends Personne {
    private String matricule;
    private double[] notes;
    private int nbNotes;

    public Etudiant(String nom, String prenom, String email, String matricule) {
        super(nom, prenom, email);
        this.matricule = matricule;
        this.notes = new double[50];
        this.nbNotes = 0;
    }

    public String getMatricule() {
    	return matricule; 
    }

    public void ajouterNote(double note) {
        if (nbNotes < notes.length) {
            notes[nbNotes++] = note;
        } 
        else {
            System.out.println("Tableau de notes est plein");
        }
    }

    public double calculerMoyenne() {
        if (nbNotes == 0)
        	return 0;
        double somme = 0;
        double moyenne = 0;
        for (int i = 0; i < nbNotes; i++) {
            somme += notes[i];
        }
        moyenne = somme / nbNotes;
        return moyenne;
    }

    @Override
    public String getRole() {
        return "Étudiant";
    }

    @Override
    public void afficherInfo() {
        super.afficherInfo();
        System.out.println("Matricule : " + matricule);
        System.out.println("Moyenne : " + calculerMoyenne());
    }
}
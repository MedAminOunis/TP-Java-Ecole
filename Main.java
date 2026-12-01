package ecole;

public class Main {

	public static void main(String[] args) {
		Etudiant e1 = new Etudiant("Ben abess", "Ahmed", "ahmed@ecole.com", "A41");
        e1.ajouterNote(10);
        e1.ajouterNote(12.5);
        e1.ajouterNote(17);

        Etudiant e2 = new Etudiant("Trabelsi", "Lamia", "lamia@ecole.com", "A42");
        e2.ajouterNote(11);
        e2.ajouterNote(13);

        Enseignant p1 = new Enseignant("Garabaa", "Kathem", "kathem@ecole.com", "Java", 199);
        Enseignant p2 = new Enseignant("Mansouri", "Sonia", "sonia@ecole.com", "Bases de données", 77);

        Personne[] personnes = { e1, e2, p1, p2 };

        for (Personne p : personnes) {
            p.afficherInfo();
        }
        Cours c = new Cours("Programmation orientee objet", p1);
        c.inscrire(e1);
        c.inscrire(e2);
        c.afficherMeilleurEtudiant();
	}

}

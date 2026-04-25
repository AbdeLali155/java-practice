package Abstract;
public class Stockage {
    private Forme_geometrique[] liste;
    private int taille;
    private int i = 0;

    public Stockage(int taille) {
        this.taille = taille;
        liste = new Forme_geometrique[taille];
    }

    public void ajouter(Forme_geometrique f) {
        if (i < taille) {
            liste[i] = f;
            i++;
        } else {
            System.out.println("Stockage plein !");
        }
    }

    public void afficherForme() {
        for (int j = 0; j < i; j++) {
            liste[j].afficher();
        }
    }
}
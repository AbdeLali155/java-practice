package Abstract;
public class Main {
    public static void main(String[] args) {
        Stockage s = new Stockage(5);

        s.ajouter(new Rectangle(10, 5, 0, 0));
        s.ajouter(new Cercle(7, 3, 4));
        s.ajouter(new Rectangle(3, 8, 1, 2));

        s.afficherForme();
    }
}
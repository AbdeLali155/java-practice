package Abstract;
public class Cercle extends Forme_geometrique {
    private int rayon;

    public Cercle(int rayon, int x, int y) {
        this.rayon = rayon;
        initialiser(x, y);
    }

    @Override
    public double perimetre() { return 2 * Math.PI * rayon; }

    @Override
    public double surface() { return Math.PI * rayon * rayon; }

    @Override
    public void afficher() {
        System.out.println("Cercle: rayon=" + rayon
            + ", pos=(" + pos_x() + "," + pos_y() + ")"
            + ", périmètre=" + perimetre()
            + ", surface=" + surface());
    }
}
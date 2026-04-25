package Abstract;

public class Rectangle extends Forme_geometrique {
    private int lon;
    private int lar;

    public Rectangle(int lon, int lar, int x, int y) {
        this.lon = lon;
        this.lar = lar;
        initialiser(x, y);
    }

    @Override
    public double perimetre() { return 2 * (lon + lar); }

    @Override
    public double surface() { return lon * lar; }

    @Override
    public void afficher() {
        System.out.println("Rectangle: lon=" + lon + ", lar=" + lar
            + ", pos=(" + pos_x() + "," + pos_y() + ")"
            + ", périmètre=" + perimetre()
            + ", surface=" + surface());
    }
}
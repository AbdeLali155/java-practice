package Abstract;

public abstract class Forme_geometrique {
    private int positionx;
    private int positiony;

    public void initialiser(int x, int y) {
        this.positionx = x;
        this.positiony = y;
    }

    public int pos_x() { return positionx; }
    public int pos_y() { return positiony; }

    public abstract double perimetre();
    public abstract double surface();
    public abstract void afficher();
}
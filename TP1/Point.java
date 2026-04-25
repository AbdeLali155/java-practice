package TP1;  

public class Point {
    double abscisse;
    double ordonnee;

    public Point(double x, double y) {
        abscisse = x;
        ordonnee = y;
    }

    void deplace(double dx, double dy) {
        abscisse += dx;
        ordonnee += dy;
    }

    void affiche() {
        System.out.println("Point(" + abscisse + ", " + ordonnee + ")");
    }

    public static void main(String[] args) {
        Point p = new Point(3, 5);
        p.affiche();

        p.deplace(2, -1);
        p.affiche();
    }
}
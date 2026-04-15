import javax.swing.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        In in = new In("dados/usa13509.txt");

        int width = in.readInt();
        int height = in.readInt();

        ArrayList<Point> points = new ArrayList<>();
        Tour nearestTour = new Tour();
        Tour smallestTour = new Tour();
        while (!in.isEmpty()) {
            double x = in.readDouble();
            double y = in.readDouble();
            Point p = new Point(x, y);

            points.add(p);

            nearestTour.insertNearest(p);
            smallestTour.insertSmallest(p);
        }

        SwingUtilities.invokeLater(() -> {
            TSPVisualizer.showTours(width, height, points, nearestTour, smallestTour);

            System.out.println("Pontos carregados: " + points.size());
            System.out.println("Distância Nearest: " + nearestTour.length());
            System.out.println("Distância Smallest: " + smallestTour.length());
        });
    }
}
/* *****************************************************************************
 * Name: Hasit Nanda
 * NetID:
 * Precept:
 *
 * Description: This class defines the tour data type by implementing a Circular
 * Linked List and defining methods to allow for the implementation of two
 * heuristics to find good solutions to the TSP.
 **************************************************************************** */

public class Tour {
    private class Node {
        private Point p; 
        private Node next;
    }

    private Node start;

    // creates an empty tour
    public Tour() {
        start = new Node();
    }

    // creates the 4-point tour a->b->c->d->a (for debugging)
    public Tour(Point a, Point b, Point c, Point d) {
        start = new Node();
        Node b1 = new Node();
        Node c1 = new Node();
        Node d1 = new Node();

        start.p = a;
        b1.p = b;
        c1.p = c;
        d1.p = d;

        start.next = b1;
        b1.next = c1;
        c1.next = d1;
        d1.next = start;
    }

    public int size() {
        if (start.p == null) {
            return 0;
        } else {
            int counter = 0;
            Node current = start;
            do {
                counter++;
                current = current.next;
            } while (!current.equals(start));
            return counter;
        }
    }

    public double length() {
        if (start.p == null) {
            return 0.0;
        } else {
            double distance = 0.0;
            Node current = start;
            do {
                distance += current.p.distanceTo(current.next.p);
                current = current.next;
            } while (!current.equals(start));
            return distance;
        }
    }

    public String toString() {
        if (start.p == null) {
            return "";
        } else {
            Node current = start;
            StringBuilder str = new StringBuilder();
            do {
                str.append(current.p.toString() + "\n");
                current = current.next;
            } while (!current.equals(start));
            return str.toString();
        }
    }

    public void draw() {
        if (start.p != null && start.next != null) {
            Node current = start;
            do {
                current.p.drawTo(current.next.p);
                current = current.next;
            } while (!current.equals(start));
        }
    }

    //  NEAREST INSERTION
    public void insertNearest(Point p) {
        if (start.p == null) {
            start.p = p;
            start.next = start;
            return;
        }

        Node nearestNode = start;
        double minDistance = p.distanceTo(start.p);

        Node current = start;
        do {
            double currentDistance = p.distanceTo(current.p);
            if (currentDistance < minDistance) {
                minDistance = currentDistance;
                nearestNode = current;
            }
            current = current.next;
        } while (current != start);

        Node newNode = new Node();
        newNode.p = p;
        newNode.next = nearestNode.next;
        nearestNode.next = newNode;
    }

    //  SMALLEST INSERTION
    public void insertSmallest(Point p) {
        if (start.p == null) {
            start.p = p;
            start.next = start;
            return;
        }

        Node bestNode = null;
        double bestIncrease = Double.POSITIVE_INFINITY;

        Node current = start;
        do {
            Node nextNode = current.next;

            double increase = current.p.distanceTo(p)
                            + p.distanceTo(nextNode.p)
                            - current.p.distanceTo(nextNode.p);

            if (increase < bestIncrease) {
                bestIncrease = increase;
                bestNode = current;
            }

            current = current.next;

        } while (current != start);

        Node newNode = new Node();
        newNode.p = p;
        newNode.next = bestNode.next;
        bestNode.next = newNode;
    }
}

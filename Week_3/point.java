import java.util.Objects;

public class point {
    private int x;
    private int y;

    point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        point p = (point) obj;

        return x == p.x && y == p.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    public static void main(String[] args) {

        point[] points = new point[5];

        points[0] = new point(2, 3);
        points[1] = new point(1, 3);
        points[2] = new point(4, 5);
        points[3] = new point(9, 7);
        points[4] = new point(4, 5); // duplicate

        int count = 0;

        for (int i = 0; i < points.length; i++) {

            boolean found = false;

            for (int j = 0; j < i; j++) {

                if (points[i].equals(points[j])) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println(points[i]);
                count++;
            }
        }

        System.out.println("Distinct: " + count);
    }
}
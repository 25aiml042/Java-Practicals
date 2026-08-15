public class Driver {
    public static void main(String[] args) {

        point[] points = {
            new point(1, 2),
            new point(3, 4),
            new point(1, 2),
            new point(5, 6),
            new point(3, 4)
        };

        int distinct = 0;

        for (int i = 0; i < points.length; i++) {

            boolean alreadyExists = false;

            for (int j = 0; j < i; j++) {

                if (points[i].equals(points[j])) {
                    alreadyExists = true;
                    break;
                }
            }

            if (!alreadyExists) {
                distinct++;
            }
        }

        System.out.println("Distinct: " + distinct);
    }
}
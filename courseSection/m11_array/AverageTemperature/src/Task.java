
public class Task {
    public static void main(String[] args) {
        System.out.println(averageTemperature(new double[]{80.0, 88.0, 88.0, 84.0, 82.0, 78.0, 60.0, 68.0}));
    }

    public static double averageTemperature(double[] temps) {
        double sum = 0;
        for (double temp : temps) {
            sum += temp;
        }
        return sum / temps.length;
    }
}
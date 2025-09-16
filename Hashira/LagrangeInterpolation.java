import java.io.BufferedReader;
import java.io.FileReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LagrangeInterpolation {

    // Function to compute f(0) using Lagrange formula
    public static double findConstantTerm(long[] xs, long[] ys) {
        double result = 0.0;

        for (int i = 0; i < 3; i++) {
            double term = ys[i];
            for (int j = 0; j < 3; j++) {
                if (i != j) {
                    term *= (0.0 - xs[j]) / (xs[i] - xs[j]);
                }
            }
            result += term;
        }
        return result;
    }

    // Reads the first 3 points from input.json, using their base and value
    public static long[][] readPointsFromJson(String filename) {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line.trim());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        String json = sb.toString();
        // Pattern to match: "1": { "base": "...", "value": "..." }
        Pattern p = Pattern.compile("\"(\\d+)\"\\s*:\\s*\\{\\s*\"base\"\\s*:\\s*\"(\\d+)\",\\s*\"value\"\\s*:\\s*\"([0-9a-zA-Z]+)\"");
        Matcher m = p.matcher(json);

        long[][] points = new long[3][2];
        int idx = 0;
        while (m.find() && idx < 3) {
            long x = Long.parseLong(m.group(1)); // key as x
            int base = Integer.parseInt(m.group(2));
            String valueStr = m.group(3);
            long y = Long.parseLong(valueStr, base);
            points[idx][0] = x;
            points[idx][1] = y;
            idx++;
        }
        return points;
    }

    public static void main(String[] args) {
        long[][] points = readPointsFromJson("input2.json");
        long[] xs = { points[0][0], points[1][0], points[2][0] };
        long[] ys = { points[0][1], points[1][1], points[2][1] };

        double constantTerm = findConstantTerm(xs, ys);
        System.out.println("Constant term f(0) = " + constantTerm);
    }
}
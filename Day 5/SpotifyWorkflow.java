import java.io.*;
import java.util.*;

public class SpotifyWorkflow {

    // Generate input.txt with random numbers
    static void generateInputFile(String filename, int n) throws IOException {
        Random rand = new Random();
        BufferedWriter bw = new BufferedWriter(new FileWriter(filename));
        for (int i = 0; i < n; i++) {
            bw.write(String.valueOf(rand.nextInt(100))); // numbers 0-99
            bw.newLine();
        }
        bw.close();
    }

    static List<Integer> readNumbers(String filename) throws IOException {
        List<Integer> numbers = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;
        while ((line = br.readLine()) != null) {
            numbers.add(Integer.parseInt(line.trim()));
        }
        br.close();
        return numbers;
    }

    static void squareNumbers(List<Integer> numbers, String outputFile) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile));
        for (int n : numbers) {
            bw.write(String.valueOf(n * n));
            bw.newLine();
        }
        bw.close();
    }

    static int sumSquares(String inputFile, String outputFile) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(inputFile));
        int sum = 0;
        String line;
        while ((line = br.readLine()) != null) {
            sum += Integer.parseInt(line.trim());
        }
        br.close();

        BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile));
        bw.write(String.valueOf(sum));
        bw.close();

        return sum;
    }

    public static void main(String[] args) {
        try {
            String inputFile = "input.txt";
            String squaredFile = "squared.txt";
            String sumFile = "sum.txt";

            // Generate input.txt if not exists
            File file = new File(inputFile);
            if (!file.exists()) {
                generateInputFile(inputFile, 10); // 10 random numbers
                System.out.println("Generated input.txt with random numbers.");
            }

            // Step 1: Read numbers
            List<Integer> numbers = readNumbers(inputFile);
            System.out.println("Input numbers: " + numbers);

            // Step 2: Square numbers
            squareNumbers(numbers, squaredFile);
            List<Integer> squaredNumbers = readNumbers(squaredFile);
            System.out.println("Squared numbers: " + squaredNumbers);

            // Step 3: Sum squared numbers
            int sum = sumSquares(squaredFile, sumFile);
            System.out.println("Sum of squared numbers: " + sum);

            System.out.println("Workflow completed successfully!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

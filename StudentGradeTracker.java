 import java.util.ArrayList;
import java.util.Scanner;

    public class StudentGradeTracker {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            ArrayList<String> names = new ArrayList<>();
            ArrayList<Double> marks = new ArrayList<>();

            System.out.print("Enter number of students: ");
            int n = sc.nextInt();
            sc.nextLine();

            if (n <= 0) {
                System.out.println("Number of students must be positive.");
                sc.close();
                return;
            }

            // Input student names and marks
            for (int i = 0; i < n; i++) {
                System.out.println("\nStudent " + (i + 1));

                System.out.print("Enter student name: ");
                String name = sc.nextLine();

                double score;
                while (true) {
                    System.out.print("Enter marks (0-100): ");

                    if (sc.hasNextDouble()) {
                        score = sc.nextDouble();
                        sc.nextLine();

                        if (score >= 0 && score <= 100) {
                            break;
                        }
                    } else {
                        sc.nextLine();
                    }

                    System.out.println("Invalid marks! Enter a value from 0 to 100.");
                }

                names.add(name);
                marks.add(score);
            }

            // Calculate average, highest and lowest scores
            double total = 0;
            double highest = marks.get(0);
            double lowest = marks.get(0);

            for (int i = 0; i < marks.size(); i++) {
                double score = marks.get(i);
                total += score;

                if (score > highest) {
                    highest = score;
                }

                if (score < lowest) {
                    lowest = score;
                }
            }

            double average = total / n;

            // Display student report
            System.out.println("\n========== STUDENT GRADE REPORT ==========");

            for (int i = 0; i < n; i++) {
                System.out.printf("%s - %.2f marks%n",
                        names.get(i), marks.get(i));
            }

            System.out.println("------------------------------------------");
            System.out.printf("Average Score : %.2f%n", average);
            System.out.printf("Highest Score : %.2f%n", highest);
            System.out.printf("Lowest Score  : %.2f%n", lowest);

            System.out.println("==========================================");

            sc.close();
        }
    }




import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 5 tollab w kol wa7d 3ndo 3 mawad
        String[] names = new String[5];
        double[][] grades = new double[5][3];

        // bnd5l asamy el tollab w el drgat
        for(int i = 0; i < 5; i++) {
            System.out.print("Enter name for student " + (i + 1) + ": ");
            names[i] = input.next();

            for (int j = 0; j < 3; j++) {
                double g = -1;
                // bn-check en el daraga mn 0 l 100
                while(g < 0 || g > 100) {
                    System.out.print("Enter grade for subject " + (j + 1) + ": ");
                    g = input.nextDouble();
                    if (g < 0 || g > 100) {
                        System.out.println("Invalid grade.");
                    }
                }
                grades[i][j] = g;
            }
        }

        int choice = -1;

        while (choice != 0) {
            System.out.println("\n1. Show All Students names.");
            System.out.println("2. Show all Students grades in each subject.");
            System.out.println("3. Search Student by name.");
            System.out.println("4. Count Passed Students");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    // bntba3 el asamy kolha
                    for(int i = 0; i < 5; i++) {
                        System.out.println((i + 1) + ". " + names[i]);
                    }
                    break;

                case 2:
                    // drgat kol taleb + el letter grade
                    for (int i = 0; i < 5; i++) {
                        System.out.println(names[i] + ":");
                        for(int j = 0; j < 3; j++) {
                            System.out.println("  Subject " + (j + 1) + ": " + grades[i][j] + " (" + getLetter(grades[i][j]) + ")");
                        }
                    }

                    // bonus: average w a3la daraga f kol mada
                    for (int j = 0; j < 3; j++) {
                        double sum = 0;
                        double highest = grades[0][j];
                        for (int i = 0; i < 5; i++) {
                            sum += grades[i][j];
                            if(grades[i][j] > highest) {
                                highest = grades[i][j];
                            }
                        }
                        System.out.println("Subject " + (j + 1) + " Average: " + (sum / 5) + ", Highest: " + highest);
                    }
                    break;

                case 3:
                    // search bl esm
                    System.out.print("Enter student name: ");
                    String searchName = input.next();
                    boolean found = false;

                    for(int i = 0; i < 5; i++) {
                        if (names[i].equalsIgnoreCase(searchName)) {
                            found = true;
                            System.out.println(names[i] + ":");
                            for (int j = 0; j < 3; j++) {
                                System.out.println("  Subject " + (j + 1) + ": " + grades[i][j] + " (" + getLetter(grades[i][j]) + ")");
                            }
                            break;
                        }
                    }
                    if(!found) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    // bn3ed el nag7een (el average >= 50)
                    int passed = 0;
                    for (int i = 0; i < 5; i++) {
                        double total = 0;
                        for (int j = 0; j < 3; j++) {
                            total += grades[i][j];
                        }
                        if((total / 3) >= 50) {
                            passed++;
                        }
                    }
                    System.out.println("Passed students: " + passed);
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // function el bonus 3shan tgeb el letter mn A l F
    public static char getLetter(double grade) {
        if(grade >= 85) return 'A';
        else if(grade >= 75) return 'B';
        else if(grade >= 65) return 'C';
        else if(grade >= 50) return 'D';
        else return 'F';
    }
}

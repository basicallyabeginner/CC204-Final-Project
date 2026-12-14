import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

class Applicant {
    int id;
    String name;
    double examScore;       
    int experience;         
    double interviewRating; 

    public Applicant(int id, String name, double examScore, int experience, double interviewRating) {
        this.id = id;
        this.name = name;
        this.examScore = examScore;
        this.experience = experience;
        this.interviewRating = interviewRating;
    }

    public double getOverallScore() {
        double expPoints = Math.min(experience * 10, 100); 
        double interviewPoints = interviewRating * 10;     
        return (examScore * 0.5) + (expPoints * 0.2) + (interviewPoints * 0.3);
    }

    public void display() {
        System.out.printf("ID: %-5d | Name: %-18s | Exam: %-6.1f | Exp: %-2d yrs | Interview: %-4.1f | Overall: %.1f%n",
                id, name, examScore, experience, interviewRating, getOverallScore());
    }
}

public class ApplicantRanking {
    static ArrayList<Applicant> applicants = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static int nextId = 1;

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n=== HR APPLICANT RANKING ===");
            System.out.println("Total Applicants: " + applicants.size());
            System.out.println("1. Add New Applicant");
            System.out.println("2. Generate 5,000 Sample Applicants");
            System.out.println("3. View Top Candidates (with Merge Sort)");
            System.out.println("4. Search Applicant by ID");
            System.out.println("5. Update Applicant Details");
            System.out.println("6. Delete Applicant");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    createApplicant();
                    break;
                case 2:
                    generateSampleApplicants(5000);
                    break;
                case 3:
                    rankAndViewTopCandidates();
                    break;
                case 4:
                    searchApplicant();
                    break;
                case 5:
                    updateApplicant();
                    break;
                case 6:
                    deleteApplicant();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }

    static void createApplicant() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Exam Score (0 - 100): ");
        double exam = sc.nextDouble();

        System.out.print("Enter Years of Experience: ");
        int exp = sc.nextInt();

        System.out.print("Enter Interview Rating (0 - 10): ");
        double interview = sc.nextDouble();
        sc.nextLine();

        Applicant newApp = new Applicant(nextId++, name, exam, exp, interview);
        applicants.add(newApp);
        System.out.println("Applicant added successfully! Assigned ID: " + newApp.id);
    }

    static void generateSampleApplicants(int count) {
        Random rand = new Random();
        for (int i = 0; i < count; i++) {
            String name = "Applicant_" + nextId;
            double exam = 50 + (rand.nextDouble() * 50);         
            int exp = rand.nextInt(16);                          
            double interview = 4 + (rand.nextDouble() * 6);      
            applicants.add(new Applicant(nextId++, name, exam, exp, interview));
        }
        System.out.println(count + " sample applicants generated.");
    }

    static void rankAndViewTopCandidates() {
        if (applicants.isEmpty()) {
            System.out.println("No applicants found.");
            return;
        }

        System.out.println("\nChoose Sorting Criteria (Highest to Lowest):");
        System.out.println("1. Examination Score");
        System.out.println("2. Years of Experience");
        System.out.println("3. Interview Rating");
        System.out.println("4. Overall Combined Rank");
        System.out.print("Select criteria: ");
        int criteria = sc.nextInt();

        System.out.print("How many top candidates do you want to display? ");
        int topN = sc.nextInt();
        sc.nextLine();

        long startTime = System.currentTimeMillis();
        applicants = mergeSort(applicants, criteria);
        long endTime = System.currentTimeMillis();

        System.out.println("\n--- TOP CANDIDATES (Sorted in " + (endTime - startTime) + " ms) ---");
        int limit = Math.min(topN, applicants.size());
        for (int i = 0; i < limit; i++) {
            System.out.print("#" + (i + 1) + " ");
            applicants.get(i).display();
        }
    }

    static void searchApplicant() {
        System.out.print("Enter Applicant ID to search: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Applicant a : applicants) {
            if (a.id == id) {
                a.display();
                return;
            }
        }
        System.out.println("Applicant with ID " + id + " not found.");
    }

    static void updateApplicant() {
        System.out.print("Enter Applicant ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Applicant a : applicants) {
            if (a.id == id) {
                System.out.println("Current record:");
                a.display();

                System.out.print("Enter New Name: ");
                a.name = sc.nextLine();

                System.out.print("Enter New Exam Score (0 - 100): ");
                a.examScore = sc.nextDouble();

                System.out.print("Enter New Years of Experience: ");
                a.experience = sc.nextInt();

                System.out.print("Enter New Interview Rating (0 - 10): ");
                a.interviewRating = sc.nextDouble();
                sc.nextLine();

                System.out.println("Applicant updated successfully!");
                return;
            }
        }
        System.out.println("Applicant with ID " + id + " not found.");
    }

    static void deleteApplicant() {
        System.out.print("Enter Applicant ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < applicants.size(); i++) {
            if (applicants.get(i).id == id) {
                applicants.remove(i);
                System.out.println("Applicant deleted successfully!");
                return;
            }
        }
        System.out.println("Applicant with ID " + id + " not found.");
    }

    static ArrayList<Applicant> mergeSort(ArrayList<Applicant> list, int criteria) {
        if (list.size() <= 1) {
            return list;
        }

        int mid = list.size() / 2;
        ArrayList<Applicant> left = new ArrayList<>(list.subList(0, mid));
        ArrayList<Applicant> right = new ArrayList<>(list.subList(mid, list.size()));

        left = mergeSort(left, criteria);
        right = mergeSort(right, criteria);

        return merge(left, right, criteria);
    }

    static ArrayList<Applicant> merge(ArrayList<Applicant> left, ArrayList<Applicant> right, int criteria) {
        ArrayList<Applicant> result = new ArrayList<>();
        int i = 0; 
        int j = 0; 

        while (i < left.size() && j < right.size()) {
            if (comesFirst(left.get(i), right.get(j), criteria)) {
                result.add(left.get(i));
                i++;
            } else {
                result.add(right.get(j));
                j++;
            }
        }

        while (i < left.size()) {
            result.add(left.get(i));
            i++;
        }
        while (j < right.size()) {
            result.add(right.get(j));
            j++;
        }

        return result;
    }

    static boolean comesFirst(Applicant a, Applicant b, int criteria) {
        if (criteria == 1) {
            return a.examScore >= b.examScore;
        } else if (criteria == 2) {
            return a.experience >= b.experience;
        } else if (criteria == 3) {
            return a.interviewRating >= b.interviewRating;
        } else {
            return a.getOverallScore() >= b.getOverallScore();
        }
    }
}
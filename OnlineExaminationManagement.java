import java.util.*;

public class OnlineExaminationManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> questions = new ArrayList<>();
        HashSet<Integer> registeredStudents = new HashSet<>();
        HashMap<Integer, Integer> scores = new HashMap<>();
        Queue<Integer> waitingList = new LinkedList<>();

        while (true) {

            System.out.println("\n===== ONLINE EXAMINATION MANAGEMENT SYSTEM =====");
            System.out.println("1. Register Student");
            System.out.println("2. Add Question");
            System.out.println("3. Display Questions");
            System.out.println("4. Evaluate Student Score");
            System.out.println("5. Display Results");
            System.out.println("6. Display Registered Students");
            System.out.println("7. Display Waiting List");
            System.out.println("8. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    if (registeredStudents.add(id)) {
                        waitingList.add(id);
                        System.out.println("Student Registered Successfully.");
                    } else {
                        System.out.println("Student Already Registered.");
                    }
                    break;

                case 2:
                    sc.nextLine();

                    System.out.print("Enter Question: ");
                    String question = sc.nextLine();

                    questions.add(question);
                    System.out.println("Question Added Successfully.");
                    break;

                case 3:
                    if (questions.isEmpty()) {
                        System.out.println("No Questions Available.");
                    } else {
                        System.out.println("\nQuestion List:");

                        for (int i = 0; i < questions.size(); i++) {
                            System.out.println((i + 1) + ". " + questions.get(i));
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter Student ID: ");
                    id = sc.nextInt();

                    if (registeredStudents.contains(id)) {

                        System.out.print("Enter Score: ");
                        int score = sc.nextInt();

                        scores.put(id, score);
                        waitingList.remove(id);

                        System.out.println("Score Recorded Successfully.");
                    } else {
                        System.out.println("Student Not Registered.");
                    }
                    break;

                case 5:
                    if (scores.isEmpty()) {
                        System.out.println("No Results Available.");
                    } else {

                        TreeMap<Integer, Integer> resultMap =
                                new TreeMap<>(scores);

                        System.out.println("\n===== EXAMINATION RESULTS =====");

                        for (Map.Entry<Integer, Integer> entry :
                                resultMap.entrySet()) {

                            System.out.println(
                                    "Student ID: " + entry.getKey()
                                    + " | Score: " + entry.getValue());
                        }
                    }
                    break;

                case 6:
                    if (registeredStudents.isEmpty()) {
                        System.out.println("No Registered Students.");
                    } else {

                        System.out.println("\nRegistered Students:");

                        for (Integer studentId : registeredStudents) {

                            int score =
                                    scores.getOrDefault(studentId, 0);

                            System.out.println(
                                    "Student ID: " + studentId
                                    + " | Score: " + score);
                        }
                    }
                    break;

                case 7:
                    if (waitingList.isEmpty()) {
                        System.out.println("Waiting List is Empty.");
                    } else {

                        System.out.println("\nStudents in Waiting List:");

                        for (Integer studentId : waitingList) {
                            System.out.println("Student ID: " + studentId);
                        }
                    }
                    break;

                case 8:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}

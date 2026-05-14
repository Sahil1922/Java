import java.io.*;
import java.util.*;

public class ObjectSerializationQuestionBank {

    static class Question implements Serializable {
        String question;
        boolean answer;

        Question(String question, boolean answer) {
            this.question = question;
            this.answer = answer;
        }
    }

    static Scanner sc = new Scanner(System.in);

    public static void createQuestionBank() {

        try (
            ObjectOutputStream oos =
                new ObjectOutputStream(new FileOutputStream("questions.dat"))
        ) {

            System.out.print("Enter no. of questions: ");
            int n = sc.nextInt();
            sc.nextLine();

            for (int i = 0; i < n; i++) {

                System.out.print("Enter question: ");
                String question = sc.nextLine();

                System.out.print("Enter answer (true/false): ");
                boolean answer = sc.nextBoolean();
                sc.nextLine();

                oos.writeObject(new Question(question, answer));
            }

            System.out.println("Question bank created!\n");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    public static void takeTest() {

        int score = 0;
        int total = 0;

        try (
            ObjectInputStream ois =
                new ObjectInputStream(new FileInputStream("questions.dat"))
        ) {

            System.out.println("\n++++ TEST STARTED ++++");

            while (true) {

                try {

                    Question q = (Question) ois.readObject();

                    System.out.println("\n" + q.question);
                    System.out.print("Enter your answer (true/false): ");

                    boolean userAnswer = sc.nextBoolean();

                    if (userAnswer == q.answer) {
                        score++;
                    }

                    total++;

                } catch (EOFException e) {
                    break;
                }
            }

            System.out.println("\n+++ TEST COMPLETED +++");
            System.out.println("Your Score: " + score + "/" + total);

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    public static void main(String[] args) {

        System.out.println("1. Create Question Bank");
        System.out.println("2. Take Test");
        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                createQuestionBank();
                break;

            case 2:
                takeTest();
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }
}
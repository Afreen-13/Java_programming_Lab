 
import java.util.Scanner;

// Parent class
abstract class Question {
    String question;
    int marks;
    Question(String question, int marks) {
        this.question = question;
        this.marks = marks;
    }

    abstract void displayQuestion();

    abstract boolean checkAnswer(String answer);
}

// Child class for MCQ questions
class MCQ extends Question {
    String[] options;
    String correctAnswer;

    MCQ(String question, String[] options, String correctAnswer) {
        super(question, 1);
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    @Override
    void displayQuestion() {
        System.out.println(question);

        for (int i = 0; i < options.length; i++) {
            System.out.println((char)('A' + i) + ". " + options[i]);
        }
    }

    @Override
    boolean checkAnswer(String answer) {
        if (!answer.matches("[A-Da-d]")) {
            throw new IllegalArgumentException(
                "Invalid input! Enter A, B, C or D."
            );
        }

        return answer.equalsIgnoreCase(correctAnswer);
    }
}

// Child class for True/False questions
class TrueFalse extends Question {
    boolean correctAnswer;

    TrueFalse(String question, boolean correctAnswer) {
        super(question, 1);
        this.correctAnswer = correctAnswer;
    }

    @Override
    void displayQuestion() {
        System.out.println(question);
        System.out.println("T. True");
        System.out.println("F. False");
    }

    @Override
    boolean checkAnswer(String answer) {
        if (!answer.equalsIgnoreCase("T") &&
            !answer.equalsIgnoreCase("F")) {
            throw new IllegalArgumentException(
                "Invalid input! Enter T or F."
            );
        }

        boolean userAnswer = answer.equalsIgnoreCase("T");
        return userAnswer == correctAnswer;
    }
}

// Main class
public class practical12{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Creating different types of questions
        Question[] questions = {
            new MCQ(
                "1. Which language is used for Java programming?",
                new String[]{"Python", "Java", "C", "HTML"},
                "B"
            ),

            new TrueFalse(
                "2. Java supports inheritance.",
                true
            ),

            new MCQ(
                "3. Which keyword is used to inherit a class in Java?",
                new String[]{"implements", "extends", "import", "this"},
                "B"
            ),

            new TrueFalse(
                "4. Java is a platform-independent language.",
                true
            )
        };

        int score = 0;

        System.out.println("================================");
        System.out.println("     ONLINE EXAMINATION SYSTEM");
        System.out.println("================================");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.println("\nWelcome, " + name);
        System.out.println("Total Questions: " + questions.length);
        System.out.println("Each question carries 1 mark.");

        // Conducting examination
        for (Question q : questions) {

            System.out.println("\n--------------------------------");

            q.displayQuestion();

            while (true) {
                try {
                    System.out.print("Enter your answer: ");
                    String answer = sc.nextLine().trim();

                    if (answer.isEmpty()) {
                        throw new IllegalArgumentException(
                            "Answer cannot be empty!"
                        );
                    }

                    // Polymorphism
                    if (q.checkAnswer(answer)) {
                        System.out.println("Correct Answer!");
                        score += q.marks;
                    } else {
                        System.out.println("Wrong Answer!");
                    }

                    break;

                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                    System.out.println("Please try again.");
                }
            }
        }

        // Displaying final result
        System.out.println("\n================================");
        System.out.println("       EXAMINATION RESULT");
        System.out.println("================================");

        System.out.println("Student Name: " + name);
        System.out.println("Total Marks: " + questions.length);
        System.out.println("Obtained Marks: " + score);

        double percentage =
            (score * 100.0) / questions.length;

        System.out.println("Percentage: " + percentage + "%");

        if (percentage >= 40) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }

        System.out.println("================================");
        System.out.println("Thank you for attending the exam!");

        sc.close();
    }
}
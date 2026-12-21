
abstract class Question {
    String questionText;
    final int maxMarks;

    Question(String text, int marks) {
        questionText = text;
        maxMarks = marks;
    }

    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + maxMarks);
    }

    abstract int evaluateAnswer(String answer);
}

class MCQ extends Question {
    String correctAnswer;

    MCQ(String text, int marks, String correct) {
        super(text, marks);
        correctAnswer = correct;
    }

    @Override
    int evaluateAnswer(String answer) {
        return correctAnswer.equalsIgnoreCase(answer)
                ? maxMarks : 0;
    }
}

class Descriptive extends Question {
    String expectedKeyword;

    Descriptive(String text, int marks, String keyword) {
        super(text, marks);
        expectedKeyword = keyword;
    }

    @Override
    int evaluateAnswer(String answer) {
        return answer.toLowerCase().contains(
            expectedKeyword.toLowerCase()) ? maxMarks : 0;
    }
}

public class Main {
    public static void main(String[] args) {

        Question q1 = new MCQ(
            "Java is a programming language?",
            5, "Yes");

        Question q2 = new Descriptive(
            "Explain inheritance",
            10, "parent");

        q1.displayQuestion();
        System.out.println("Marks: " + q1.evaluateAnswer("Yes"));

        q2.displayQuestion();
        System.out.println("Marks: " +
            q2.evaluateAnswer("Child gets properties from parent"));
    }
}

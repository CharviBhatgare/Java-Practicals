
import java.util.Scanner;

class Question {

    public String question;

    Question(String question) {
        this.question = question;
    }

    void display() {
        System.out.println("Question: " + question);
    }

    boolean CheckAns(String answer) {
        return false;
    }
}

class MCQ extends Question {

    String[] Options;
    String answer;

    MCQ(String question, String[] Options, String answer) {
        super(question);
        this.Options = Options;
        this.answer = answer;
    }

    @Override
    void display() {
        super.display();

        for (int i = 0; i < Options.length; i++) {
            System.out.println((i + 1) + ". " + Options[i]);
        }
    }

    @Override
    boolean CheckAns(String ans) {
        try {
            int choice = Integer.parseInt(ans);

            if (choice < 1 || choice > Options.length) {
                return false;
            }

            return Options[choice - 1].equalsIgnoreCase(answer);

        } catch (NumberFormatException e) {
            return false;
        }
    }
}

class TrueFalse extends Question {

    String answer;

    TrueFalse(String question, String answer) {
        super(question);
        this.answer = answer;
    }

    @Override
    void display() {
        super.display();
        System.out.println("1. True");
        System.out.println("2. False");
    }

   @Override
boolean CheckAns(String ans) {
    if (ans.equalsIgnoreCase(answer)) {
        return true;
    }
    else {
        return false;
    }
}
    }


class p12 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Question[] questions = {

            new MCQ(
                "Which HTML tag is used to create a hyperlink?",
                new String[]{"<link>", "<href>", "<a>", "<hyperlink>"},
                "<a>"
            ),

            new MCQ(
                "Which HTML tag is used to insert an image?",
                new String[]{"<image>", "<img>", "<pic>", "<src>"},
                "<img>"
            ),

            new TrueFalse(
                "HTML stands for Hyper Text Markup Language.",
                "True"
            ),

            new TrueFalse(
                "CSS is a programming language.",
                "False"
            ),

            new MCQ(
                "Which HTML tag is used to create a paragraph?",
                new String[]{"<h1>", "<br>", "<p>", "<div>"},
                "<p>"
            )
        };

        int score = 0;
        int totalQuestions = questions.length;

        for (int i = 0; i < questions.length; i++) {

            System.out.println("\nQuestion " + (i + 1));

            questions[i].display();

            System.out.print("Enter Your Ans: ");
            String answer = sc.nextLine();

            if (questions[i].CheckAns(answer)) {
                System.out.println("Correct Answer!");
                score++;
            }
            else {
                System.out.println("Wrong Answer!");
            }
        }

        System.out.println("\nScore: " + score);
        System.out.println("Total Number Of Questions: " + totalQuestions);

        sc.close();
    }
}

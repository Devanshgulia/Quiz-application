package quiz.app;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Quiz extends JFrame implements ActionListener {

    String questions[][] = new String[10][5];
    String answers[][] = new String[10][2];
    String useranswers[][] = new String[10][1];
    JLabel qno, question;
    JRadioButton opt1, opt2, opt3, opt4;
    ButtonGroup groupoptions;
    JButton next, submit, lifeline;

    // Not static: every new quiz must start at question 1 with a score of 0
    int timer = 15;
    int count = 0;
    int score = 0;

    // Calls tick() once a second without blocking the window
    Timer countdown = new Timer(1000, e -> tick());

    String name;
    String subject;

    Quiz(String name, String subject) {
        this.name = name;
        this.subject = subject;
        setBounds(50, 0, 1440, 850);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);
        //setUndecorated(true);
        setLayout(null);


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/quiz.png"));
        JLabel image = new JLabel(i1);
        image.setBounds(0, 0, 1440, 392);
        add(image);


        qno = new JLabel();
        qno.setBounds(100, 450, 50, 30);
        qno.setFont(new Font("Tahoma", Font.PLAIN, 24));
        add(qno);

        question = new JLabel();
        question.setBounds(150, 450, 900, 30);
        question.setFont(new Font("Tahoma", Font.PLAIN, 24));
        add(question);

        // Load questions based on subject
        loadQuestionsForSubject();

        opt1 = new JRadioButton();
        opt1.setBounds(170, 520, 700, 30);
        opt1.setBackground(Color.WHITE);
        opt1.setFont(new Font("Dialog", Font.PLAIN, 20));
        add(opt1);

        opt2 = new JRadioButton();
        opt2.setBounds(170, 560, 700, 30);
        opt2.setBackground(Color.WHITE);
        opt2.setFont(new Font("Dialog", Font.PLAIN, 20));
        add(opt2);

        opt3 = new JRadioButton();
        opt3.setBounds(170, 600, 700, 30);
        opt3.setBackground(Color.WHITE);
        opt3.setFont(new Font("Dialog", Font.PLAIN, 20));
        add(opt3);

        opt4 = new JRadioButton();
        opt4.setBounds(170, 640, 700, 30);
        opt4.setBackground(Color.WHITE);
        opt4.setFont(new Font("Dialog", Font.PLAIN, 20));
        add(opt4);

        groupoptions = new ButtonGroup();
        groupoptions.add(opt1);
        groupoptions.add(opt2);
        groupoptions.add(opt3);
        groupoptions.add(opt4);

        next = new JButton("Next");
        next.setBounds(700, 750, 200, 30);
        next.setFont(new Font("Tahoma", Font.PLAIN, 18));
        next.setBackground(new Color(22, 99, 54));
        next.setForeground(Color.WHITE);
        next.addActionListener(this);
        next.setOpaque(true);
        next.setBorderPainted(false);
        add(next);

        lifeline = new JButton("Help");
        lifeline.setBounds(930, 750, 200, 30);
        lifeline.setFont(new Font("Tahoma", Font.PLAIN, 18));
        lifeline.setBackground(new Color(22, 99, 54));
        lifeline.setForeground(Color.WHITE);
        lifeline.addActionListener(this);
        lifeline.setOpaque(true);
        lifeline.setBorderPainted(false);
        add(lifeline);

        submit = new JButton("Submit");
        submit.setBounds(1150, 750, 200, 30);
        submit.setForeground(Color.BLACK);
        submit.setFont(new Font("Tahoma", Font.PLAIN, 18));
        submit.setBackground(new Color(255, 215, 0));
        submit.setOpaque(true);
        submit.setBorderPainted(false);
        submit.addActionListener(this);
        submit.setEnabled(false);
        add(submit);

        start(count);

        setVisible(true);
        countdown.start();
    }

    private void loadQuestionsForSubject() {
        switch (subject) {
            case "Java":
                loadJavaQuestions();
                break;
            case "Physics":
                loadPhysicsQuestions();
                break;
            case "Maths":
                loadMathsQuestions();
                break;
            default:
                loadJavaQuestions(); // Default to Java questions
        }
    }

    private void loadJavaQuestions() {
        questions[0][0] = "Number of primitive data types in Java are ?";
        questions[0][1] = "6";
        questions[0][2] = "7";
        questions[0][3] = "8";
        questions[0][4] = "9";
        answers[0][1] = "8";

        questions[1][0] = "What is the size of float and double in java ?";
        questions[1][1] = "32 and 64";
        questions[1][2] = "32 and 32";
        questions[1][3] = "64 and 64";
        questions[1][4] = "64 and 32";
        answers[1][1] = "32 and 64";

        questions[2][0] = "Which of these conversions needs an explicit cast ?";
        questions[2][1] = "Byte to int";
        questions[2][2] = "Int to Long";
        questions[2][3] = "Long to int";
        questions[2][4] = "Short to int";

        questions[3][0] = "When an array is passed to a method, what does the method receive ?";
        questions[3][1] = "The reference of the array";
        questions[3][2] = "A copy of the array";
        questions[3][3] = "Length of the array";
        questions[3][4] = "Copy of first element";

        questions[4][0] = "Arrays in java are ?";
        questions[4][1] = "Object References";
        questions[4][2] = "Objects";
        questions[4][3] = "Primitive data type";
        questions[4][4] = "None";

        questions[5][0] = "When is the object created with new keyword ?";
        questions[5][1] = "At run time";
        questions[5][2] = "At compile time";
        questions[5][3] = "Depends on the code";
        questions[5][4] = "None";

        questions[6][0] = "Identify the corrected definition of a package ?";
        questions[6][1] = "A package is a collection of editing tools";
        questions[6][2] = "A package is a collection of Classes";
        questions[6][3] = "A package is a collection of Classes and interfaces";
        questions[6][4] = "A package is a collection of interfaces";

        questions[7][0] = "compareTo() returns";
        questions[7][1] = "True";
        questions[7][2] = "False";
        questions[7][3] = "An int value";
        questions[7][4] = "None";

        questions[8][0] = "To which of the following does the class string belong to ?";
        questions[8][1] = "java.lang";
        questions[8][2] = "java.awt";
        questions[8][3] = "java.applet";
        questions[8][4] = "java.String";

        questions[9][0] = "Total constructor string class have ?";
        questions[9][1] = "3";
        questions[9][2] = "7";
        questions[9][3] = "13";
        questions[9][4] = "20";

        answers[2][1] = "Long to int";
        answers[3][1] = "The reference of the array";
        answers[4][1] = "Objects";
        answers[5][1] = "At run time";
        answers[6][1] = "A package is a collection of Classes and interfaces";
        answers[7][1] = "An int value";
        answers[8][1] = "java.lang";
        answers[9][1] = "13";
    }

    private void loadPhysicsQuestions() {
        questions[0][0] = "What is the SI unit of force?";
        questions[0][1] = "Newton";
        questions[0][2] = "Joule";
        questions[0][3] = "Watt";
        questions[0][4] = "Pascal";
        answers[0][1] = "Newton";

        questions[1][0] = "What is the speed of light in vacuum?";
        questions[1][1] = "3 x 10^8 m/s";
        questions[1][2] = "3 x 10^6 m/s";
        questions[1][3] = "3 x 10^10 m/s";
        questions[1][4] = "3 x 10^12 m/s";
        answers[1][1] = "3 x 10^8 m/s";

        questions[2][0] = "What is the SI unit of electrical resistance?";
        questions[2][1] = "Volt";
        questions[2][2] = "Ampere";
        questions[2][3] = "Ohm";
        questions[2][4] = "Tesla";
        answers[2][1] = "Ohm";

        questions[3][0] = "What is the acceleration due to gravity near the Earth's surface?";
        questions[3][1] = "6.7 m/s^2";
        questions[3][2] = "9.8 m/s^2";
        questions[3][3] = "8.9 m/s^2";
        questions[3][4] = "11.2 m/s^2";
        answers[3][1] = "9.8 m/s^2";

        questions[4][0] = "Which of these is a vector quantity?";
        questions[4][1] = "Speed";
        questions[4][2] = "Mass";
        questions[4][3] = "Temperature";
        questions[4][4] = "Velocity";
        answers[4][1] = "Velocity";

        questions[5][0] = "What is the kinetic energy of a body of mass m moving at speed v?";
        questions[5][1] = "mgh";
        questions[5][2] = "mv";
        questions[5][3] = "(1/2)mv^2";
        questions[5][4] = "ma";
        answers[5][1] = "(1/2)mv^2";

        questions[6][0] = "Which law says every action has an equal and opposite reaction?";
        questions[6][1] = "Newton's first law";
        questions[6][2] = "Newton's second law";
        questions[6][3] = "Newton's third law";
        questions[6][4] = "Law of gravitation";
        answers[6][1] = "Newton's third law";

        questions[7][0] = "What is the SI unit of power?";
        questions[7][1] = "Joule";
        questions[7][2] = "Watt";
        questions[7][3] = "Newton";
        questions[7][4] = "Pascal";
        answers[7][1] = "Watt";

        questions[8][0] = "Which lens is used to correct short-sightedness (myopia)?";
        questions[8][1] = "Concave lens";
        questions[8][2] = "Convex lens";
        questions[8][3] = "Cylindrical lens";
        questions[8][4] = "Bifocal lens";
        answers[8][1] = "Concave lens";

        questions[9][0] = "Sound cannot travel through which of these?";
        questions[9][1] = "Air";
        questions[9][2] = "Water";
        questions[9][3] = "Steel";
        questions[9][4] = "Vacuum";
        answers[9][1] = "Vacuum";
    }

    private void loadMathsQuestions() {
        questions[0][0] = "What is the value of π (pi) to two decimal places?";
        questions[0][1] = "3.14";
        questions[0][2] = "3.16";
        questions[0][3] = "3.18";
        questions[0][4] = "3.12";
        answers[0][1] = "3.14";

        questions[1][0] = "What is the square root of 144?";
        questions[1][1] = "12";
        questions[1][2] = "14";
        questions[1][3] = "16";
        questions[1][4] = "18";
        answers[1][1] = "12";

        questions[2][0] = "What is the derivative of x^2?";
        questions[2][1] = "x";
        questions[2][2] = "2x";
        questions[2][3] = "x^2";
        questions[2][4] = "2";
        answers[2][1] = "2x";

        questions[3][0] = "What is the sum of the interior angles of a triangle?";
        questions[3][1] = "90 degrees";
        questions[3][2] = "270 degrees";
        questions[3][3] = "180 degrees";
        questions[3][4] = "360 degrees";
        answers[3][1] = "180 degrees";

        questions[4][0] = "What is log base 10 of 1000?";
        questions[4][1] = "10";
        questions[4][2] = "2";
        questions[4][3] = "100";
        questions[4][4] = "3";
        answers[4][1] = "3";

        questions[5][0] = "What is the value of 5! (5 factorial)?";
        questions[5][1] = "60";
        questions[5][2] = "120";
        questions[5][3] = "24";
        questions[5][4] = "720";
        answers[5][1] = "120";

        questions[6][0] = "Which is the smallest prime number?";
        questions[6][1] = "0";
        questions[6][2] = "1";
        questions[6][3] = "2";
        questions[6][4] = "3";
        answers[6][1] = "2";

        questions[7][0] = "What is the value of sin(90 degrees)?";
        questions[7][1] = "1";
        questions[7][2] = "0";
        questions[7][3] = "0.5";
        questions[7][4] = "Undefined";
        answers[7][1] = "1";

        questions[8][0] = "What is 2 to the power 10?";
        questions[8][1] = "512";
        questions[8][2] = "1000";
        questions[8][3] = "2048";
        questions[8][4] = "1024";
        answers[8][1] = "1024";

        questions[9][0] = "If 2x + 6 = 14, what is x?";
        questions[9][1] = "3";
        questions[9][2] = "4";
        questions[9][3] = "5";
        questions[9][4] = "10";
        answers[9][1] = "4";
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == next) {
            nextQuestion();
        } else if (ae.getSource() == lifeline) {
            // 50-50: switch off two wrong options, never the correct one
            int removed = 0;
            for (JRadioButton option : new JRadioButton[]{opt1, opt2, opt3, opt4}) {
                if (removed < 2 && !option.getText().equals(answers[count][1])) {
                    option.setEnabled(false);
                    removed++;
                }
            }
            lifeline.setEnabled(false);
        } else if (ae.getSource() == submit) {
            finishQuiz();
        }
    }

    // Runs once a second
    private void tick() {
        timer--;
        if (timer < 0) {
            if (count == 9) {
                finishQuiz();
            } else {
                nextQuestion();
            }
        }
        repaint();
    }

    private void saveAnswer() {
        if (groupoptions.getSelection() == null) {
            useranswers[count][0] = "";
        } else {
            useranswers[count][0] = groupoptions.getSelection().getActionCommand();
        }
    }

    private void nextQuestion() {
        saveAnswer();
        opt1.setEnabled(true);
        opt2.setEnabled(true);
        opt3.setEnabled(true);
        opt4.setEnabled(true);

        if (count == 8) {
            next.setEnabled(false);
            submit.setEnabled(true);
        }

        count++;
        timer = 15;
        countdown.restart(); // give the new question its full 15 seconds
        start(count);
        repaint();
    }

    private void finishQuiz() {
        countdown.stop();
        saveAnswer();
        for (int i = 0; i < useranswers.length; i++) {
            if (useranswers[i][0].equals(answers[i][1])) {
                score += 10;
            }
        }
        setVisible(false);
        new Score(name, score);
    }

    // Only draws. Waiting here would freeze the whole window.
    public void paint(Graphics g) {
        super.paint(g);

        g.setColor(Color.RED);
        g.setFont(new Font("Tahoma", Font.BOLD, 25));

        if (timer > 0) {
            g.drawString("Time left - " + timer + " seconds", 1100, 500);
        } else {
            g.drawString("Times up!!", 1100, 500);
        }
    }

    public void start(int count) {
        qno.setText("" + (count + 1) + ". ");
        question.setText(questions[count][0]);
        opt1.setText(questions[count][1]);
        opt1.setActionCommand(questions[count][1]);

        opt2.setText(questions[count][2]);
        opt2.setActionCommand(questions[count][2]);

        opt3.setText(questions[count][3]);
        opt3.setActionCommand(questions[count][3]);

        opt4.setText(questions[count][4]);
        opt4.setActionCommand(questions[count][4]);

        groupoptions.clearSelection();
    }

    public static void main(String[] args) {
        new Quiz("User", "Java");
    }
}

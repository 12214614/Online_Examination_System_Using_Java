import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class OnlineExaminationSystem1 extends JFrame implements ActionListener {

    public static Map<String, User> userDatabase = new HashMap<>();
    public static Map<String, java.util.List<Question>> subjectQuestionBank = new HashMap<>();

    JTextField nameField;
    JPasswordField passField;
    JButton loginBtn, registerBtn;

    public OnlineExaminationSystem1() {

        loadQuestionBank();

        setTitle("Online Examination System - Login");
        setSize(350,220);
        setLayout(new GridLayout(4,2,10,10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Password:"));
        passField = new JPasswordField();
        add(passField);

        loginBtn = new JButton("Login");
        registerBtn = new JButton("Register");

        add(loginBtn);
        add(registerBtn);

        loginBtn.addActionListener(this);
        registerBtn.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String name = nameField.getText();
        String pass = new String(passField.getPassword());

        if(e.getSource()==loginBtn){

            User user = userDatabase.get(name);

            if(user!=null && user.checkPassword(pass)){
                JOptionPane.showMessageDialog(this,"Login Successful!");
                new SubjectFrame(user);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,"Invalid Login!");
            }
        }

        if(e.getSource()==registerBtn){
            new RegisterFrame();
        }
    }

    private static void loadQuestionBank() {

        java.util.List<Question> math = new ArrayList<>();
        math.add(new Question("2 + 2 = ?", new String[]{"3","4","5"},1));
        math.add(new Question("5 * 5 = ?", new String[]{"20","25","30"},1));
        math.add(new Question("Square root of 16?", new String[]{"3","4","5"},1));

        java.util.List<Question> science = new ArrayList<>();
        science.add(new Question("Red Planet?", new String[]{"Earth","Mars","Jupiter"},1));
        science.add(new Question("Water formula?", new String[]{"H2O","CO2","O2"},0));
        science.add(new Question("Speed of light?", new String[]{"300000 km/s","150000 km/s","450000 km/s"},0));

        java.util.List<Question> history = new ArrayList<>();
        history.add(new Question("First US President?", new String[]{"George Washington","Lincoln","Jefferson"},0));
        history.add(new Question("Titanic sank in?", new String[]{"1912","1913","1914"},0));
        history.add(new Question("Declaration author?", new String[]{"Adams","Jefferson","Franklin"},1));

        subjectQuestionBank.put("Mathematics", math);
        subjectQuestionBank.put("Science", science);
        subjectQuestionBank.put("History", history);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new OnlineExaminationSystem1());
    }
}
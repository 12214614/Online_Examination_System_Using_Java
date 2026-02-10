import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class SubjectFrame extends JFrame implements ActionListener {

    User user;
    JComboBox<String> subjectBox;
    JButton startBtn;

    public SubjectFrame(User user){

        this.user = user;

        setTitle("Choose Subject");
        setSize(300,150);
        setLayout(new FlowLayout());

        subjectBox = new JComboBox<>(
                OnlineExaminationSystem1.subjectQuestionBank.keySet().toArray(new String[0])
        );

        startBtn = new JButton("Start Exam");

        add(new JLabel("Welcome "+user.getName()));
        add(subjectBox);
        add(startBtn);

        startBtn.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        String subject = (String) subjectBox.getSelectedItem();
        List<Question> questions = OnlineExaminationSystem1.subjectQuestionBank.get(subject);

        new ExamFrame(user,questions);
        dispose();
    }
}
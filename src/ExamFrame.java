import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class ExamFrame extends JFrame implements ActionListener {

    List<Question> questions;
    int index=0;
    int score=0;
    User user;

    JLabel questionLabel;
    JRadioButton opt1,opt2,opt3,opt4;
    ButtonGroup group;
    JButton nextBtn;

    public ExamFrame(User user,List<Question> questions){

        this.user=user;
        this.questions=questions;

        setTitle("Exam");
        setSize(500,350);
        setLayout(new BorderLayout());

        questionLabel=new JLabel();
        questionLabel.setFont(new Font("Arial",Font.BOLD,16));
        add(questionLabel,BorderLayout.NORTH);

        JPanel panel=new JPanel(new GridLayout(4,1));

        opt1=new JRadioButton();
        opt2=new JRadioButton();
        opt3=new JRadioButton();
        opt4=new JRadioButton();

        group=new ButtonGroup();
        group.add(opt1);
        group.add(opt2);
        group.add(opt3);
        group.add(opt4);

        panel.add(opt1);
        panel.add(opt2);
        panel.add(opt3);
        panel.add(opt4);

        add(panel,BorderLayout.CENTER);

        nextBtn=new JButton("Next");
        add(nextBtn,BorderLayout.SOUTH);

        nextBtn.addActionListener(this);

        loadQuestion();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    void loadQuestion(){

        if(index>=questions.size()){
            showResult();
            return;
        }

        Question q = questions.get(index);

        questionLabel.setText("Q"+(index+1)+": "+q.getQuestionText());

        String[] op = q.getOptions();

        // First hide all
        opt1.setVisible(false);
        opt2.setVisible(false);
        opt3.setVisible(false);
        opt4.setVisible(false);

        if(op.length >= 1){
            opt1.setText(op[0]);
            opt1.setVisible(true);
        }

        if(op.length >= 2){
            opt2.setText(op[1]);
            opt2.setVisible(true);
        }

        if(op.length >= 3){
            opt3.setText(op[2]);
            opt3.setVisible(true);
        }

        if(op.length >= 4){
            opt4.setText(op[3]);
            opt4.setVisible(true);
        }

        group.clearSelection();
    }

    public void actionPerformed(ActionEvent e){

        int ans=-1;
        if(opt1.isSelected()) ans=0;
        if(opt2.isSelected()) ans=1;
        if(opt3.isSelected()) ans=2;
        if(opt4.isSelected()) ans=3;

        if(ans!=-1 && questions.get(index).checkAnswer(ans))
            score++;

        index++;
        loadQuestion();
    }

    void showResult(){

        dispose();

        JFrame result=new JFrame("Result");
        result.setSize(350,200);
        result.setLayout(new GridLayout(2,1));

        double percentage=((double)score/questions.size())*100;

        JLabel res=new JLabel("Score: "+score+"/"+questions.size()+" ("+String.format("%.2f",percentage)+"%)",SwingConstants.CENTER);
        res.setFont(new Font("Arial",Font.BOLD,18));

        JButton exit=new JButton("Exit");
        exit.addActionListener(e->System.exit(0));

        result.add(res);
        result.add(exit);

        result.setLocationRelativeTo(null);
        result.setVisible(true);
    }
}
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RegisterFrame extends JFrame implements ActionListener {

    JTextField nameField, regField;
    JPasswordField passField;
    JButton registerBtn;

    public RegisterFrame(){

        setTitle("Student Registration");
        setSize(350,250);
        setLayout(new GridLayout(4,2,10,10));

        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Password:"));
        passField = new JPasswordField();
        add(passField);

        add(new JLabel("Registration Number:"));
        regField = new JTextField();
        add(regField);

        registerBtn = new JButton("Register");
        add(registerBtn);

        registerBtn.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        String name = nameField.getText();
        String pass = new String(passField.getPassword());
        String reg = regField.getText();

        if(name.isEmpty() || pass.isEmpty() || reg.isEmpty()){
            JOptionPane.showMessageDialog(this,"Please fill all fields!");
            return;
        }

        if(OnlineExaminationSystem1.userDatabase.containsKey(name)){
            JOptionPane.showMessageDialog(this,"User already exists!");
            return;
        }

        OnlineExaminationSystem1.userDatabase.put(name,new User(name,pass,reg));

        JOptionPane.showMessageDialog(this,"Registration Successful! Now Login.");
        dispose();
    }
}
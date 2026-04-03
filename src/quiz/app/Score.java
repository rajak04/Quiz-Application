package quiz.app;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Score extends JFrame {
    Score(String name, int score){

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/score.png"));
        Image i2= i1.getImage().getScaledInstance(200,150,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(60,200,200,150);
        add(image);

        JLabel heading=new JLabel("Thankyou "+ name +" for playing Quiz Test ");
        heading.setBounds(100,80,700,30);
        heading.setFont(new Font("Tahoma",Font.BOLD,26));
        heading.setForeground(Color.yellow);
        add(heading);

        JLabel Score=new JLabel("Your Score is "+ score);
        Score.setBounds(350,200,300,30);
        Score.setFont(new Font("Tahoma",Font.BOLD,26));
        Score.setForeground(Color.yellow);
        add(Score);

        JButton exit=new JButton("EXIT");
        exit.setBounds(380,270,120,30);
        exit.setBackground(Color.yellow);
        exit.setForeground(Color.black);
        add(exit);
        exit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                new login();
            }
        });

        setSize(750,550);
        setLocation(400,150);
        setLayout(null);
        getContentPane().setBackground(Color.black);
        setVisible(true);
    }
    public static void main(String[] args){

        new Score("User",0);
    }
}

import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
class Account
{
    String name="Ankush Mehtre";//default Account holder
    int acc_no=456789165;//default account number
    double balance=100000;//default balance
    
}

public class ATMIntarface extends Account implements ActionListener
{

    JFrame frame=new JFrame();
    JFrame frame1=new JFrame();
     JButton button1=new JButton();// balance enquery
     JButton button2=new JButton();//withdrow
     JButton button3=new JButton();//deposit
     Account user1=new Account();
     
    ATMIntarface()
    {
       
        frame.setVisible(true);
        frame.setSize(450,450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setTitle("ATM Interface");
        frame.setLayout(new GridLayout(3,3));
        
        button1.setText("Balance Enquery");
        button1.setSize(150,70);
        button1.setFocusable(false);
        button1.setHorizontalTextPosition(JButton.RIGHT);
        button1.addActionListener(this);


        button2.setText("Withdrow");
        button2.setSize(150,70);
        button2.setFocusable(false);
        button2.setHorizontalTextPosition(JButton.RIGHT);
        button2.addActionListener(this);
        
        button3.setText("deposit");
        button3.setSize(150,70);
        button3.setFocusable(false);
        button3.setHorizontalTextPosition(JButton.RIGHT);
        button3.addActionListener(this);

        

        

        
        frame.add(button1);
        frame.add(button2);
        frame.add(button3);
    }

    public void Balance()
    {
        
         JLabel lable=new JLabel("balance = "+user1.balance);
         frame1.setVisible(true);
         frame1.setSize(450,450);
         //frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         frame1.add(lable);
        
    }

    public void Withdrow()
    {
        JFrame f=new JFrame();
        f.setVisible(true);
        f.setSize(200,200);
        f.setLayout(new FlowLayout());
       // f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JTextField t=new JTextField();
        t.setPreferredSize(new Dimension(200,20));
        
        JButton b=new JButton();
       
         JLabel label=new JLabel();
        label.setText("enter the amount you want to withdraw ");
        JTextField t2=new JTextField();
        t2.setPreferredSize(new Dimension(200,50));
        JButton submit=new JButton();
        submit.setText("withdraw");
        
        f.add(label);
        f.add(t2);
        f.add(submit);
        f.pack();
        submit.addActionListener(r -> {
            int temp2=Integer.parseInt(t2.getText());
            if(temp2<=balance)
            {
                balance-=temp2;
                t2.setText("cangratulation you succesfully withdawed your money ");
                JLabel l=new JLabel();
                JButton j=new JButton();
                JButton j2=new JButton();
                l.setText("you want to check balence ");
                j.setText("yes");
                j2.setText("no");
                f.add(j);
                f.add(j2);
                f.add(l);
                
                f.pack();
                j.addActionListener(x ->{
                    JFrame fr=new JFrame();
                    fr.setVisible(true);
                    fr.setSize(new Dimension(200,200));
                    fr.setLayout(new FlowLayout());
                    label.setText("avaliable balence is : "+balance);
                    fr.add(label);
                });

                j2.addActionListener(y ->{
                    
                    l.setText("thank you visit again");
                    f.add(l);
                   
                });
            }

            else
            {
                t2.setText("insuffecient balence ");
            }
        });
    
         
        f.pack();
        
    }

    public void deposit()
    {
        JFrame fr=new JFrame();
        fr.setVisible(true);
        fr.setLayout(new FlowLayout());
        fr.setSize(new Dimension(200,200));
        
        JButton b=new JButton();
        JLabel l=new JLabel();
        l.setText("enter the amount you want to Deposit ");
        JTextField t=new JTextField();
        t.setPreferredSize(new Dimension(200,50));
        b.setText("Deposit");
        fr.add(l);
        fr.add(t);
        fr.add(b);
        fr.pack();
        b.addActionListener(z ->{
            int valid=Integer.parseInt(t.getText());
            if(valid>0)
            {
                t.setText("amount deposited succesfully");
                balance+=valid;
                JButton y=new JButton();
                y.setText("yes");
                fr.add(y);
                fr.pack();
                y.addActionListener(n ->{
                    JLabel la=new JLabel();
                    la.setText("your balence is "+balance);
                    fr.add(la);
                    fr.pack();
                });

            }
            else
            {
                t.setText("enter valid amount");
            }
        });
    }
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==button1)
        {
            Balance();
        }

        else if(e.getSource()==button2)
        {
            Withdrow();
        }

        else if(e.getSource()==button3)
        {
            deposit();
        }
    }
    public static void main(String[] args) {
       
        ATMIntarface atm=new ATMIntarface();
    }
}

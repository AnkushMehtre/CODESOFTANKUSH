import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Label;

import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollBar;

class CurrencyCoverterInterfece
{
     CurrencyCoverterInterfece()
    {
        JFrame frame=new JFrame();
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setPreferredSize(new Dimension(200,200));
        JLabel label=new JLabel();
        frame.setLayout(new FlowLayout());
        label.setText("welcome to currency converter app");
        JCheckBox box=new JCheckBox();
        box.setText("hii");
        box.setVerticalAlignment(1);
       frame.add(box);
        frame.pack();
    }
}

public class CurrencyCoverter
{
    public static void main(String[] args) 
    {
            CurrencyCoverterInterfece c=new CurrencyCoverterInterfece();
    }
}
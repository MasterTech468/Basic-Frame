package za.ac.tut.uiBasicGuiLesson1;

import java.awt.Color;
import javax.swing.JFrame;

public class BasicGUIFrame extends JFrame{

    public BasicGUIFrame() {
        setTitle("My First GUI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.BLACK);
        setSize(500,550);
        setVisible(true);
    }
   
}

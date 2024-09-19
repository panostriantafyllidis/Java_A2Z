package gr.aueb.elearn.ch14;

import javax.swing.*;
import java.awt.*;

public class HelloSwingDemoClass {
    public static void main(String[] args) {
        try{
            SwingUtilities.invokeLater(MainWindow::new);
        }catch (Exception e){
            e.printStackTrace();
        }

        //EventQueue.invokeLater(()-> new MainWindow());
        //SwingUtilities.invokeLater(() -> new MainWindow());
/*
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {

            }
        });
         */

    }

}

class MainWindow extends JFrame{
    private static final long serialVersionUID= 1L;
    public MainWindow(){
        super("AUEB Coding Factory - Hello Swing");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800,400);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }
}

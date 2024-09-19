package gr.aueb.elearn.ch14;
import javax.swing.JFrame;
public class HelloSwing {

    public static void main(String[] args) {
        // Create JFrame
        JFrame mainFrame = new JFrame("AUEB Coding Factory - Hello Swing");

        // set defaultCloseOperation , default is : HIDE_ON_CLODE
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // set size.Size = completePane + window borders
        mainFrame.setSize(800,400);

        // set Location of Window to center of the screen
        mainFrame.setLocationRelativeTo(null);

        // set Visible(true) is visible, else false is hidden
        mainFrame.setVisible(true);
    }
}

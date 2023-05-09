package gr.aueb.elearn.ch14;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EventsDialogs {

    public static void main(String[] args) {
        try{
            SwingUtilities.invokeLater(DialogWindow::new);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}

class DialogWindow extends JFrame{
    private static final long serialVersionUID= 1L;

    JButton messageButton= new JButton("Get a Message Dialog");
    JButton confirmButton= new JButton("Get a Confirmation");
    JButton optionButton= new JButton("Get an Option");
    JButton inputButton= new JButton("Get an Input Dialog");
    JButton comboButton= new JButton("Get an InputComboDialog");

    public DialogWindow(){
        super("AUEB Coding Factory - Hello Word");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800,400);

        this.getContentPane().add(messageButton, BorderLayout.NORTH);
        this.getContentPane().add(confirmButton, BorderLayout.SOUTH);
        this.getContentPane().add(optionButton, BorderLayout.EAST);
        this.getContentPane().add(inputButton, BorderLayout.WEST);
        this.getContentPane().add(comboButton, BorderLayout.CENTER);
        //this.pack();
        this.setLocationRelativeTo(null);
        //this.setBounds(0,0,200,200);
        this.setVisible(true);

        messageButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null,"Hello","HelloTitle",
                JOptionPane.WARNING_MESSAGE);
            }
        });
        confirmButton.addActionListener(e->{
            int n= JOptionPane.showConfirmDialog(this,
                    "Hello","HellTitle",
                    JOptionPane.YES_NO_OPTION);
            if (n==JOptionPane.YES_NO_OPTION)JOptionPane.showMessageDialog(this,
                    "Yes", "YesTitle",JOptionPane.WARNING_MESSAGE);
            else JOptionPane.showMessageDialog(this,"No","NoTitle",
            JOptionPane.WARNING_MESSAGE);
        });

        optionButton.addActionListener(e ->{
            Object[] options = {"Yes,please","No way!"};
            int n= JOptionPane.showOptionDialog(this,"Do you want a Hello message?",
                    "HelloTitle",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null, options, options[0]);
            if (n==0) JOptionPane.showMessageDialog(this,"Hello There \nGeneral Kenobi","HelloTitle",
                    JOptionPane.WARNING_MESSAGE);
            else JOptionPane.showMessageDialog(null,"So its a treason then!","NoTitle",
                    JOptionPane.WARNING_MESSAGE);
        });

        inputButton.addActionListener(e-> {
            String code = JOptionPane.showInputDialog(this,
                    "Enter the secret code to continue (label)",
                    "Secret code needed(title", JOptionPane.WARNING_MESSAGE);
            if (code.toUpperCase().equals("AUEB"))JOptionPane.showMessageDialog(this,
                    "YES", "AUEBTitle", JOptionPane.WARNING_MESSAGE);
            else JOptionPane.showMessageDialog(this,"No","NoAUEBTitle",
                    JOptionPane.WARNING_MESSAGE);
        });

        comboButton.addActionListener(e->{
            String[] names = { "ALICE","BOB","KOSTAS","DIMIS"};
            String favoriteName= (String) JOptionPane.showInputDialog(this,
                    "What is your favorite Name?",
                    "Favorite Name",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    names,
                    names[0]);
            if (favoriteName.equals("KOSTAS")) JOptionPane.showConfirmDialog(this,
                    "COSTAS!!", "FavouriteTitle", JOptionPane.WARNING_MESSAGE);
            else JOptionPane.showMessageDialog(null,"No Kostas","NoFavoriteTitle",
                    JOptionPane.WARNING_MESSAGE);
        });

    }
}

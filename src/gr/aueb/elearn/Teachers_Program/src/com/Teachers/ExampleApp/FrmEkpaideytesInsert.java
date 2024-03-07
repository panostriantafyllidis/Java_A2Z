package com.Teachers.ExampleApp;

//import com.mysql.jdbc.exceptions.MySQLIntegrityConstraintViolationException;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JSeparator;
import javax.swing.border.BevelBorder;
import javax.swing.border.EtchedBorder;

import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import java.sql.SQLException;
import java.sql.PreparedStatement;

public class FrmEkpaideytesInsert extends JFrame {
    private static final long serialVersionUID = 1L;

    final JTextField textFieldLastName;
    final JTextField textFieldFirstName;
    final JTextField textFieldId;

    public FrmEkpaideytesInsert() {
        this.setIconImage(Toolkit.getDefaultToolkit().getImage(this.getClass().getResource("/resources/aueb.jpg")));
        this.setTitle("Εισαγωγή Εκπαιδευτή");
        this.setBackground(SystemColor.activeCaption);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setBounds(100, 100, 383, 270);

        JPanel contentPane = new JPanel();
        contentPane.setBackground(new Color(240, 255, 255));
        contentPane.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        // Event Handler for Window Activated including
        // when Window is Opened
        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowActivated(WindowEvent e) {
                textFieldId.setText("");
                textFieldLastName.setText("");
                textFieldFirstName.setText("");
            }
        });

        JLabel lblID = new JLabel("Κωδικός");
        lblID.setForeground(new Color(153, 0, 0));
        lblID.setFont(new Font("Tahoma", Font.PLAIN, 15));
        lblID.setBounds(58, 37, 56, 16);
        contentPane.add(lblID);

        JLabel lblLastName = new JLabel("Επώνυμο");
        lblLastName.setForeground(new Color(153, 0, 0));
        lblLastName.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblLastName.setBounds(58, 72, 56, 16);
        contentPane.add(lblLastName);

        JLabel lblFirstName = new JLabel("Όνομα");
        lblFirstName.setForeground(new Color(153, 0, 0));
        lblFirstName.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblFirstName.setBounds(58, 107, 56, 16);
        contentPane.add(lblFirstName);

        textFieldId = new JTextField();
        textFieldId.setBounds(117, 37, 120, 22);
        contentPane.add(textFieldId);
        textFieldId.setColumns(12);

        textFieldLastName = new JTextField();
        textFieldLastName.setBounds(117, 71, 189, 22);
        contentPane.add(textFieldLastName);
        textFieldLastName.setColumns(10);

        textFieldFirstName = new JTextField();
        textFieldFirstName.setBounds(117, 107, 189, 22);
        textFieldFirstName.setColumns(10);
        contentPane.add(textFieldFirstName);

        JButton btnInsert = new JButton("Insert");
        btnInsert.setForeground(new Color(0, 0, 153));
        btnInsert.setFont(new Font("Tahoma", Font.PLAIN, 15));
        btnInsert.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(textFieldId.getText());
                    String sname = textFieldLastName.getText();
                    String fname = textFieldFirstName.getText();

                    PreparedStatement p =  MainWindow.conn.prepareStatement("INSERT INTO TEACHERS VALUES (?, ?, ?)");
                    p.setInt(1, id);
                    p.setString(2, sname);
                    p.setString(3, fname);

                    int n = p.executeUpdate();

                    JOptionPane.showMessageDialog(null, n + " Record inserted.", "INSERT",
                            JOptionPane.PLAIN_MESSAGE);

                    p.close();
                } catch (SQLException e1) {
                    JOptionPane.showMessageDialog(null, "Invalid Key for TEACHER ID, Please try again", "Error", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        JSeparator separator = new JSeparator();
        separator.setBounds(12, 170, 341, 2);
        contentPane.add(separator);
        btnInsert.setBounds(168, 185, 82, 25);
        contentPane.add(btnInsert);

        JButton btnClose = new JButton("Close");
        btnClose.setForeground(new Color(0, 0, 153));
        btnClose.setFont(new Font("Tahoma", Font.PLAIN, 15));
        btnClose.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                TeachersApp.ekpaidSearchFrame.setEnabled(true);
                TeachersApp.ekpaidInsertFrame.setVisible(false);
            }
        });
        btnClose.setBounds(250, 185, 95, 25);
        contentPane.add(btnClose);

        // JPanel Container
        JPanel panel = new JPanel();
        panel.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
        panel.setBounds(18, 13, 329, 144);
        contentPane.add(panel);
    }
}


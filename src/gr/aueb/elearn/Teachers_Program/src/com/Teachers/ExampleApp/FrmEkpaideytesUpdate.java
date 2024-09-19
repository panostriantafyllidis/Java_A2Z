package com.Teachers.ExampleApp;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.JSeparator;

import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import java.sql.*;
import java.sql.PreparedStatement;

public class FrmEkpaideytesUpdate extends JFrame {
    private static final long serialVersionUID = 1L;
    private PreparedStatement pst;
    private ResultSet rs;
    private final JTextField textFieldLastName;
    private final JTextField textFieldFirstName;
    private final JTextField textFieldID;

    public FrmEkpaideytesUpdate() {
        final JPanel contentPane;

        this.setIconImage(Toolkit.getDefaultToolkit().getImage(this.getClass().getResource("/resources/aueb.jpg")));

        setBackground(SystemColor.activeCaption);
        setTitle("Διαγραφή/Ενημέρωση Εκπαιδευτών");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setBounds(100, 100, 296, 250);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(240, 255, 255));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        // This form is getting its data from Teachers table in teachers DB
        // We have to do a Select not just when Window is Opened but also
        // when the window is Activated (refresh - window opened included)
        // after a delete or update action
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowActivated(WindowEvent e) {
                try{
                    String sql = "SELECT TEACHER_ID, S_NAME, F_Name FROM TEACHERS WHERE S_NAME LIKE ?";

                    pst =  MainWindow.conn.prepareStatement(sql);
                    pst.setString(1, SearchForm.searchEpwnymoVar + '%');
                    rs = pst.executeQuery();

                    if (rs.next())
                    {
                        textFieldID.setText(Integer.toString(rs.getInt("TEACHER_ID")));
                        textFieldLastName.setText(rs.getString("S_NAME"));
                        textFieldFirstName.setText(rs.getString("F_Name"));
                    }
                }
                catch (SQLException e1) {
                    e1.printStackTrace();
                }
            }
        });

        JLabel lblID = new JLabel("ID");
        lblID.setForeground(new Color(153, 0, 0));
        lblID.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblID.setBounds(9, 13, 56, 16);
        contentPane.add(lblID);

        JLabel lblLastName = new JLabel("Επώνυμο");
        lblLastName.setForeground(new Color(153, 0, 0));
        lblLastName.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblLastName.setBounds(9, 48, 56, 16);
        contentPane.add(lblLastName);

        JLabel lblFirstName = new JLabel("Όνομα");
        lblFirstName.setForeground(new Color(153, 0, 0));
        lblFirstName.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblFirstName.setBounds(9, 83, 56, 16);
        contentPane.add(lblFirstName);

        textFieldID = new JTextField();
        textFieldID.setEditable(false);           // Primary Key - not editable
        textFieldID.setBounds(78, 13, 56, 22);
        textFieldID.setColumns(10);
        contentPane.add(textFieldID);

        textFieldLastName = new JTextField();
        textFieldLastName.setBounds(78, 48, 189, 22);
        textFieldLastName.setColumns(10);
        contentPane.add(textFieldLastName);

        textFieldFirstName = new JTextField();
        textFieldFirstName.setBounds(78, 81, 189, 22);
        textFieldFirstName.setColumns(10);
        contentPane.add(textFieldFirstName);

        // Event Handler for Update Button
        JButton btnUpdate = new JButton("Update");
        btnUpdate.setBounds(91, 165, 92, 25);

        btnUpdate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String query = "UPDATE teachers set S_NAME = ?, F_Name = ? where TEACHER_ID = ?";

                    PreparedStatement preparedStmt = MainWindow.conn.prepareStatement(query);
                    preparedStmt.setString(1, textFieldLastName.getText());
                    preparedStmt.setString(2, textFieldFirstName.getText());
                    preparedStmt.setInt(3, Integer.parseInt(textFieldID.getText()));

                    int numberOfRowsAffected = preparedStmt.executeUpdate();

                    JOptionPane.showMessageDialog(null, numberOfRowsAffected + " rows affected", "UPDATE", JOptionPane.PLAIN_MESSAGE);
                    preparedStmt.close();
                } catch (SQLException e1) {
                    e1.printStackTrace();
                }
            }
        });
        contentPane.add(btnUpdate);

        // Event Handler for Delete
        JButton btnDelete = new JButton("Delete");
        btnDelete.setBounds(9, 165, 89, 25);

        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try{
                    String query = "DELETE from teachers where TEACHER_ID = ?";

                    PreparedStatement preparedStmt = MainWindow.conn.prepareStatement(query);
                    preparedStmt.setInt(1, Integer.parseInt(textFieldID.getText()));

                    // Execute the prepared statement after confirmation
                    int dialogButton;
                    dialogButton = JOptionPane.showConfirmDialog (null, "Είστε σίγουρος;",
                            "Warning", JOptionPane.YES_NO_OPTION);

                    if (dialogButton == JOptionPane.YES_OPTION) {
                        int numberOfRowsAffected = preparedStmt.executeUpdate();
                        JOptionPane.showMessageDialog (null, numberOfRowsAffected + " rows deleted successfully",
                                "DELETE", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
                catch (SQLException e6)
                {
                    e6.printStackTrace();
                }
            }
        });
        contentPane.add(btnDelete);

        JButton btnFirst = new JButton("");
        btnFirst.setIcon(new ImageIcon(this.getClass().getResource("/resources/FirstRecord.png")));
        btnFirst.setBounds(9, 132, 39, 25);

        // Event Handler for clicking First Record Icon
        btnFirst.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    if (rs.first()){
                        textFieldID.setText(Integer.toString(rs.getInt("TEACHER_ID")));
                        textFieldLastName.setText(rs.getString("S_NAME"));
                        textFieldFirstName.setText(rs.getString("F_Name"));
                    } else{
                        JOptionPane.showMessageDialog(null,
                                "Δεν υπάρχουν εγγραφές", "Κενό αποτέλεσμα", JOptionPane.WARNING_MESSAGE);
                    }
                } catch (SQLException e2) {
                    e2.printStackTrace();
                }
            }
        });
        contentPane.add(btnFirst);

        JButton btnPrev = new JButton("");
        btnPrev.setIcon(new ImageIcon(this.getClass().getResource("/resources/PreviousRecord.png")));
        btnPrev.setBounds(44, 132, 39, 25);

        // Event Handler for clicking Previous Record Icon
        btnPrev.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    if (rs.previous()) {
                        textFieldID.setText(Integer.toString(rs.getInt("TEACHER_ID")));
                        textFieldLastName.setText(rs.getString("S_NAME"));
                        textFieldFirstName.setText(rs.getString("F_Name"));
                    } else
                    {
                        rs.first();
                    }
                } catch (SQLException e3) {
                    e3.printStackTrace();
                }
            }
        });
        contentPane.add(btnPrev);

        JButton btnNext = new JButton("");
        btnNext.setIcon(new ImageIcon(this.getClass().getResource("/resources/NextRecord.png")));
        btnNext.setBounds(78, 132, 46, 25);

        // Event Handler for clicking Next Record Icon
        btnNext.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    if (rs.next()){
                        textFieldID.setText(Integer.toString(rs.getInt("TEACHER_ID")));
                        textFieldLastName.setText(rs.getString("S_NAME"));
                        textFieldFirstName.setText(rs.getString("F_Name"));
                    }
                    else
                        rs.last();

                } catch (SQLException e4) {
                    e4.printStackTrace();
                }
            }
        });
        contentPane.add(btnNext);

        JButton btnLast = new JButton("");
        btnLast.setIcon(new ImageIcon(this.getClass().getResource("/resources/LastRecord.png")));
        btnLast.setBounds(120, 132, 39, 25);

        // Event Handler for clicking Last Record Icon
        btnLast.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    if (rs.last()) {
                        textFieldID.setText(Integer.toString(rs.getInt("TEACHER_ID")));
                        textFieldLastName.setText(rs.getString("S_NAME"));
                        textFieldFirstName.setText(rs.getString("F_Name"));
                    } else{
                        JOptionPane.showMessageDialog(null,
                                "Δεν υπάρχουν εγγραφές", "Κενό αποτέλεσμα",
                                JOptionPane.WARNING_MESSAGE);
                    }
                } catch (SQLException e5) {
                    e5.printStackTrace();
                }
            }
        });
        contentPane.add(btnLast);

        //Separator Line
        JSeparator separator = new JSeparator();
        separator.setBounds(9, 115, 257, 2);
        contentPane.add(separator);

        // Close Button
        JButton btnClose = new JButton("Close");
        btnClose.setBounds(180, 165, 95, 25);

        btnClose.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                TeachersApp.ekpaidSearchFrame.setEnabled(true);
                TeachersApp.ekpaidUpdateFrame.setVisible(false);
            }
        });
        contentPane.add(btnClose);
    }
}


package com.Teachers.ExampleApp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.JSeparator;

import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;

public class MainWindow extends JFrame {
    private static final long serialVersionUID = 1L;

    JPanel contentPane;
    static Connection conn;

    public MainWindow() {
        this.setIconImage(Toolkit.getDefaultToolkit().getImage(this.getClass().getResource("/resources/aueb.jpg")));
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("AUEB Coding Factory");
        this.setBounds(100, 100, 421, 300);

        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {

                String url = "jdbc:mysql://localhost:3306/teachers?serverTimezone=UTC&useSSL=false";
                String username = "thanos2"; // Insert your username
                String password = "Thanos12"; // Insert your password

                try {
                    conn = DriverManager.getConnection(url, username, password);
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        });

        // Content Pane
        contentPane = new JPanel();
        contentPane.setBackground(new Color(240, 248, 255));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        // MenuBar
        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        JMenu fileMenu = new JMenu("File");
        menuBar.add(fileMenu);

        JMenu appMenu = new JMenu("App");
        fileMenu.add(appMenu);

        JMenuItem itemClose = new JMenuItem("Close");
        appMenu.add(itemClose);

        itemClose.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        // Main title Green & Red for shadow
        JLabel lbl_qualityGreen = new JLabel("Ποιότητα στην Εκπαίδευση");
        lbl_qualityGreen.setBounds(5, 34, 387, 47);
        lbl_qualityGreen.setHorizontalAlignment(SwingConstants.RIGHT);
        lbl_qualityGreen.setForeground(new Color(0, 100, 0));
        lbl_qualityGreen.setFont(new Font("Tahoma", Font.PLAIN, 30));
        contentPane.add(lbl_qualityGreen);

        JLabel lbl_qualityGray = new JLabel("Ποιότητα στην Εκπαίδευση");
        lbl_qualityGray.setBounds(6, 36, 387, 47);
        lbl_qualityGray.setHorizontalAlignment(SwingConstants.RIGHT);
        lbl_qualityGray.setForeground(Color.GRAY);
        lbl_qualityGray.setFont(new Font("Tahoma", Font.PLAIN, 30));
        contentPane.add(lbl_qualityGray);

        // Separator Line
        JSeparator separator = new JSeparator();
        separator.setBounds(25, 84, 373, 1);
        contentPane.add(separator);

        // Label Ekpaideytes
        JLabel lbl_ekpaid = new JLabel("Εκπαιδευτές");
        lbl_ekpaid.setBounds(70, 110, 95, 27);
        lbl_ekpaid.setHorizontalAlignment(SwingConstants.LEFT);
        lbl_ekpaid.setForeground(new Color(153, 0, 0));
        lbl_ekpaid.setFont(new Font("Tahoma", Font.BOLD, 14));
        contentPane.add(lbl_ekpaid);

        // Button Ekpaideytes
        JButton btnEkpaid = new JButton("");
        btnEkpaid.setBounds(25, 110, 33, 27);
        contentPane.add(btnEkpaid);

        // Make Search Form visible & current form disabled
        btnEkpaid.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                TeachersApp.ekpaidSearchFrame.setVisible(true);
                TeachersApp.mainFrame.setEnabled(false);
            }
        });

        // Label Version
        JLabel lbl_version = new JLabel("Έκδοση");
        lbl_version.setBounds(70, 150, 62, 27);
        lbl_version.setForeground(new Color(153, 0, 0));
        lbl_version.setFont(new Font("Tahoma", Font.BOLD, 14));
        contentPane.add(lbl_version);

        // Button Version
        JButton btnVersion = new JButton("");
        btnVersion.setBounds(25, 150, 33, 27);

        btnVersion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                TeachersApp.mainFrame.setEnabled(false);
                TeachersApp.version.setVisible(true);

            }
        });
        contentPane.add(btnVersion);
    }
}


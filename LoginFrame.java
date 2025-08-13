/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ac.tut.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.TitledBorder;

/**
 *
 * @author POL-1-G1B-65
 */
public class LoginFrame extends JFrame {
//panels
private JPanel headingPnl;
private JPanel usernamePnl;
private JPanel passwordPnl;
private JPanel btnPnl;
private JPanel mainPnl;
private JPanel usernamePasswordCombinedPnl;

//labels
private JLabel headingLbl;
private JLabel usernameLbl;
private JLabel passwordLbl;

//textfields
private JTextField usernameTxtFld;

//password field
private JPasswordField passwordFld;

//buttons
private JButton submitBtn;
private JButton clearBtn;
private JButton exitBtn;

//construct the frame
public LoginFrame() {
    //basic frame settings
    setTitle("Login Page");
    setSize(600, 650);
    setResizable(false);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setDefaultLookAndFeelDecorated(true);
    
    
    //create panels
    headingPnl = new JPanel(new FlowLayout(FlowLayout.CENTER));
    usernamePnl = new JPanel(new FlowLayout(FlowLayout.LEFT));
    passwordPnl = new JPanel(new FlowLayout(FlowLayout.LEFT));
    btnPnl = new JPanel(new FlowLayout(FlowLayout.CENTER));
    mainPnl = new JPanel(new BorderLayout());
    
    usernamePasswordCombinedPnl = new JPanel(new GridLayout(2,1,1,1));
    usernamePasswordCombinedPnl.setBorder(new TitledBorder(new LineBorder(Color.BLUE,2),"Login details"));
    //create labels
    headingLbl = new JLabel("Login");
    headingLbl.setBorder(new SoftBevelBorder(SoftBevelBorder.RAISED));
    headingLbl.setFont(new Font(Font.SANS_SERIF,Font.BOLD+Font.ITALIC,30));
    headingLbl.setForeground(Color.red);
    usernameLbl = new JLabel("Username:");
    passwordLbl = new JLabel("Password:");
    
    
    //create text fields
    usernameTxtFld = new JTextField(10);
    usernameTxtFld.setFocusable(true);
    
    //create password field
    passwordFld = new JPasswordField(10);
    
    //create buttons
    submitBtn = new JButton("Submit");
    clearBtn = new JButton("Clear");
    exitBtn = new JButton("Exit");
    
   //add components to respective panels
headingPnl.add(headingLbl);

usernamePnl.add(usernameLbl);
usernamePnl.add(usernameTxtFld);

passwordPnl.add(passwordLbl);
passwordPnl.add(passwordFld);

usernamePasswordCombinedPnl.add(usernamePnl);
usernamePasswordCombinedPnl.add(passwordPnl);

btnPnl.add(submitBtn);
btnPnl.add(clearBtn);
btnPnl.add(exitBtn);
// Add panels to the main panel
        mainPnl.add(headingPnl, BorderLayout.NORTH);
        mainPnl.add(usernamePasswordCombinedPnl, BorderLayout.CENTER);
        mainPnl.add(btnPnl, BorderLayout.SOUTH);

        // Add main panel to the frame
        add(mainPnl);
        // pack the frame
         pack();
        // Set the frame to be visible
        setVisible(true);
}

}


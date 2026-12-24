package Workshop;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Q1 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField usernameinput;
	private JTextField passwordinput;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Q1 frame = new Q1();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Q1() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblUsername = new JLabel("Username");
		lblUsername.setBounds(53, 42, 64, 12);
		contentPane.add(lblUsername);
		
		JLabel lblPassword = new JLabel("Password");
		lblPassword.setBounds(53, 87, 96, 12);
		contentPane.add(lblPassword);
		
		usernameinput = new JTextField();
		usernameinput.setBounds(130, 39, 96, 18);
		contentPane.add(usernameinput);
		usernameinput.setColumns(10);
		
		passwordinput = new JTextField();
		passwordinput.setBounds(130, 84, 96, 18);
		passwordinput.setColumns(10);
		contentPane.add(passwordinput);
		
		JButton SubmitBTN = new JButton("Submit");
		SubmitBTN.setBounds(130, 142, 84, 20);
		SubmitBTN.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String uname = usernameinput.getText();
				String pass = passwordinput.getText();
				
				if(uname.equals("") || pass.equals("")) {
					JOptionPane.showMessageDialog( null, "Validation failed");
				}
				else {
					JOptionPane.showMessageDialog(null, "Validation success");
				}
				
			}
		});
		contentPane.add(SubmitBTN);

	}
}

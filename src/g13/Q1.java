package g13;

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
	private JTextField Userinput;
	private JTextField passwordinput;
	private JLabel lblNewLabel_1;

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
		
		JLabel lblNewLabel = new JLabel("Username");
		lblNewLabel.setBounds(53, 44, 77, 12);
		contentPane.add(lblNewLabel);
		
		JLabel lblPassword = new JLabel("Password");
		lblPassword.setBounds(53, 77, 57, 12);
		contentPane.add(lblPassword);
		
		Userinput = new JTextField();
		Userinput.setBounds(140, 41, 96, 18);
		contentPane.add(Userinput);
		Userinput.setColumns(10);
		
		passwordinput = new JTextField();
		passwordinput.setColumns(10);
		passwordinput.setBounds(140, 74, 96, 18);
		contentPane.add(passwordinput);
		
		JButton BTN = new JButton("Login");
		BTN.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String a = Userinput.getText();
				String pass = passwordinput.getText();
				
				if(a.equals("admin") && pass.equals("admin")){
					JOptionPane.showMessageDialog(null, "Login verified");
				}
				else {
					JOptionPane.showMessageDialog(null, "Login unsuccessful");
				}
				
			}
		});
		BTN.setBounds(152, 130, 84, 20);
		contentPane.add(BTN);
		
		lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setBounds(53, 158, 44, 12);
		contentPane.add(lblNewLabel_1);

	}
}

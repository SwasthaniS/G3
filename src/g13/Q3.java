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
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.awt.event.ActionEvent;

public class Q3 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField FNinput;
	private JTextField LNinput;
	private JTextField Ainput;
	private JTextField Pinput;
	private JTextField Sinput;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Q3 frame = new Q3();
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
	public Q3() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("First Name");
		lblNewLabel.setBounds(57, 46, 69, 12);
		contentPane.add(lblNewLabel);
		
		JLabel lblLastName = new JLabel("Last Name");
		lblLastName.setBounds(57, 78, 69, 12);
		contentPane.add(lblLastName);
		
		JLabel lblNewLabel_1_1 = new JLabel("Address");
		lblNewLabel_1_1.setBounds(57, 106, 44, 12);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Phone Number");
		lblNewLabel_1_1_1.setBounds(57, 140, 69, 12);
		contentPane.add(lblNewLabel_1_1_1);
		
		JLabel lblNewLabel_1_1_1_1 = new JLabel("Semester");
		lblNewLabel_1_1_1_1.setBounds(57, 166, 69, 12);
		contentPane.add(lblNewLabel_1_1_1_1);
		
		FNinput = new JTextField();
		FNinput.setBounds(132, 43, 96, 18);
		contentPane.add(FNinput);
		FNinput.setColumns(10);
		
		LNinput = new JTextField();
		LNinput.setColumns(10);
		LNinput.setBounds(132, 75, 96, 18);
		contentPane.add(LNinput);
		
		Ainput = new JTextField();
		Ainput.setColumns(10);
		Ainput.setBounds(132, 103, 96, 18);
		contentPane.add(Ainput);
		
		Pinput = new JTextField();
		Pinput.setColumns(10);
		Pinput.setBounds(132, 137, 96, 18);
		contentPane.add(Pinput);
		
		Sinput = new JTextField();
		Sinput.setColumns(10);
		Sinput.setBounds(132, 163, 96, 18);
		contentPane.add(Sinput);
		
		JButton BTN = new JButton("Submit");
		BTN.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent e) {
				String first_name = FNinput.getText();
				String last_name = LNinput.getText();
				String phone_num = Pinput.getText();
				String add = Ainput.getText();
				String sem = Sinput.getText();
				
				try {
					BufferedWriter bfw = new BufferedWriter(new FileWriter("writing.csv"));
					bfw.write(first_name);
					bfw.write(",");
					bfw.write(last_name);
					bfw.write(",");
					bfw.write(add);
					bfw.write(",");
					bfw.write(phone_num);
					bfw.write(",");
					bfw.write(sem);
					bfw.close();
				
				}
				catch(IOException e1) {
					e1.printStackTrace();
				}
				JOptionPane.showMessageDialog(null, "Written in csv");
				
			}
		});
		BTN.setBounds(116, 191, 84, 20);
		contentPane.add(BTN);

	}

}

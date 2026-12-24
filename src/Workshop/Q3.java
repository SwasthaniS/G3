package Workshop;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.awt.event.ActionEvent;

public class Q3 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField FN;
	private JTextField LN;
	private JTextField CN;
	private JTextField A;
	private JTextField S;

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
		lblNewLabel.setBounds(38, 32, 68, 12);
		contentPane.add(lblNewLabel);
		
		JLabel lblLastName = new JLabel("Last Name");
		lblLastName.setBounds(38, 57, 68, 12);
		contentPane.add(lblLastName);
		
		JLabel lblNewLabel_1_1 = new JLabel("Contact Number");
		lblNewLabel_1_1.setBounds(38, 82, 89, 12);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Address");
		lblNewLabel_1_1_1.setBounds(38, 104, 68, 12);
		contentPane.add(lblNewLabel_1_1_1);
		
		JLabel lblNewLabel_1_1_1_1 = new JLabel("Semester");
		lblNewLabel_1_1_1_1.setBounds(38, 126, 68, 12);
		contentPane.add(lblNewLabel_1_1_1_1);
		
		FN = new JTextField();
		FN.setBounds(106, 29, 96, 18);
		contentPane.add(FN);
		FN.setColumns(10);
		
		LN = new JTextField();
		LN.setColumns(10);
		LN.setBounds(116, 54, 96, 18);
		contentPane.add(LN);
		
		CN = new JTextField();
		CN.setColumns(10);
		CN.setBounds(126, 79, 96, 18);
		contentPane.add(CN);
		
		A = new JTextField();
		A.setColumns(10);
		A.setBounds(91, 101, 96, 18);
		contentPane.add(A);
		
		S = new JTextField();
		S.setColumns(10);
		S.setBounds(91, 123, 96, 18);
		contentPane.add(S);
		
		JButton SubmitBTN = new JButton("Submit");
		SubmitBTN.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String fname = FN.getText();
				String lname = LN.getText();
				String contact = CN.getText();
				String add = A.getText();
				String semester= S.getText();
				try {
					BufferedWriter bfw = new BufferedWriter(new FileWriter("details.csv"));
					bfw.write(fname);
					bfw.write(",");
					bfw.write(lname);
					bfw.write(",");
					bfw.write(contact);
					bfw.write(",");
					bfw.write(add);
					bfw.write(",");
					bfw.write(semester);
					bfw.close();
					
				}
				catch(Exception e1) {
					e1.printStackTrace();
					
				}
				
			}
		});
		SubmitBTN.setBounds(103, 174, 84, 20);
		contentPane.add(SubmitBTN);

	}

}

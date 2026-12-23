package Gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class Calculator extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField V1;
	private JTextField V2;
	private JTextField Result;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Calculator frame = new Calculator();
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
	public Calculator() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Value 1");
		lblNewLabel.setBounds(60, 41, 58, 12);
		contentPane.add(lblNewLabel);
		
		JLabel lblValue = new JLabel("Value 2");
		lblValue.setBounds(60, 70, 58, 12);
		contentPane.add(lblValue);
		
		V1 = new JTextField();
		V1.setBounds(141, 38, 96, 18);
		contentPane.add(V1);
		V1.setColumns(10);
		
		V2 = new JTextField();
		V2.setColumns(10);
		V2.setBounds(141, 67, 96, 18);
		contentPane.add(V2);
		
		JButton btnNewButton = new JButton("+");
		btnNewButton.setBackground(new Color(0, 0, 128));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String str = V1.getText();
				Double d1 = Double.parseDouble(str);
				
				String str2 = V2.getText();
				Double d2 = Double.parseDouble(str2);
				
				double result = d1+d2;
				String finalresult = String.valueOf(result);
				
				Result.setText(finalresult);
			}
		});
		btnNewButton.setBounds(298, 37, 51, 20);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("-");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String str = V1.getText();
				Double d1 = Double.parseDouble(str);
				
				String str2 = V2.getText();
				Double d2 = Double.parseDouble(str2);
				
				double result = d1-d2;
				String finalresult = String.valueOf(result);
				
				Result.setText(finalresult);
				
			}
		});
		btnNewButton_1.setBounds(298, 66, 51, 20);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_1_1 = new JButton("x");
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String str = V1.getText();
				Double d1 = Double.parseDouble(str);
				
				String str2 = V2.getText();
				Double d2 = Double.parseDouble(str2);
				
				double result = d1*d2;
				String finalresult = String.valueOf(result);
				
				Result.setText(finalresult);
			}
		});
		btnNewButton_1_1.setBounds(298, 96, 51, 20);
		contentPane.add(btnNewButton_1_1);
		
		JButton btnNewButton_1_1_1 = new JButton("/");
		btnNewButton_1_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String str = V1.getText();
				Double d1 = Double.parseDouble(str);
				
				String str2 = V2.getText();
				Double d2 = Double.parseDouble(str2);
				
				double result = d1/d2;
				String finalresult = String.valueOf(result);
				
				Result.setText(finalresult);
			}
		});
		btnNewButton_1_1_1.setBounds(298, 126, 51, 20);
		contentPane.add(btnNewButton_1_1_1);
		
		Result = new JTextField();
		Result.setColumns(10);
		Result.setBounds(94, 156, 96, 18);
		contentPane.add(Result);
		
		JLabel lblResult = new JLabel("Result");
		lblResult.setBounds(29, 159, 58, 12);
		contentPane.add(lblResult);

	}
}

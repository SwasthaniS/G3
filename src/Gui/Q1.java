package Gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.FlowLayout;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Q1 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField nameF;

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
		setBounds(100, 100, 429, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Name");
		lblNewLabel.setBackground(new Color(255, 255, 255));
		lblNewLabel.setBounds(54, 10, 50, 54);
		contentPane.add(lblNewLabel);
		
		nameF = new JTextField();
		nameF.setBounds(143, 28, 96, 18);
		contentPane.add(nameF);
		nameF.setColumns(10);
		
		JButton nameBTN = new JButton("Submit");
		nameBTN.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String str = nameF.getText();
				JOptionPane.showConfirmDialog(null, str);
				
				
			}
		});
		nameBTN.setBackground(new Color(128, 255, 0));
		nameBTN.setBounds(107, 87, 132, 54);
		contentPane.add(nameBTN);

	}
}

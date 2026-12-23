package Workshop;
import java.awt.EventQueue;



import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.CardLayout;
import java.awt.Color;

public class Q5 extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Q5 frame = new Q5();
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
    public Q5() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JPanel panel = new JPanel();
        panel.setBounds(36, 50, 378, 130);
        contentPane.add(panel);
        panel.setLayout(new CardLayout(0, 0));

        JPanel panel_1 = new JPanel();
        panel_1.setBackground(new Color(0, 0, 0));
        panel.add(panel_1, "1");

        JPanel panel_2 = new JPanel();
        panel_2.setBackground(new Color(0, 0, 128));
        panel.add(panel_2, "2");

        JPanel panel_3 = new JPanel();
        panel_3.setBackground(new Color(0, 128, 0));
        panel.add(panel_3, "3");

        CardLayout c = (CardLayout) panel.getLayout();

        JButton btnNewButton = new JButton("1");
        btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                c.show(panel, "1");
               
            }
        });
        btnNewButton.setBounds(36, 228, 105, 27);
        contentPane.add(btnNewButton);

        JButton btnNewButton_1 = new JButton("2");
        btnNewButton_1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                c.show(panel, "2");
            }
        });
        btnNewButton_1.setBounds(155, 228, 105, 27);
        contentPane.add(btnNewButton_1);

        JButton btnNewButton_2 = new JButton("3");
        btnNewButton_2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                c.show(panel, "3");
            }
        });
        btnNewButton_2.setBounds(285, 228, 105, 27);
        contentPane.add(btnNewButton_2);

    }
}
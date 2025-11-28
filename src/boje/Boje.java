package boje;

import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.BorderFactory;
import javax.swing.JColorChooser;
import javax.swing.JPanel;

import javax.swing.JFrame;
import javax.swing.JButton;

public class Boje {

	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Boje window = new Boje();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Boje() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JButton btnNewButton = new JButton("Border color");
		btnNewButton.setBounds(156, 72, 135, 38);
		frame.getContentPane().add(btnNewButton);
		
		
		
		
		JButton btnInnerColor = new JButton("Inner color");
		btnInnerColor.setBounds(153, 139, 138, 38);
		frame.getContentPane().add(btnInnerColor);
		
		btnNewButton.addActionListener(e -> {
            Color c = JColorChooser.showDialog(null, "Odaberi boju ivice", Color.BLACK);
            if (c != null) {
                btnNewButton.setBorder(BorderFactory.createLineBorder(c, 4)); 
            }
        });

     
        btnInnerColor.addActionListener(e -> {
            Color c = JColorChooser.showDialog(null, "Odaberi unutrašnju boju", btnInnerColor.getBackground());
            if (c != null) {
                btnInnerColor.setBackground(c); 
            }
        });
	}
}

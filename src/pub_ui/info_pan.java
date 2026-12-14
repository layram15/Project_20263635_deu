package pub_ui;

import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import java.util.concurrent.Flow;

public class info_pan extends JPanel {
	
	public info_pan() {
		setBorder(new EmptyBorder(20, 0, 20, 0));
		// TODO Auto-generated constructor stub
		setSize(new Dimension(950, 100));
		setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		panel.setBorder(new EmptyBorder(16, 0, 0, 0));
		panel.setBackground(new Color(255, 255, 255));
		add(panel, BorderLayout.CENTER);
		
		JLabel lblNewLabel = new JLabel("ISBN");
		lblNewLabel.setFont(new Font("굴림", Font.BOLD, 15));
		panel.add(lblNewLabel);
	}

}

package ui.user;

import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.SwingConstants;
import javax.swing.border.CompoundBorder;
import javax.swing.border.LineBorder;
import javax.swing.JTable;

public class userRentDetail_ui extends JFrame {
	private JTable table;
	
	public userRentDetail_ui() {
		
		setTitle("대여 상세");
		setResizable(false);
		setSize(new Dimension(600, 500));
		setLocationRelativeTo(null);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		
		JPanel base_pan = new JPanel();
		base_pan.setBackground(new Color(255, 255, 255));
		getContentPane().add(base_pan, BorderLayout.CENTER);
		base_pan.setLayout(new BorderLayout(0, 0));
		
		JPanel nth_pan = new JPanel();
		nth_pan.setBackground(new Color(255, 255, 255));
		nth_pan.setBorder(new EmptyBorder(10, 10, 30, 10));
		base_pan.add(nth_pan, BorderLayout.NORTH);
		nth_pan.setLayout(new BorderLayout(0, 0));
		
		JLabel top_info_lab = new JLabel("test");
		top_info_lab.setFont(new Font("굴림", Font.PLAIN, 18));
		nth_pan.add(top_info_lab, BorderLayout.CENTER);
		
		JPanel center_pan = new JPanel();
		center_pan.setBorder(new EmptyBorder(0, 15, 40, 15));
		center_pan.setBackground(new Color(255, 255, 255));
		base_pan.add(center_pan, BorderLayout.CENTER);
		center_pan.setLayout(new BorderLayout(0, 30));
		
		JPanel notice_pan = new JPanel();
		notice_pan.setBackground(new Color(255, 255, 255));
		notice_pan.setBorder(new CompoundBorder(new LineBorder(new Color(0, 0, 0)), new EmptyBorder(5, 0, 5, 0)));
		center_pan.add(notice_pan, BorderLayout.NORTH);
		notice_pan.setLayout(new GridLayout(0, 3, 0, 0));
		
		JLabel isbn_lab = new JLabel("ISBN");
		isbn_lab.setFont(new Font("굴림", Font.PLAIN, 18));
		isbn_lab.setHorizontalAlignment(SwingConstants.CENTER);
		notice_pan.add(isbn_lab);
		
		JLabel title_lab = new JLabel("제목");
		title_lab.setFont(new Font("굴림", Font.PLAIN, 18));
		title_lab.setHorizontalAlignment(SwingConstants.CENTER);
		notice_pan.add(title_lab);
		
		JLabel rentDate_lab = new JLabel("대여일");
		rentDate_lab.setFont(new Font("굴림", Font.PLAIN, 18));
		rentDate_lab.setHorizontalAlignment(SwingConstants.CENTER);
		notice_pan.add(rentDate_lab);
		
		JPanel table_pan = new JPanel();
		table_pan.setBorder(new LineBorder(new Color(0, 0, 0)));
		table_pan.setBackground(new Color(255, 255, 255));
		center_pan.add(table_pan, BorderLayout.CENTER);
		table_pan.setLayout(new BorderLayout(0, 0));
		
		table = new JTable();
		table_pan.add(table, BorderLayout.CENTER);
		
		
		setVisible(true);
	}

}

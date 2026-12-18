package ui;

import java.awt.Dimension;

import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import logic.rentManager;
import java.awt.Color;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.border.LineBorder;
import javax.swing.JButton;
import java.awt.FlowLayout;
import javax.swing.SwingConstants;
import java.awt.Font;

public class rent_ui extends JPanel{
	
	private rentManager rm;
	
	public rent_ui(rentManager p_rm) {
		
		setBorder(new EmptyBorder(70, 50, 30, 50));
		setSize(new Dimension(1050, 770));
		setLayout(new BorderLayout(0, 0));
		
		JPanel base_pan = new JPanel();
		add(base_pan, BorderLayout.CENTER);
		base_pan.setLayout(new GridLayout(0, 2, 0, 0));
		
		JPanel left_pan = new JPanel();
		left_pan.setBorder(new EmptyBorder(70, 0, 0, 30));
		base_pan.add(left_pan);
		left_pan.setLayout(new BorderLayout(0, 0));
		
		JPanel sel_book_pan = new JPanel();
		sel_book_pan.setBorder(new LineBorder(new Color(0, 0, 0)));
		sel_book_pan.setBackground(new Color(255, 255, 255));
		left_pan.add(sel_book_pan, BorderLayout.CENTER);
		sel_book_pan.setLayout(new GridLayout(0, 1, 0, 0));
		
		JPanel L_top_pan = new JPanel();
		L_top_pan.setBackground(new Color(255, 255, 255));
		sel_book_pan.add(L_top_pan);
		
		JPanel L_under_pan = new JPanel();
		L_under_pan.setBorder(new EmptyBorder(0, 20, 10, 20));
		L_under_pan.setBackground(new Color(255, 255, 255));
		sel_book_pan.add(L_under_pan);
		L_under_pan.setLayout(new BorderLayout(0, 0));
		
		JPanel L_btn_pan = new JPanel();
		L_btn_pan.setBackground(new Color(255, 255, 255));
		L_under_pan.add(L_btn_pan, BorderLayout.SOUTH);
		L_btn_pan.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		JButton search_book_btn = new JButton("도서 검색");
		search_book_btn.setBackground(new Color(255, 255, 255));
		search_book_btn.setFont(new Font("굴림", Font.BOLD, 20));
		search_book_btn.setPreferredSize(new Dimension(350, 60));
		L_btn_pan.add(search_book_btn);
		
		JPanel right_pan = new JPanel();
		right_pan.setBorder(new EmptyBorder(70, 30, 0, 0));
		base_pan.add(right_pan);
		right_pan.setLayout(new BorderLayout(0, 0));
		
		JPanel input_user_pan = new JPanel();
		input_user_pan.setBorder(new LineBorder(new Color(0, 0, 0)));
		input_user_pan.setBackground(new Color(255, 255, 255));
		right_pan.add(input_user_pan, BorderLayout.CENTER);
		input_user_pan.setLayout(new GridLayout(2, 1, 0, 0));
		
		JPanel R_top_pan = new JPanel();
		R_top_pan.setBackground(new Color(255, 255, 255));
		input_user_pan.add(R_top_pan);
		
		JPanel R_under_pan = new JPanel();
		R_under_pan.setBorder(new EmptyBorder(0, 20, 10, 20));
		R_under_pan.setBackground(new Color(255, 255, 255));
		input_user_pan.add(R_under_pan);
		R_under_pan.setLayout(new BorderLayout(0, 0));
		
		JPanel R_btn_pan = new JPanel();
		R_btn_pan.setBackground(new Color(255, 255, 255));
		R_under_pan.add(R_btn_pan, BorderLayout.SOUTH);
		
		JButton do_rent_btn = new JButton("대여하기");
		do_rent_btn.setBackground(new Color(255, 255, 255));
		do_rent_btn.setFont(new Font("굴림", Font.BOLD, 20));
		do_rent_btn.setPreferredSize(new Dimension(350, 60));
		R_btn_pan.add(do_rent_btn);
		// TODO Auto-generated constructor stub
	}
}

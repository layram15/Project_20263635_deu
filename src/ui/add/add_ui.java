package ui.add;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import logic.bookManager;
import logic.userManager;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.Color;
import javax.swing.border.LineBorder;
import javax.swing.border.CompoundBorder;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;

public class add_ui extends JPanel{
	
	private bookManager bm;
	private userManager um; 
	
	private addBook_ui addbook;
	private addUser_ui adduser;
	
	public add_ui(bookManager p_bm, userManager p_um) {
		
		bm = p_bm;
		um = p_um;
		
		setBorder(new EmptyBorder(30, 50, 70, 50));
		setSize(new Dimension(1050, 770));
		setLayout(new BorderLayout(0, 0));
		
		JPanel base_pan = new JPanel();
		add(base_pan, BorderLayout.CENTER);
		base_pan.setLayout(new GridLayout(0, 2, 60,0));
		
		JPanel add_book_pan = new JPanel();
		add_book_pan.setBorder(new CompoundBorder(new LineBorder(new Color(0, 0, 0)), new EmptyBorder(40, 20, 0, 20)));
		add_book_pan.setBackground(new Color(255, 255, 255));
		base_pan.add(add_book_pan);
		add_book_pan.setLayout(new GridLayout(3, 0, 0, 0));
		
		JPanel L_top_pan = new JPanel();
		L_top_pan.setBorder(new EmptyBorder(0, 0, 50, 0));
		L_top_pan.setBackground(new Color(255, 255, 255));
		add_book_pan.add(L_top_pan);
		L_top_pan.setLayout(new BorderLayout(0, 0));
		
		JPanel L_notice_pan = new JPanel();
		L_notice_pan.setBackground(new Color(255, 255, 255));
		L_notice_pan.setBorder(new LineBorder(new Color(0, 0, 0)));
		L_top_pan.add(L_notice_pan, BorderLayout.CENTER);
		L_notice_pan.setLayout(new BorderLayout(0, 0));
		
		JLabel L_title_lab = new JLabel("도서 등록");
		L_title_lab.setFont(new Font("굴림", Font.BOLD, 25));
		L_title_lab.setHorizontalAlignment(SwingConstants.CENTER);
		L_notice_pan.add(L_title_lab, BorderLayout.CENTER);
		
		JPanel L_mid_pan = new JPanel();
		L_mid_pan.setBackground(new Color(255, 255, 255));
		add_book_pan.add(L_mid_pan);
		L_mid_pan.setLayout(new BorderLayout(0, 0));
		
		JLabel L_sub_lab = new JLabel("신규 도서 등록");
		L_sub_lab.setFont(new Font("굴림", Font.PLAIN, 15));
		L_sub_lab.setHorizontalAlignment(SwingConstants.CENTER);
		L_mid_pan.add(L_sub_lab, BorderLayout.NORTH);
		
		JLabel L_main_lab = new JLabel("도서 등록하기 ->");
		L_main_lab.setFont(new Font("굴림", Font.BOLD, 25));
		L_main_lab.setHorizontalAlignment(SwingConstants.CENTER);
		L_main_lab.addMouseListener(new MouseAdapter() {
			
			
			@Override
			public void mouseClicked(MouseEvent e) {
			
				if(addbook == null || !addbook.isDisplayable())
				{
					addbook = new addBook_ui(bm);
				}
				
				addbook.toFront();
			}
		});
		L_mid_pan.add(L_main_lab, BorderLayout.CENTER);
		
		JPanel add_user_pan = new JPanel();
		add_user_pan.setBorder(new CompoundBorder(new LineBorder(new Color(0, 0, 0)), new EmptyBorder(40, 20, 0, 20)));
		add_user_pan.setBackground(new Color(255, 255, 255));
		base_pan.add(add_user_pan);
		add_user_pan.setLayout(new GridLayout(3, 0, 0, 0));
		
		JPanel R_top_pan = new JPanel();
		R_top_pan.setBorder(new EmptyBorder(0, 0, 50, 0));
		R_top_pan.setBackground(new Color(255, 255, 255));
		add_user_pan.add(R_top_pan);
		R_top_pan.setLayout(new BorderLayout(0, 0));
		
		JPanel R_notice_pan = new JPanel();
		R_notice_pan.setBackground(new Color(255, 255, 255));
		R_notice_pan.setBorder(new LineBorder(new Color(0, 0, 0)));
		R_top_pan.add(R_notice_pan, BorderLayout.CENTER);
		R_notice_pan.setLayout(new BorderLayout(0, 0));
		
		JLabel R_title_lab = new JLabel("회원 등록");
		R_title_lab.setFont(new Font("굴림", Font.BOLD, 25));
		R_title_lab.setHorizontalAlignment(SwingConstants.CENTER);
		R_notice_pan.add(R_title_lab, BorderLayout.CENTER);
		
		JPanel R_mid_pan = new JPanel();
		R_mid_pan.setBackground(new Color(255, 255, 255));
		add_user_pan.add(R_mid_pan);
		R_mid_pan.setLayout(new BorderLayout(0, 0));
		
		JLabel R_sub_lab = new JLabel("신규 회원 등록");
		R_sub_lab.setFont(new Font("굴림", Font.PLAIN, 15));
		R_sub_lab.setHorizontalAlignment(SwingConstants.CENTER);
		R_mid_pan.add(R_sub_lab, BorderLayout.NORTH);
		
		JLabel R_main_lab = new JLabel("회원 등록하기 ->");
		R_main_lab.setFont(new Font("굴림", Font.BOLD, 25));
		R_main_lab.setHorizontalAlignment(SwingConstants.CENTER);
		R_main_lab.addMouseListener(new MouseAdapter() {
			
			
			@Override
			public void mouseClicked(MouseEvent e) {
				
				if(adduser == null || !adduser.isDisplayable())
				{
					adduser = new addUser_ui(um);
				}
				adduser.toFront();
			}
		});
		R_mid_pan.add(R_main_lab, BorderLayout.CENTER);
		
		JPanel top_pan = new JPanel();
		top_pan.setBorder(new EmptyBorder(0, 0, 50, 0));
		add(top_pan, BorderLayout.NORTH);
		top_pan.setLayout(new BorderLayout(0, 0));
		
		JPanel top_notice_pan = new JPanel();
		top_notice_pan.setBorder(new LineBorder(new Color(0, 0, 0)));
		top_notice_pan.setBackground(new Color(255, 255, 255));
		top_notice_pan.setPreferredSize(new Dimension(950, 80));
		top_pan.add(top_notice_pan, BorderLayout.CENTER);
		top_notice_pan.setLayout(new BorderLayout(0, 0));
		
		JLabel top_title_lab = new JLabel("등록 관리");
		top_title_lab.setFont(new Font("굴림", Font.BOLD, 30));
		top_title_lab.setHorizontalAlignment(SwingConstants.CENTER);
		top_notice_pan.add(top_title_lab, BorderLayout.CENTER);
		
	}

}

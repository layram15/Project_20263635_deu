package ui;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.border.EmptyBorder;

import logic.bookManager;
import logic.rentManager;
import logic.userManager;
import ui.add.add_ui;
import ui.book.book_ui;
import ui.rent.rent_ui;
import ui.rentReturn.book_return_ui;
import ui.user.user_ui;

import java.awt.CardLayout;
import java.awt.Font;

public class home_ui extends JFrame {
	
	private book_ui bui;
	private user_ui uui;
	private rent_ui rui;
	private add_ui aui;
	private book_return_ui brui;
	
	public home_ui(bookManager p_bm, userManager p_um, rentManager p_rm) {
		setResizable(false);
		setTitle("도서 관리 프로그램");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		getContentPane().setLayout(new BorderLayout(0, 0));
	    setSize(1200, 800);
	    setLocationRelativeTo(null);
	    
	    bui = new book_ui(p_bm);
	    uui = new user_ui(p_um);
	    rui = new rent_ui(p_rm);
	    aui = new add_ui(p_bm, p_um);
	    brui = new book_return_ui(p_rm);
	    
	    CardLayout card = new CardLayout();

		JPanel cardPane = new JPanel();
		getContentPane().add(cardPane, BorderLayout.CENTER);
		cardPane.setLayout(card);
		cardPane.add(bui, "BOOK");
		cardPane.add(uui, "USER");
		cardPane.add(rui, "RENT");
		cardPane.add(aui,"ADD");
		cardPane.add(brui, "RETURN");
		
		JPanel sideBarPane = new JPanel();
		sideBarPane.setForeground(new Color(255, 255, 255));
		sideBarPane.setBorder(new EmptyBorder(100, 5, 100, 5));
		sideBarPane.setBackground(new Color(255, 255, 255));
		getContentPane().add(sideBarPane, BorderLayout.EAST);
		sideBarPane.setLayout(new GridLayout(5,1));
		sideBarPane.setPreferredSize(new Dimension(150,50));
		
		JButton intoBook = new JButton("도서");
		intoBook.setBackground(new Color(255, 255, 255));
		intoBook.setFont(new Font("굴림", Font.BOLD, 23));
		intoBook.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				card.show(cardPane, "BOOK");
			}
		});
		sideBarPane.add(intoBook);
		
		JButton intoUser = new JButton("회원");
		intoUser.setBackground(new Color(255, 255, 255));
		intoUser.setFont(new Font("굴림", Font.BOLD, 23));
		intoUser.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				card.show(cardPane, "USER");
			}
		});
		sideBarPane.add(intoUser);
		
		JButton intoRent = new JButton("대여");
		intoRent.setBackground(new Color(255, 255, 255));
		intoRent.setFont(new Font("굴림", Font.BOLD, 23));
		intoRent.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				card.show(cardPane, "RENT");
			}
		});
		sideBarPane.add(intoRent);
		
		JButton intoAdd = new JButton("등록");
		intoAdd.setBackground(new Color(255, 255, 255));
		intoAdd.setFont(new Font("굴림", Font.BOLD, 23));
		intoAdd.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				card.show(cardPane, "ADD");
			}
		});
		sideBarPane.add(intoAdd);
		
		JButton intoReturn = new JButton("반납");
		intoReturn.setBackground(new Color(255, 255, 255));
		intoReturn.setFont(new Font("굴림", Font.BOLD, 23));
		intoReturn.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				card.show(cardPane, "RETURN");
			}
		});
		sideBarPane.add(intoReturn);
		
		setVisible(true);
		// TODO Auto-generated constructor stub
	}
	
	
}

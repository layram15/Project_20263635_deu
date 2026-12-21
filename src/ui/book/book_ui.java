package ui.book;

import java.awt.Dimension;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.border.EmptyBorder;

import pub_ui.search_pane;
import ui.book.model.basic_book_model_ui;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import logic.bookManager;

import java.awt.Insets;
import javax.swing.JScrollBar;
import java.awt.ScrollPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JScrollPane;
import javax.swing.border.LineBorder;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;

public class book_ui extends JPanel {
	
	private bookManager bm;
	
	public book_ui(bookManager p_bm) {
		
		bm = p_bm;
		setBorder(new EmptyBorder(30, 50, 70, 50));
		setSize(new Dimension(1050, 770));
		setLayout(new BorderLayout(0, 0));
		
		JPanel view_pane = new JPanel();
		view_pane.setBorder(new LineBorder(new Color(0, 0, 0)));
		view_pane.setBackground(new Color(255, 255, 255));
		add(view_pane, BorderLayout.CENTER);
		view_pane.setLayout(new BorderLayout(0, 0));
		
		JPanel list_pan = new JPanel();
		list_pan.setBackground(new Color(255, 255, 255));
		list_pan.setLayout(new BoxLayout(list_pan, BoxLayout.Y_AXIS));
		
		JScrollPane scrollPane = new JScrollPane(list_pan);
		scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		view_pane.add(scrollPane, BorderLayout.CENTER);
		
		/*
		basic_book_model_ui book = new basic_book_model_ui(null);
		list_pan.add(book);
		list_pan.add(Box.createVerticalStrut(8));
		basic_book_model_ui book1 = new basic_book_model_ui(null);
		list_pan.add(book1);
		*/
		
		JPanel north_pane = new JPanel();
		north_pane.setPreferredSize(new Dimension(950, 200));
		add(north_pane, BorderLayout.NORTH);
		north_pane.setLayout(new GridLayout(2,1));
		
		
		search_pane search = new search_pane(new String[] {"제목", "저자", "출판사"});
		search.getSearchButton().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				String category = search.getSelectedCategory();
				String word = search.getKeyword();
				
				search.clearTextField();
			}
		});
		north_pane.add(search);
		
		JPanel info_pan = new JPanel();
		info_pan.setBorder(new EmptyBorder(20, 0, 20, 0));
		north_pane.add(info_pan);
		info_pan.setLayout(new BorderLayout(0, 0));
		
		JPanel label_area_pan = new JPanel();
		label_area_pan.setBorder(new LineBorder(new Color(0, 0, 0)));
		label_area_pan.setBackground(new Color(255, 255, 255));
		info_pan.add(label_area_pan, BorderLayout.CENTER);
		GridBagLayout gbl_label_area_pan = new GridBagLayout();
		gbl_label_area_pan.columnWidths = new int[] {0, 0, 0, 0, 0, 0, 0};
		gbl_label_area_pan.rowHeights = new int[]{0, 0};
		gbl_label_area_pan.columnWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
		gbl_label_area_pan.rowWeights = new double[]{0.0, Double.MIN_VALUE};
		label_area_pan.setLayout(gbl_label_area_pan);
		
		JLabel lab_isbn = new JLabel("ISBN");
		lab_isbn.setHorizontalAlignment(SwingConstants.CENTER);
		lab_isbn.setFont(new Font("굴림", Font.BOLD, 20));
		GridBagConstraints gbc_lab_isbn = new GridBagConstraints();
		gbc_lab_isbn.weightx = 1.0;
		gbc_lab_isbn.gridheight = 2;
		gbc_lab_isbn.fill = GridBagConstraints.HORIZONTAL;
		gbc_lab_isbn.insets = new Insets(0, 0, 0, 5);
		gbc_lab_isbn.gridx = 0;
		gbc_lab_isbn.gridy = 0;
		label_area_pan.add(lab_isbn, gbc_lab_isbn);
		
		JLabel lab_tit = new JLabel("제목");
		lab_tit.setHorizontalAlignment(SwingConstants.CENTER);
		lab_tit.setFont(new Font("굴림", Font.BOLD, 20));
		GridBagConstraints gbc_lab_tit = new GridBagConstraints();
		gbc_lab_tit.weightx = 1.0;
		gbc_lab_tit.gridheight = 2;
		gbc_lab_tit.fill = GridBagConstraints.HORIZONTAL;
		gbc_lab_tit.insets = new Insets(0, 0, 0, 5);
		gbc_lab_tit.gridx = 1;
		gbc_lab_tit.gridy = 0;
		label_area_pan.add(lab_tit, gbc_lab_tit);
		
		JLabel lab_aut = new JLabel("저자");
		lab_aut.setHorizontalAlignment(SwingConstants.CENTER);
		lab_aut.setFont(new Font("굴림", Font.BOLD, 20));
		GridBagConstraints gbc_lab_aut = new GridBagConstraints();
		gbc_lab_aut.weightx = 1.0;
		gbc_lab_aut.gridheight = 2;
		gbc_lab_aut.fill = GridBagConstraints.HORIZONTAL;
		gbc_lab_aut.insets = new Insets(0, 0, 0, 5);
		gbc_lab_aut.gridx = 2;
		gbc_lab_aut.gridy = 0;
		label_area_pan.add(lab_aut, gbc_lab_aut);
		
		JLabel lab_stat = new JLabel("상태");
		lab_stat.setHorizontalAlignment(SwingConstants.CENTER);
		lab_stat.setFont(new Font("굴림", Font.BOLD, 20));
		GridBagConstraints gbc_lab_stat = new GridBagConstraints();
		gbc_lab_stat.weightx = 1.0;
		gbc_lab_stat.gridheight = 2;
		gbc_lab_stat.fill = GridBagConstraints.HORIZONTAL;
		gbc_lab_stat.insets = new Insets(0, 0, 0, 5);
		gbc_lab_stat.gridx = 3;
		gbc_lab_stat.gridy = 0;
		label_area_pan.add(lab_stat, gbc_lab_stat);
		
		JLabel lab_info = new JLabel("상세");
		lab_info.setHorizontalAlignment(SwingConstants.CENTER);
		lab_info.setFont(new Font("굴림", Font.BOLD, 20));
		GridBagConstraints gbc_lab_info = new GridBagConstraints();
		gbc_lab_info.weightx = 1.0;
		gbc_lab_info.gridheight = 2;
		gbc_lab_info.fill = GridBagConstraints.HORIZONTAL;
		gbc_lab_info.insets = new Insets(0, 0, 0, 5);
		gbc_lab_info.gridx = 4;
		gbc_lab_info.gridy = 0;
		label_area_pan.add(lab_info, gbc_lab_info);
		
		JLabel lab_updt = new JLabel("수정");
		lab_updt.setHorizontalAlignment(SwingConstants.CENTER);
		lab_updt.setFont(new Font("굴림", Font.BOLD, 20));
		GridBagConstraints gbc_lab_updt = new GridBagConstraints();
		gbc_lab_updt.weightx = 1.0;
		gbc_lab_updt.gridheight = 2;
		gbc_lab_updt.fill = GridBagConstraints.HORIZONTAL;
		gbc_lab_updt.insets = new Insets(0, 0, 0, 5);
		gbc_lab_updt.gridx = 5;
		gbc_lab_updt.gridy = 0;
		label_area_pan.add(lab_updt, gbc_lab_updt);
		
		JLabel lab_del = new JLabel("삭제");
		lab_del.setHorizontalAlignment(SwingConstants.CENTER);
		lab_del.setFont(new Font("굴림", Font.BOLD, 20));
		GridBagConstraints gbc_lab_del = new GridBagConstraints();
		gbc_lab_del.fill = GridBagConstraints.HORIZONTAL;
		gbc_lab_del.weightx = 1.0;
		gbc_lab_del.gridheight = 2;
		gbc_lab_del.gridx = 6;
		gbc_lab_del.gridy = 0;
		label_area_pan.add(lab_del, gbc_lab_del);
		
		setVisible(true);
	}

}

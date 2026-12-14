package ui;

import java.awt.Dimension;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.border.EmptyBorder;

import pub_ui.info_pan;
import pub_ui.search_pane;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

public class book_ui extends JPanel {
	
	public book_ui() {
		setBorder(new EmptyBorder(30, 50, 70, 50));
		setSize(new Dimension(1050, 770));
		setLayout(new BorderLayout(0, 0));
		
		JPanel view_pane = new JPanel();
		view_pane.setBackground(new Color(255, 255, 255));
		add(view_pane, BorderLayout.CENTER);
		
		JPanel north_pane = new JPanel();
		north_pane.setPreferredSize(new Dimension(950, 200));
		add(north_pane, BorderLayout.NORTH);
		north_pane.setLayout(new GridLayout(2,1));
		
		
		search_pane search = new search_pane(new String[] {"제목", "저자", "출판사"});
		
		north_pane.add(search);
		
		JPanel info_pan = new JPanel();
		info_pan.setBorder(new EmptyBorder(20, 0, 20, 0));
		north_pane.add(info_pan);
		info_pan.setLayout(new BorderLayout(0, 0));
		
		JPanel label_area_pan = new JPanel();
		label_area_pan.setBackground(new Color(255, 255, 255));
		info_pan.add(label_area_pan, BorderLayout.CENTER);
		GridBagLayout gbl_label_area_pan = new GridBagLayout();
		gbl_label_area_pan.columnWidths = new int[]{0};
		gbl_label_area_pan.rowHeights = new int[]{0};
		gbl_label_area_pan.columnWeights = new double[]{Double.MIN_VALUE};
		gbl_label_area_pan.rowWeights = new double[]{Double.MIN_VALUE};
		label_area_pan.setLayout(gbl_label_area_pan);
		
		GridBagConstraints gbc = new GridBagConstraints();
		
		setVisible(true);
	}

}

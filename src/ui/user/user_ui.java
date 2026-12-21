package ui.user;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;

import logic.userManager;
import pub_ui.search_pane;
import javax.swing.border.LineBorder;
import javax.swing.SwingConstants;

public class user_ui extends JPanel {
	
	private userManager um;
	
	public user_ui(userManager p_um) {
		
		um = p_um;
		
		setBorder(new EmptyBorder(30, 50, 70, 50));
		setSize(new Dimension(1050, 770));
		setLayout(new BorderLayout(0, 0));
		
		JPanel view_pane = new JPanel();
		view_pane.setBorder(new LineBorder(new Color(0, 0, 0)));
		view_pane.setBackground(new Color(255, 255, 255));
		add(view_pane, BorderLayout.CENTER);
		
		JScrollPane scrollPane = new JScrollPane();
		view_pane.add(scrollPane);
		
		JPanel north_pane = new JPanel();
		north_pane.setPreferredSize(new Dimension(950, 200));
		add(north_pane, BorderLayout.NORTH);
		north_pane.setLayout(new GridLayout(2,1));
		
		
		search_pane search = new search_pane(new String[] {"이름", "전화번호", "회원번호"});
		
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
		
		JLabel lab_id = new JLabel("회원번호");
		lab_id.setHorizontalAlignment(SwingConstants.CENTER);
		lab_id.setFont(new Font("굴림", Font.BOLD, 20));
		GridBagConstraints gbc_lab_id = new GridBagConstraints();
		gbc_lab_id.weightx = 1.0;
		gbc_lab_id.gridheight = 2;
		gbc_lab_id.fill = GridBagConstraints.HORIZONTAL;
		gbc_lab_id.insets = new Insets(0, 0, 0, 5);
		gbc_lab_id.gridx = 0;
		gbc_lab_id.gridy = 0;
		label_area_pan.add(lab_id, gbc_lab_id);
		
		JLabel lab_name = new JLabel("이름");
		lab_name.setHorizontalAlignment(SwingConstants.CENTER);
		lab_name.setFont(new Font("굴림", Font.BOLD, 20));
		GridBagConstraints gbc_lab_name = new GridBagConstraints();
		gbc_lab_name.weightx = 1.0;
		gbc_lab_name.gridheight = 2;
		gbc_lab_name.fill = GridBagConstraints.HORIZONTAL;
		gbc_lab_name.insets = new Insets(0, 0, 0, 5);
		gbc_lab_name.gridx = 1;
		gbc_lab_name.gridy = 0;
		label_area_pan.add(lab_name, gbc_lab_name);
		
		JLabel lab_phone = new JLabel("전화번호");
		lab_phone.setHorizontalAlignment(SwingConstants.CENTER);
		lab_phone.setFont(new Font("굴림", Font.BOLD, 20));
		GridBagConstraints gbc_lab_phone = new GridBagConstraints();
		gbc_lab_phone.weightx = 1.0;
		gbc_lab_phone.gridheight = 2;
		gbc_lab_phone.fill = GridBagConstraints.HORIZONTAL;
		gbc_lab_phone.insets = new Insets(0, 0, 0, 5);
		gbc_lab_phone.gridx = 2;
		gbc_lab_phone.gridy = 0;
		label_area_pan.add(lab_phone, gbc_lab_phone);
		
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

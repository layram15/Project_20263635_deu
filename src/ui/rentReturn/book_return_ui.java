package ui.rentReturn;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import logic.rentManager;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Insets;
import javax.swing.border.LineBorder;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.border.CompoundBorder;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JTextField;

public class book_return_ui extends JPanel {
	
	private rentManager rm;
	private JTextField C_id_txf;
	private JTextField C_name_txf;
	private JTextField C_phone_txf;
	
	public book_return_ui(rentManager p_rm) {
		
		rm = p_rm;
		
		setBorder(new EmptyBorder(30, 60, 50, 60));
		setSize(new Dimension(1050, 770));
		setLayout(new BorderLayout(0, 0));
		
		JPanel base_pan = new JPanel();
		add(base_pan, BorderLayout.CENTER);
		base_pan.setLayout(new BorderLayout(0, 20));
		
		JPanel top_pan = new JPanel();
		top_pan.setBorder(new CompoundBorder(new LineBorder(new Color(0, 0, 0)), new EmptyBorder(10, 0, 10, 0)));
		top_pan.setBackground(new Color(255, 255, 255));
		base_pan.add(top_pan, BorderLayout.NORTH);
		top_pan.setLayout(new BorderLayout(0, 0));
		
		JLabel top_lab = new JLabel("반납");
		top_lab.setFont(new Font("굴림", Font.BOLD, 30));
		top_lab.setHorizontalAlignment(SwingConstants.CENTER);
		top_pan.add(top_lab, BorderLayout.CENTER);
		
		JPanel center_pan = new JPanel();
		base_pan.add(center_pan, BorderLayout.CENTER);
		center_pan.setLayout(new BorderLayout(0, 0));
		
		JLabel notice_pan = new JLabel("회원 정보 입력");
		notice_pan.setFont(new Font("굴림", Font.BOLD, 22));
		center_pan.add(notice_pan, BorderLayout.NORTH);
		
		JPanel C_main_pan = new JPanel();
		C_main_pan.setBorder(new LineBorder(new Color(0, 0, 0)));
		C_main_pan.setBackground(new Color(255, 255, 255));
		center_pan.add(C_main_pan, BorderLayout.CENTER);
		C_main_pan.setLayout(new GridLayout(2, 0, 0, 0));
		
		JPanel C_top_pan = new JPanel();
		C_top_pan.setBackground(new Color(255, 255, 255));
		C_main_pan.add(C_top_pan);
		GridBagLayout gbl_C_top_pan = new GridBagLayout();
		gbl_C_top_pan.columnWidths = new int[]{0, 0, 0};
		gbl_C_top_pan.rowHeights = new int[]{0, 0, 0, 0, 0};
		gbl_C_top_pan.columnWeights = new double[]{0.0, 1.0, Double.MIN_VALUE};
		gbl_C_top_pan.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
		C_top_pan.setLayout(gbl_C_top_pan);
		
		JLabel C_id_lab = new JLabel("회원 번호");
		C_id_lab.setFont(new Font("굴림", Font.BOLD, 20));
		GridBagConstraints gbc_C_id_lab = new GridBagConstraints();
		gbc_C_id_lab.insets = new Insets(20, 10, 20, 5);
		gbc_C_id_lab.gridx = 0;
		gbc_C_id_lab.gridy = 0;
		C_top_pan.add(C_id_lab, gbc_C_id_lab);
		
		C_id_txf = new JTextField();
		C_id_txf.setFont(new Font("굴림", Font.PLAIN, 20));
		GridBagConstraints gbc_c_id_txf = new GridBagConstraints();
		gbc_c_id_txf.insets = new Insets(20, 0, 20, 100);
		gbc_c_id_txf.fill = GridBagConstraints.HORIZONTAL;
		gbc_c_id_txf.gridx = 1;
		gbc_c_id_txf.gridy = 0;
		C_top_pan.add(C_id_txf, gbc_c_id_txf);
		C_id_txf.setColumns(10);
		
		JLabel C_name_lab = new JLabel("이름");
		C_name_lab.setFont(new Font("굴림", Font.BOLD, 20));
		GridBagConstraints gbc_C_name_lab = new GridBagConstraints();
		gbc_C_name_lab.insets = new Insets(0, 10, 20, 5);
		gbc_C_name_lab.gridx = 0;
		gbc_C_name_lab.gridy = 1;
		C_top_pan.add(C_name_lab, gbc_C_name_lab);
		
		C_name_txf = new JTextField();
		C_name_txf.setFont(new Font("굴림", Font.PLAIN, 20));
		GridBagConstraints gbc_c_name_txf = new GridBagConstraints();
		gbc_c_name_txf.insets = new Insets(0, 0, 20, 100);
		gbc_c_name_txf.fill = GridBagConstraints.HORIZONTAL;
		gbc_c_name_txf.gridx = 1;
		gbc_c_name_txf.gridy = 1;
		C_top_pan.add(C_name_txf, gbc_c_name_txf);
		C_name_txf.setColumns(10);
		
		JLabel C_phone_lab = new JLabel("전화번호");
		C_phone_lab.setFont(new Font("굴림", Font.BOLD, 20));
		GridBagConstraints gbc_C_phone_lab = new GridBagConstraints();
		gbc_C_phone_lab.insets = new Insets(0, 10, 15, 5);
		gbc_C_phone_lab.gridx = 0;
		gbc_C_phone_lab.gridy = 2;
		C_top_pan.add(C_phone_lab, gbc_C_phone_lab);
		
		C_phone_txf = new JTextField();
		C_phone_txf.setFont(new Font("굴림", Font.PLAIN, 20));
		GridBagConstraints gbc_c_phone_txf = new GridBagConstraints();
		gbc_c_phone_txf.insets = new Insets(0, 0, 15, 100);
		gbc_c_phone_txf.fill = GridBagConstraints.HORIZONTAL;
		gbc_c_phone_txf.gridx = 1;
		gbc_c_phone_txf.gridy = 2;
		C_top_pan.add(C_phone_txf, gbc_c_phone_txf);
		C_phone_txf.setColumns(10);
		
		JPanel C_under_pan = new JPanel();
		C_under_pan.setBorder(new EmptyBorder(0, 20, 20, 20));
		C_under_pan.setBackground(new Color(255, 255, 255));
		C_main_pan.add(C_under_pan);
		C_under_pan.setLayout(new BorderLayout(0, 0));
		
		JButton btnNewButton = new JButton("대여중인 도서 확인");
		btnNewButton.setFont(new Font("굴림", Font.BOLD, 22));
		btnNewButton.setBackground(new Color(255, 255, 255));
		btnNewButton.setPreferredSize(new Dimension(350, 80));
		C_under_pan.add(btnNewButton, BorderLayout.SOUTH);
		
		JPanel empty_pan = new JPanel();
		empty_pan.setBorder(new EmptyBorder(0, 100, 0, 100));
		base_pan.add(empty_pan, BorderLayout.EAST);
		
		
		// TODO Auto-generated constructor stub
	}

}

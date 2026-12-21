package ui.book;

import java.awt.Dimension;

import javax.swing.JFrame;
import java.awt.Color;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.GridBagLayout;
import javax.swing.JTextField;
import java.awt.GridBagConstraints;
import java.awt.GridLayout;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JTextArea;

public class bookDetail_ui extends JFrame {

	private JTextField title_txf;
	private JTextField isbn_txf;
	private JTextField aut_txf;
	private JTextField prc_txf;
	private JTextField link_txf;
	private JTextField isRent_txf;
	
	public bookDetail_ui() {

		getContentPane().setBackground(new Color(255, 255, 255));
		
		JPanel base_pan = new JPanel();
		base_pan.setBackground(new Color(255, 255, 255));
		getContentPane().add(base_pan, BorderLayout.CENTER);
		base_pan.setLayout(new GridLayout(2, 1, 0, 0));
		
		JPanel top_pan = new JPanel();
		top_pan.setBackground(new Color(255, 255, 255));
		base_pan.add(top_pan);
		top_pan.setLayout(new GridLayout(0, 2, 0, 0));
		
		JPanel T_L_img_pan = new JPanel();
		T_L_img_pan.setBorder(new EmptyBorder(20, 20, 20, 20));
		T_L_img_pan.setBackground(new Color(255, 255, 255));
		top_pan.add(T_L_img_pan);
		T_L_img_pan.setLayout(new BorderLayout(0, 0));
		
		JPanel img_pan = new JPanel();
		img_pan.setBorder(new LineBorder(new Color(0, 0, 0)));
		T_L_img_pan.add(img_pan, BorderLayout.CENTER);
		img_pan.setLayout(new BorderLayout(0, 0));
		
		JLabel T_L_img_lab = new JLabel("New label");
		T_L_img_lab.setHorizontalAlignment(SwingConstants.CENTER);
		img_pan.add(T_L_img_lab, BorderLayout.CENTER);
		
		JPanel T_R_info_pan = new JPanel();
		T_R_info_pan.setBorder(new EmptyBorder(20, 0, 20, 20));
		T_R_info_pan.setBackground(new Color(255, 255, 255));
		top_pan.add(T_R_info_pan);
		T_R_info_pan.setLayout(new GridLayout(5, 0, 0, 5));
		
		isbn_txf = new JTextField();
		isbn_txf.setFont(new Font("굴림", Font.PLAIN, 18));
		isbn_txf.setText("test");
		T_R_info_pan.add(isbn_txf);
		isbn_txf.setColumns(10);
		
		title_txf = new JTextField();
		title_txf.setFont(new Font("굴림", Font.PLAIN, 18));
		title_txf.setText("test");
		T_R_info_pan.add(title_txf);
		title_txf.setColumns(10);
		
		aut_txf = new JTextField();
		aut_txf.setFont(new Font("굴림", Font.PLAIN, 18));
		aut_txf.setText("test");
		T_R_info_pan.add(aut_txf);
		aut_txf.setColumns(10);
		
		JTextField pub_txf = new JTextField();
		pub_txf.setFont(new Font("굴림", Font.PLAIN, 18));
		pub_txf.setText("test");
		T_R_info_pan.add(pub_txf);
		pub_txf.setColumns(10);
		
		prc_txf = new JTextField();
		prc_txf.setFont(new Font("굴림", Font.PLAIN, 18));
		prc_txf.setText("test");
		T_R_info_pan.add(prc_txf);
		prc_txf.setColumns(10);
		
		JPanel under_pan = new JPanel();
		under_pan.setBorder(new EmptyBorder(0, 20, 30, 20));
		under_pan.setBackground(new Color(255, 255, 255));
		base_pan.add(under_pan);
		under_pan.setLayout(new BorderLayout(0, 0));
		
		JPanel U_mid_pan = new JPanel();
		U_mid_pan.setBackground(new Color(255, 255, 255));
		U_mid_pan.setBorder(new EmptyBorder(0, 0, 10, 0));
		under_pan.add(U_mid_pan, BorderLayout.NORTH);
		GridBagLayout gbl_U_mid_pan = new GridBagLayout();
		gbl_U_mid_pan.columnWidths = new int[] {0, 0};
		gbl_U_mid_pan.rowHeights = new int[] {0, 0};
		gbl_U_mid_pan.columnWeights = new double[]{1.0, 1.0};
		gbl_U_mid_pan.rowWeights = new double[]{0.0, Double.MIN_VALUE};
		U_mid_pan.setLayout(gbl_U_mid_pan);
		
		isRent_txf = new JTextField();
		isRent_txf.setText("test");
		isRent_txf.setHorizontalAlignment(SwingConstants.CENTER);
		isRent_txf.setFont(new Font("굴림", Font.PLAIN, 20));
		GridBagConstraints gbc_isRent_txf = new GridBagConstraints();
		gbc_isRent_txf.anchor = GridBagConstraints.WEST;
		gbc_isRent_txf.gridx = 0;
		gbc_isRent_txf.gridy = 0;
		U_mid_pan.add(isRent_txf, gbc_isRent_txf);
		isRent_txf.setColumns(10);
		
		link_txf = new JTextField();
		link_txf.setText("test");
		link_txf.setHorizontalAlignment(SwingConstants.CENTER);
		link_txf.setFont(new Font("굴림", Font.PLAIN, 20));
		GridBagConstraints gbc_link_txf = new GridBagConstraints();
		gbc_link_txf.fill = GridBagConstraints.HORIZONTAL;
		gbc_link_txf.weightx = 7.0;
		gbc_link_txf.gridx = 1;
		gbc_link_txf.gridy = 0;
		U_mid_pan.add(link_txf, gbc_link_txf);
		link_txf.setColumns(10);
		
		JPanel U_center_pan = new JPanel();
		U_center_pan.setBackground(new Color(255, 255, 255));
		U_center_pan.setBorder(new LineBorder(new Color(0, 0, 0)));
		under_pan.add(U_center_pan, BorderLayout.CENTER);
		U_center_pan.setLayout(new BorderLayout(0, 0));
		
		JTextArea txtrTest = new JTextArea();
		txtrTest.setFont(new Font("굴림", Font.PLAIN, 18));
		txtrTest.setText("test");
		U_center_pan.add(txtrTest, BorderLayout.CENTER);

		setTitle("도서 상세");
		setResizable(false);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setSize(new Dimension(600, 650));
		setLocationRelativeTo(null);
		setVisible(true);
	}
	
	public void setData(Object... data)
	{
		
	}
}

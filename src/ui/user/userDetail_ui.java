package ui.user;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import model.user;

public class userDetail_ui extends JFrame{
	
	private JTextField name_txf;
	private JTextField id_txf;
	private JTextField birth_txf;
	private JTextField phone_txf;
	private JTextField email_txf;
	private JTextField isRent_txf;
	private JTextField sex_txf;
	private JLabel T_L_img_lab;
	
	public userDetail_ui(user u) {
		
		getContentPane().setBackground(new Color(255, 255, 255));
		
		JPanel base_pan = new JPanel();
		base_pan.setBackground(new Color(255, 255, 255));
		getContentPane().add(base_pan, BorderLayout.CENTER);
		base_pan.setLayout(new BorderLayout(0, 0));
		
		JPanel top_pan = new JPanel();
		top_pan.setBackground(new Color(255, 255, 255));
		base_pan.add(top_pan, BorderLayout.CENTER);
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
		
		T_L_img_lab = new JLabel("이미지 없음");
		T_L_img_lab.setHorizontalAlignment(SwingConstants.CENTER);
		img_pan.add(T_L_img_lab, BorderLayout.CENTER);
		
		JPanel T_R_info_pan = new JPanel();
		T_R_info_pan.setBorder(new EmptyBorder(20, 0, 20, 20));
		T_R_info_pan.setBackground(new Color(255, 255, 255));
		top_pan.add(T_R_info_pan);
		T_R_info_pan.setLayout(new GridLayout(5, 0, 0, 5));
		
		id_txf = new JTextField();
		id_txf.setFont(new Font("굴림", Font.PLAIN, 18));
		id_txf.setText("test");
		T_R_info_pan.add(id_txf);
		id_txf.setColumns(10);
		
		name_txf = new JTextField();
		name_txf.setFont(new Font("굴림", Font.PLAIN, 18));
		name_txf.setText("test");
		T_R_info_pan.add(name_txf);
		name_txf.setColumns(10);
		
		birth_txf = new JTextField();
		birth_txf.setFont(new Font("굴림", Font.PLAIN, 18));
		birth_txf.setText("test");
		T_R_info_pan.add(birth_txf);
		birth_txf.setColumns(10);
		
		sex_txf = new JTextField();
		sex_txf.setFont(new Font("굴림", Font.PLAIN, 18));
		sex_txf.setText("test");
		T_R_info_pan.add(sex_txf);
		sex_txf.setColumns(10);
		
		phone_txf = new JTextField();
		phone_txf.setFont(new Font("굴림", Font.PLAIN, 18));
		phone_txf.setText("test");
		T_R_info_pan.add(phone_txf);
		phone_txf.setColumns(10);
		
		JPanel under_pan = new JPanel();
		under_pan.setBorder(new EmptyBorder(0, 20, 20, 20));
		under_pan.setBackground(new Color(255, 255, 255));
		base_pan.add(under_pan, BorderLayout.SOUTH);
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
		
		email_txf = new JTextField();
		email_txf.setText("test");
		email_txf.setHorizontalAlignment(SwingConstants.CENTER);
		email_txf.setFont(new Font("굴림", Font.PLAIN, 20));
		GridBagConstraints gbc_email_txf = new GridBagConstraints();
		gbc_email_txf.fill = GridBagConstraints.HORIZONTAL;
		gbc_email_txf.weightx = 7.0;
		gbc_email_txf.gridx = 1;
		gbc_email_txf.gridy = 0;
		U_mid_pan.add(email_txf, gbc_email_txf);
		email_txf.setColumns(10);

		setTitle("회원 상세");
		setResizable(false);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setSize(new Dimension(600, 400));
		setLocationRelativeTo(null);
		setVisible(true);
		setData(u);
	}
	
	private void setData(user u)
	{
	    if(u == null)
	    {
	        return;
	    }

	    id_txf.setText(String.valueOf(u.getId()));
	    name_txf.setText(u.getName());
	    birth_txf.setText(u.getBirth() != null ? u.getBirth().toString() : "");
	    sex_txf.setText(u.getSex());
	    phone_txf.setText(u.getPhone());

	    email_txf.setText(u.getEmail());

	    isRent_txf.setText(u.isRent() ? (u.getRent().isOverDue() ? "연체" : "대여중") : "미대여");

	    String imagePath = u.getImage();
	    
	    System.out.println(u.getImage());

	    if(imagePath != null && !imagePath.isBlank())
	    {
	        ImageIcon icon = new ImageIcon(imagePath);

	        if(icon.getIconWidth() > 0)
	        {
	            int width = T_L_img_lab.getWidth();
	            int height = T_L_img_lab.getHeight();

	            if(width > 0 && height > 0)
	            {
	                Image image = icon.getImage().getScaledInstance(
	                    width,
	                    height,
	                    Image.SCALE_SMOOTH
	                );

	                T_L_img_lab.setIcon(new ImageIcon(image));
	                T_L_img_lab.setText("");
	            }
	        }
	        else
	        {
	            T_L_img_lab.setIcon(null);
	            T_L_img_lab.setText("이미지를 불러올 수 없습니다.");
	        }
	    }
	    else
	    {
	        T_L_img_lab.setIcon(null);
	        T_L_img_lab.setText("이미지 없음");
	    }

	    id_txf.setEditable(false);
	    name_txf.setEditable(false);
	    birth_txf.setEditable(false);
	    sex_txf.setEditable(false);
	    phone_txf.setEditable(false);
	    email_txf.setEditable(false);
	    isRent_txf.setEditable(false);
	}
	
}

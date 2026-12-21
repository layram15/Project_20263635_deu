package ui.add;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import logic.userManager;
import java.awt.GridLayout;
import java.awt.SystemColor;

public class addUser_ui extends JFrame {

	private userManager um;
	
	private JTextField id_txf;
	private JTextField name_txf;
	private JTextField birth_txf;
	private JComboBox<String> sex_combo;
	private JTextField phone_txf;
	private JTextField email_txf;
	private JTextField image_txf;
	
	public addUser_ui(userManager p_um) {
		
		um = p_um;
		
		setTitle("회원 등록");
		setResizable(false);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setSize(new Dimension(700, 650));
		setLocationRelativeTo(null);
		
		JPanel base_pan = new JPanel();
		getContentPane().add(base_pan, BorderLayout.CENTER);
		base_pan.setLayout(new BorderLayout(0, 0));
		
		JPanel under_pan = new JPanel();
		under_pan.setBorder(new EmptyBorder(50, 20, 20, 20));
		base_pan.add(under_pan, BorderLayout.SOUTH);
		under_pan.setLayout(new BorderLayout(0, 0));
		
		JButton add_btn = new JButton("등록하기");
		add_btn.setBackground(new Color(192, 192, 192));
		add_btn.setFont(new Font("굴림", Font.BOLD, 25));
		add_btn.setPreferredSize(new Dimension(680, 60));
		under_pan.add(add_btn, BorderLayout.NORTH);
		
		JPanel mid_pan = new JPanel();
		mid_pan.setBorder(new EmptyBorder(20, 20, 20, 40));
		base_pan.add(mid_pan, BorderLayout.CENTER);
		mid_pan.setLayout(new GridLayout(7, 0, 0, 0));
		
		JPanel id_pan = new JPanel();
		id_pan.setBorder(new EmptyBorder(5, 0, 5, 0));
		id_pan.setBackground(SystemColor.control);
		mid_pan.add(id_pan);
		id_pan.setLayout(new BorderLayout(10, 0));

		JLabel id_lab = new JLabel("회원번호");
		id_lab.setFont(new Font("굴림", Font.PLAIN, 15));
		id_lab.setHorizontalAlignment(SwingConstants.CENTER);
		id_lab.setPreferredSize(new Dimension(60,30));
		id_pan.add(id_lab, BorderLayout.WEST);

		id_txf = new JTextField();
		id_txf.setBackground(new Color(255, 255, 255));
		id_pan.add(id_txf, BorderLayout.CENTER);
		id_txf.setColumns(10);

		JPanel name_pan = new JPanel();
		name_pan.setBorder(new EmptyBorder(5, 0, 5, 0));
		name_pan.setBackground(SystemColor.control);
		mid_pan.add(name_pan);
		name_pan.setLayout(new BorderLayout(10, 0));

		JLabel name_lab = new JLabel("이름");
		name_lab.setFont(new Font("굴림", Font.PLAIN, 18));
		name_lab.setHorizontalAlignment(SwingConstants.CENTER);
		name_lab.setPreferredSize(new Dimension(60,30));
		name_pan.add(name_lab, BorderLayout.WEST);

		name_txf = new JTextField();
		name_pan.add(name_txf, BorderLayout.CENTER);
		name_txf.setColumns(10);

		JPanel birth_pan = new JPanel();
		birth_pan.setBorder(new EmptyBorder(5, 0, 5, 0));
		birth_pan.setBackground(SystemColor.control);
		mid_pan.add(birth_pan);
		birth_pan.setLayout(new BorderLayout(10, 0));

		birth_txf = new JTextField();
		birth_pan.add(birth_txf, BorderLayout.CENTER);
		birth_txf.setColumns(10);

		JLabel birth_lab = new JLabel("생년월일");
		birth_lab.setFont(new Font("굴림", Font.PLAIN, 15));
		birth_lab.setHorizontalAlignment(SwingConstants.CENTER);
		birth_lab.setPreferredSize(new Dimension(60,30));
		birth_pan.add(birth_lab, BorderLayout.WEST);

		JPanel sex_pan = new JPanel();
		sex_pan.setBorder(new EmptyBorder(5, 0, 5, 0));
		sex_pan.setBackground(SystemColor.control);
		mid_pan.add(sex_pan);
		sex_pan.setLayout(new BorderLayout(10, 0));

		JLabel sex_lab = new JLabel("성별");
		sex_lab.setFont(new Font("굴림", Font.PLAIN, 18));
		sex_lab.setHorizontalAlignment(SwingConstants.CENTER);
		sex_lab.setPreferredSize(new Dimension(60,30));
		sex_pan.add(sex_lab, BorderLayout.WEST);

		String[] sex_list = {"남성", "여성"};
		sex_combo = new JComboBox<>(sex_list);
		sex_combo.setBackground(new Color(255, 255, 255));
		sex_combo.setFont(new Font("굴림", Font.PLAIN, 18));
		sex_pan.add(sex_combo, BorderLayout.CENTER);

		JPanel phone_pan = new JPanel();
		phone_pan.setBorder(new EmptyBorder(5, 0, 5, 0));
		phone_pan.setBackground(SystemColor.control);
		mid_pan.add(phone_pan);
		phone_pan.setLayout(new BorderLayout(10, 0));

		JLabel phone_lab = new JLabel("전화번호");
		phone_lab.setFont(new Font("굴림", Font.PLAIN, 15));
		phone_lab.setHorizontalAlignment(SwingConstants.CENTER);
		phone_lab.setPreferredSize(new Dimension(60,30));
		phone_pan.add(phone_lab, BorderLayout.WEST);

		phone_txf = new JTextField();
		phone_pan.add(phone_txf, BorderLayout.CENTER);
		phone_txf.setColumns(10);

		JPanel eamil_pan = new JPanel();
		eamil_pan.setBorder(new EmptyBorder(5, 0, 5, 0));
		eamil_pan.setBackground(SystemColor.control);
		mid_pan.add(eamil_pan);
		eamil_pan.setLayout(new BorderLayout(10, 0));

		JLabel email_lab = new JLabel("이메일");
		email_lab.setFont(new Font("굴림", Font.PLAIN, 18));
		email_lab.setHorizontalAlignment(SwingConstants.CENTER);
		email_lab.setPreferredSize(new Dimension(60,30));
		eamil_pan.add(email_lab, BorderLayout.WEST);

		email_txf = new JTextField();
		eamil_pan.add(email_txf, BorderLayout.CENTER);
		email_txf.setColumns(10);

		JPanel img_pan = new JPanel();
		img_pan.setBorder(new EmptyBorder(5, 0, 5, 0));
		img_pan.setBackground(SystemColor.control);
		mid_pan.add(img_pan);
		img_pan.setLayout(new BorderLayout(10, 0));

		JLabel img_lab = new JLabel("이미지");
		img_lab.setFont(new Font("굴림", Font.PLAIN, 18));
		img_lab.setHorizontalAlignment(SwingConstants.CENTER);
		img_lab.setPreferredSize(new Dimension(60,30));
		img_pan.add(img_lab, BorderLayout.WEST);

		image_txf = new JTextField();
		img_pan.add(image_txf, BorderLayout.CENTER);
		image_txf.setColumns(10);

		JButton srch_img_btn = new JButton("찾기");
		srch_img_btn.setBackground(new Color(192, 192, 192));
		srch_img_btn.setFont(new Font("굴림", Font.PLAIN, 18));
		img_pan.add(srch_img_btn, BorderLayout.EAST);
		setVisible(true);
	}
}

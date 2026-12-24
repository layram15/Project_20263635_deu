package ui.user;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.filechooser.FileNameExtensionFilter;

import logic.userManager;
import model.book;
import model.user;

public class userModify_ui extends JFrame{
	
	private JTextField id_txf;
	private JTextField name_txf;
	private JTextField birth_txf;
	private JComboBox<String> sex_combo;
	private JTextField phone_txf;
	private JTextField email_txf;
	private JTextField image_txf;
	
	private userManager um;

	public userModify_ui(user u, userManager p_um) {
		
		um = p_um;
		
		setTitle("회원 수정");
		setResizable(false);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setSize(new Dimension(650, 650));
		setLocationRelativeTo(null);
		
		JPanel base_pan = new JPanel();
		base_pan.setBackground(new Color(255, 255, 255));
		getContentPane().add(base_pan, BorderLayout.CENTER);
		base_pan.setLayout(new BorderLayout(0, 0));
		
		JPanel grid_pan = new JPanel();
		grid_pan.setBorder(new EmptyBorder(10, 20, 10, 20));
		grid_pan.setBackground(new Color(255, 255, 255));
		base_pan.add(grid_pan, BorderLayout.CENTER);
		grid_pan.setLayout(new GridLayout(7, 0, 0, 0));
		
		JPanel id_pan = new JPanel();
		id_pan.setBorder(new EmptyBorder(5, 0, 5, 0));
		id_pan.setBackground(new Color(255, 255, 255));
		grid_pan.add(id_pan);
		id_pan.setLayout(new BorderLayout(10, 0));
		
		JLabel id_lab = new JLabel("회원번호");
		id_lab.setFont(new Font("굴림", Font.PLAIN, 15));
		id_lab.setHorizontalAlignment(SwingConstants.CENTER);
		id_lab.setPreferredSize(new Dimension(60,30));
		id_pan.add(id_lab, BorderLayout.WEST);
		
		id_txf = new JTextField();
		id_txf.setBackground(new Color(192, 192, 192));
		id_pan.add(id_txf, BorderLayout.CENTER);
		id_txf.setColumns(10);
		
		JPanel name_pan = new JPanel();
		name_pan.setBorder(new EmptyBorder(5, 0, 5, 0));
		name_pan.setBackground(new Color(255, 255, 255));
		grid_pan.add(name_pan);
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
		birth_pan.setBackground(new Color(255, 255, 255));
		grid_pan.add(birth_pan);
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
		sex_pan.setBackground(new Color(255, 255, 255));
		grid_pan.add(sex_pan);
		sex_pan.setLayout(new BorderLayout(10, 0));

		JLabel sex_lab = new JLabel("성별");
		sex_lab.setFont(new Font("굴림", Font.PLAIN, 18));
		sex_lab.setHorizontalAlignment(SwingConstants.CENTER);
		sex_lab.setPreferredSize(new Dimension(60,30));
		sex_pan.add(sex_lab, BorderLayout.WEST);

		String[] sex_list = {"남성", "여성"};
		sex_combo = new JComboBox<>(sex_list);
		sex_combo.setFont(new Font("굴림", Font.PLAIN, 18));
		sex_pan.add(sex_combo, BorderLayout.CENTER);
		
		JPanel phone_pan = new JPanel();
		phone_pan.setBorder(new EmptyBorder(5, 0, 5, 0));
		phone_pan.setBackground(new Color(255, 255, 255));
		grid_pan.add(phone_pan);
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
		eamil_pan.setBackground(new Color(255, 255, 255));
		grid_pan.add(eamil_pan);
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
		img_pan.setBackground(new Color(255, 255, 255));
		grid_pan.add(img_pan);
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
		srch_img_btn.setFont(new Font("굴림", Font.PLAIN, 18));
		srch_img_btn.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				searchImage();
			}
		});
		img_pan.add(srch_img_btn, BorderLayout.EAST);
		
		JPanel under_pan = new JPanel();
		under_pan.setBackground(new Color(255, 255, 255));
		under_pan.setBorder(new EmptyBorder(0, 0, 0, 0));
		base_pan.add(under_pan, BorderLayout.SOUTH);
		under_pan.setLayout(new BorderLayout(0, 0));
		
		JPanel btn_pan = new JPanel();
		btn_pan.setBackground(new Color(255, 255, 255));
		btn_pan.setBorder(new EmptyBorder(15, 20, 15, 20));
		under_pan.add(btn_pan, BorderLayout.SOUTH);
		btn_pan.setLayout(new GridLayout(0, 2, 20, 0));
		
		JButton modify_btn = new JButton("수정");
		modify_btn.setBackground(new Color(128, 255, 0));
		modify_btn.setForeground(new Color(0, 0, 0));
		modify_btn.setFont(new Font("굴림", Font.BOLD, 25));
		modify_btn.setPreferredSize(new Dimension(150, 70));
		modify_btn.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				approveModify(u);
			}
		});
		btn_pan.add(modify_btn);
		
		JButton cancel_btn = new JButton("취소");
		cancel_btn.setBackground(new Color(192, 192, 192));
		cancel_btn.setFont(new Font("굴림", Font.BOLD, 25));
		cancel_btn.setPreferredSize(new Dimension(150, 70));
		cancel_btn.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				dispose();
				
			}
		});
		btn_pan.add(cancel_btn);
		setVisible(true);
		setData(u);
	}
	
	private boolean checkValidity()
	{
	    String name = name_txf.getText().trim();
	    String birth = birth_txf.getText().trim();
	    String phone = phone_txf.getText().trim();
	    String email = email_txf.getText().trim();

	    if(name.isBlank() || !name.matches("[가-힣a-zA-Z]+"))
	    {
	        JOptionPane.showMessageDialog(this, "올바른 이름을 입력해주세요.");
	        name_txf.requestFocus();
	        return false;
	    }

	    try
	    {
	    	LocalDate birthDate = LocalDate.parse(birth, DateTimeFormatter.ofPattern("uuuu-MM-dd")
	                .withResolverStyle(ResolverStyle.STRICT));
	        
	        if(birthDate.isAfter(LocalDate.now()))
	        {
	            JOptionPane.showMessageDialog(this, "미래 날짜는 생년월일로 입력할 수 없습니다.");
	            birth_txf.requestFocus();
	            return false;
	        }
	    }
	    catch(DateTimeParseException e)
	    {
	        JOptionPane.showMessageDialog(this, "생년월일을 yyyy-MM-dd 형식으로 입력해주세요.");
	        birth_txf.requestFocus();
	        return false;
	    }

	    if(!phone.matches("01[0-9]-\\d{3,4}-\\d{4}"))
	    {
	        JOptionPane.showMessageDialog(this, "올바른 전화번호(ex. 010-1234-1234)를 입력해주세요.");
	        phone_txf.requestFocus();
	        return false;
	    }

	    if(!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"))
	    {
	        JOptionPane.showMessageDialog(this, "올바른 이메일을 입력해주세요.");
	        email_txf.requestFocus();
	        return false;
	    }

	    return true;
	}
	
	private Object[] getData()
	{
	    Object[] datas = new Object[7];

	    datas[0] = Integer.parseInt(id_txf.getText().trim());
	    datas[1] = name_txf.getText().trim();
	    datas[2] = birth_txf.getText().trim();
	    datas[3] = phone_txf.getText().trim();
	    datas[4] = (String) sex_combo.getSelectedItem();
	    datas[5] = email_txf.getText().trim();
	    datas[6] = image_txf.getText().trim();

	    return datas;
	}
	
	private void searchImage()
	{
		JFileChooser imgChooser = new JFileChooser();
		FileNameExtensionFilter file_filter = new FileNameExtensionFilter("All Images", "jpg", "jpeg",
				"png", "gif");
		imgChooser.setFileFilter(file_filter);
		
		int ret = imgChooser.showOpenDialog(this);
		
	    if(ret == JFileChooser.APPROVE_OPTION)
	    {
	        String filePath = imgChooser.getSelectedFile().getAbsolutePath();
	        image_txf.setText(filePath);
	    }
	}
	
	private String nullIfEmpty(Object data)
	{
	    if(data == null || data.toString().trim().isEmpty())
	        return null;

	    return data.toString().trim();
	}
	
	private void setData(user u)
	{
	    if(u == null)
	    {
	        return;
	    }

	    id_txf.setText(String.valueOf(u.getId()));
	    name_txf.setText(u.getName());

	    birth_txf.setText(
	        u.getBirth() != null ? u.getBirth().toString() : ""
	    );

	    sex_combo.setSelectedItem(u.getSex());

	    phone_txf.setText(u.getPhone());
	    email_txf.setText(u.getEmail());
	    image_txf.setText(u.getImage());

	    id_txf.setEditable(false);
	}
	
	private void approveModify(user u)
	{
	    if(!checkValidity())
	    {
	        return;
	    }
	    

	    Object[] data = getData();
	    
	    if(um.existUser(u.getId(), (String)data[3], (String)data[5]))
	    {
	        JOptionPane.showMessageDialog(this, "이미 사용 중인 전화번호 또는 이메일입니다.");
	        return;
	    }

	    int rst = um.updateUser(data);

	    if(rst > 0)
	    {
	        JOptionPane.showMessageDialog(this, "수정 성공");

	        u.setName((String)data[1]);
	        u.setBirth(LocalDate.parse((String)data[2]));
	        u.setPhone((String)data[3]);
	        u.setSex((String)data[4]);
	        u.setEmail(nullIfEmpty(data[5]));
	        u.setImage(nullIfEmpty(data[6]));

	        dispose();
	    }
	    else if(rst == 0)
	    {
	        JOptionPane.showMessageDialog(this, "변경된 내용이 없습니다.");
	    }
	    else
	    {
	        JOptionPane.showMessageDialog(this, "DB 수정 중 오류가 발생했습니다.");
	    }
	}
	
}

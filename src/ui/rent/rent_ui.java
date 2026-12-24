package ui.rent;

import java.awt.Dimension;

import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import logic.bookManager;
import logic.rentManager;
import logic.userManager;
import model.book;
import model.user;

import java.awt.Color;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.border.LineBorder;
import javax.swing.JButton;
import java.awt.FlowLayout;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.GridBagLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

import javax.swing.JTextField;

public class rent_ui extends JPanel{
	
	private rentManager rm;
	
	private JTextField L_isbn_txf;
	private JTextField L_title_txf;
	private JTextField L_autor_txf;
	private JTextField L_pub_txf;
	
	private JTextField R_id_txf;
	private JTextField R_name_txf;
	private JTextField R_birth_txf;
	private JTextField R_phone_txf;

	public rent_ui(rentManager p_rm) {
		
		rm = p_rm;
		
		setBorder(new EmptyBorder(70, 50, 30, 50));
		setSize(new Dimension(1050, 770));
		setLayout(new BorderLayout(0, 0));
		
		JPanel base_pan = new JPanel();
		add(base_pan, BorderLayout.CENTER);
		base_pan.setLayout(new GridLayout(0, 2, 0, 0));
		
		JPanel left_pan = new JPanel();
		left_pan.setBorder(new EmptyBorder(70, 0, 0, 30));
		base_pan.add(left_pan);
		left_pan.setLayout(new BorderLayout(0, 0));
		
		JPanel sel_book_pan = new JPanel();
		sel_book_pan.setBorder(new LineBorder(new Color(0, 0, 0)));
		sel_book_pan.setBackground(new Color(255, 255, 255));
		left_pan.add(sel_book_pan, BorderLayout.CENTER);
		sel_book_pan.setLayout(new GridLayout(0, 1, 0, 0));
		
		JPanel L_top_pan = new JPanel();
		L_top_pan.setBorder(new EmptyBorder(5, 10, 0, 10));
		L_top_pan.setBackground(new Color(255, 255, 255));
		sel_book_pan.add(L_top_pan);
		GridBagLayout gbl_L_top_pan = new GridBagLayout();
		gbl_L_top_pan.columnWidths = new int[]{0, 0, 0};
		gbl_L_top_pan.rowHeights = new int[] {0, 30, 0, 0, 0, 0, 30, 30, 30};
		gbl_L_top_pan.columnWeights = new double[]{0.0, 1.0, Double.MIN_VALUE};
		gbl_L_top_pan.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
		L_top_pan.setLayout(gbl_L_top_pan);
		
		JLabel L_notice_lab = new JLabel("도서 선택");
		L_notice_lab.setFont(new Font("굴림", Font.PLAIN, 20));
		GridBagConstraints gbc_L_notice_lab = new GridBagConstraints();
		gbc_L_notice_lab.insets = new Insets(20, 0, 5, 5);
		gbc_L_notice_lab.gridx = 0;
		gbc_L_notice_lab.gridy = 0;
		L_top_pan.add(L_notice_lab, gbc_L_notice_lab);
		
		JLabel L_isbn_lab = new JLabel("ISBN");
		L_isbn_lab.setFont(new Font("굴림", Font.PLAIN, 20));
		GridBagConstraints gbc_L_isbn_lab = new GridBagConstraints();
		gbc_L_isbn_lab.insets = new Insets(0, 0, 15, 5);
		gbc_L_isbn_lab.gridx = 0;
		gbc_L_isbn_lab.gridy = 2;
		L_top_pan.add(L_isbn_lab, gbc_L_isbn_lab);
		
		L_isbn_txf = new JTextField();
		L_isbn_txf.setFont(new Font("굴림", Font.PLAIN, 20));
		GridBagConstraints gbc_l_isbn_txf = new GridBagConstraints();
		gbc_l_isbn_txf.insets = new Insets(0, 0, 15, 0);
		gbc_l_isbn_txf.fill = GridBagConstraints.HORIZONTAL;
		gbc_l_isbn_txf.gridx = 1;
		gbc_l_isbn_txf.gridy = 2;
		L_top_pan.add(L_isbn_txf, gbc_l_isbn_txf);
		L_isbn_txf.setColumns(10);
		
		JLabel L_title_lab = new JLabel("제목");
		L_title_lab.setFont(new Font("굴림", Font.PLAIN, 20));
		GridBagConstraints gbc_L_title_lab = new GridBagConstraints();
		gbc_L_title_lab.insets = new Insets(0, 0, 15, 5);
		gbc_L_title_lab.gridx = 0;
		gbc_L_title_lab.gridy = 3;
		L_top_pan.add(L_title_lab, gbc_L_title_lab);
		
		L_title_txf = new JTextField();
		L_title_txf.setFont(new Font("굴림", Font.PLAIN, 20));
		GridBagConstraints gbc_l_title_txf = new GridBagConstraints();
		gbc_l_title_txf.insets = new Insets(0, 0, 15, 0);
		gbc_l_title_txf.fill = GridBagConstraints.HORIZONTAL;
		gbc_l_title_txf.gridx = 1;
		gbc_l_title_txf.gridy = 3;
		L_top_pan.add(L_title_txf, gbc_l_title_txf);
		L_title_txf.setColumns(10);
		
		JLabel L_autor_lab = new JLabel("저자");
		L_autor_lab.setFont(new Font("굴림", Font.PLAIN, 20));
		GridBagConstraints gbc_L_autor_lab = new GridBagConstraints();
		gbc_L_autor_lab.insets = new Insets(0, 0, 15, 5);
		gbc_L_autor_lab.gridx = 0;
		gbc_L_autor_lab.gridy = 4;
		L_top_pan.add(L_autor_lab, gbc_L_autor_lab);
		
		L_autor_txf = new JTextField();
		L_autor_txf.setFont(new Font("굴림", Font.PLAIN, 20));
		GridBagConstraints gbc_l_autor_txf = new GridBagConstraints();
		gbc_l_autor_txf.insets = new Insets(0, 0, 15, 0);
		gbc_l_autor_txf.fill = GridBagConstraints.HORIZONTAL;
		gbc_l_autor_txf.gridx = 1;
		gbc_l_autor_txf.gridy = 4;
		L_top_pan.add(L_autor_txf, gbc_l_autor_txf);
		L_autor_txf.setColumns(10);
		
		JLabel L_pub_lab = new JLabel("출판사");
		L_pub_lab.setFont(new Font("굴림", Font.PLAIN, 20));
		GridBagConstraints gbc_L_pub_lab = new GridBagConstraints();
		gbc_L_pub_lab.insets = new Insets(0, 0, 5, 5);
		gbc_L_pub_lab.gridx = 0;
		gbc_L_pub_lab.gridy = 5;
		L_top_pan.add(L_pub_lab, gbc_L_pub_lab);
		
		L_pub_txf = new JTextField();
		L_pub_txf.setFont(new Font("굴림", Font.PLAIN, 20));
		GridBagConstraints gbc_l_pub_txf = new GridBagConstraints();
		gbc_l_pub_txf.insets = new Insets(0, 0, 5, 0);
		gbc_l_pub_txf.fill = GridBagConstraints.HORIZONTAL;
		gbc_l_pub_txf.gridx = 1;
		gbc_l_pub_txf.gridy = 5;
		L_top_pan.add(L_pub_txf, gbc_l_pub_txf);
		L_pub_txf.setColumns(10);
		
		
		JPanel L_under_pan = new JPanel();
		L_under_pan.setBorder(new EmptyBorder(0, 20, 10, 20));
		L_under_pan.setBackground(new Color(255, 255, 255));
		sel_book_pan.add(L_under_pan);
		L_under_pan.setLayout(new BorderLayout(0, 0));
		
		JPanel L_btn_pan = new JPanel();
		L_btn_pan.setBackground(new Color(255, 255, 255));
		L_under_pan.add(L_btn_pan, BorderLayout.SOUTH);
		L_btn_pan.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		JButton search_book_btn = new JButton("도서 검색");
		search_book_btn.setBackground(new Color(255, 255, 255));
		search_book_btn.setFont(new Font("굴림", Font.BOLD, 20));
		search_book_btn.setPreferredSize(new Dimension(350, 60));
		search_book_btn.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				searchBook();
			}
		});
		L_btn_pan.add(search_book_btn);
		
		JPanel right_pan = new JPanel();
		right_pan.setBorder(new EmptyBorder(70, 30, 0, 0));
		base_pan.add(right_pan);
		right_pan.setLayout(new BorderLayout(0, 0));
		
		JPanel input_user_pan = new JPanel();
		input_user_pan.setBorder(new LineBorder(new Color(0, 0, 0)));
		input_user_pan.setBackground(new Color(255, 255, 255));
		right_pan.add(input_user_pan, BorderLayout.CENTER);
		input_user_pan.setLayout(new GridLayout(2, 1, 0, 0));
		
		JPanel R_top_pan = new JPanel();
		R_top_pan.setBorder(new EmptyBorder(5, 10, 0, 10));
		R_top_pan.setBackground(new Color(255, 255, 255));
		input_user_pan.add(R_top_pan);

		GridBagLayout gbl_R_top_pan = new GridBagLayout();
		gbl_R_top_pan.columnWidths = new int[]{0, 0, 0};
		gbl_R_top_pan.rowHeights = new int[] {0, 30, 0, 0, 0, 0, 30, 30, 30};
		gbl_R_top_pan.columnWeights = new double[]{0.0, 1.0, Double.MIN_VALUE};
		gbl_R_top_pan.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
		R_top_pan.setLayout(gbl_R_top_pan);

		JLabel R_notice_lab = new JLabel("회원 선택");
		R_notice_lab.setFont(new Font("굴림", Font.PLAIN, 20));

		GridBagConstraints gbc_R_notice_lab = new GridBagConstraints();
		gbc_R_notice_lab.insets = new Insets(20, 0, 5, 5);
		gbc_R_notice_lab.gridx = 0;
		gbc_R_notice_lab.gridy = 0;
		R_top_pan.add(R_notice_lab, gbc_R_notice_lab);

		JLabel R_id_lab = new JLabel("회원 ID");
		R_id_lab.setFont(new Font("굴림", Font.PLAIN, 20));

		GridBagConstraints gbc_R_id_lab = new GridBagConstraints();
		gbc_R_id_lab.insets = new Insets(0, 0, 15, 5);
		gbc_R_id_lab.gridx = 0;
		gbc_R_id_lab.gridy = 2;
		R_top_pan.add(R_id_lab, gbc_R_id_lab);

		R_id_txf = new JTextField();
		R_id_txf.setFont(new Font("굴림", Font.PLAIN, 20));

		GridBagConstraints gbc_R_id_txf = new GridBagConstraints();
		gbc_R_id_txf.insets = new Insets(0, 0, 15, 0);
		gbc_R_id_txf.fill = GridBagConstraints.HORIZONTAL;
		gbc_R_id_txf.gridx = 1;
		gbc_R_id_txf.gridy = 2;
		R_top_pan.add(R_id_txf, gbc_R_id_txf);
		R_id_txf.setColumns(10);

		JLabel R_name_lab = new JLabel("이름");
		R_name_lab.setFont(new Font("굴림", Font.PLAIN, 20));

		GridBagConstraints gbc_R_name_lab = new GridBagConstraints();
		gbc_R_name_lab.insets = new Insets(0, 0, 15, 5);
		gbc_R_name_lab.gridx = 0;
		gbc_R_name_lab.gridy = 3;
		R_top_pan.add(R_name_lab, gbc_R_name_lab);

		R_name_txf = new JTextField();
		R_name_txf.setFont(new Font("굴림", Font.PLAIN, 20));

		GridBagConstraints gbc_R_name_txf = new GridBagConstraints();
		gbc_R_name_txf.insets = new Insets(0, 0, 15, 0);
		gbc_R_name_txf.fill = GridBagConstraints.HORIZONTAL;
		gbc_R_name_txf.gridx = 1;
		gbc_R_name_txf.gridy = 3;
		R_top_pan.add(R_name_txf, gbc_R_name_txf);
		R_name_txf.setColumns(10);

		JLabel R_birth_lab = new JLabel("생년월일");
		R_birth_lab.setFont(new Font("굴림", Font.PLAIN, 20));

		GridBagConstraints gbc_R_birth_lab = new GridBagConstraints();
		gbc_R_birth_lab.insets = new Insets(0, 0, 15, 5);
		gbc_R_birth_lab.gridx = 0;
		gbc_R_birth_lab.gridy = 4;
		R_top_pan.add(R_birth_lab, gbc_R_birth_lab);

		R_birth_txf = new JTextField();
		R_birth_txf.setFont(new Font("굴림", Font.PLAIN, 20));

		GridBagConstraints gbc_R_birth_txf = new GridBagConstraints();
		gbc_R_birth_txf.insets = new Insets(0, 0, 15, 0);
		gbc_R_birth_txf.fill = GridBagConstraints.HORIZONTAL;
		gbc_R_birth_txf.gridx = 1;
		gbc_R_birth_txf.gridy = 4;
		R_top_pan.add(R_birth_txf, gbc_R_birth_txf);
		R_birth_txf.setColumns(10);

		JLabel R_phone_lab = new JLabel("전화번호");
		R_phone_lab.setFont(new Font("굴림", Font.PLAIN, 20));

		GridBagConstraints gbc_R_phone_lab = new GridBagConstraints();
		gbc_R_phone_lab.insets = new Insets(0, 0, 5, 5);
		gbc_R_phone_lab.gridx = 0;
		gbc_R_phone_lab.gridy = 5;
		R_top_pan.add(R_phone_lab, gbc_R_phone_lab);

		R_phone_txf = new JTextField();
		R_phone_txf.setFont(new Font("굴림", Font.PLAIN, 20));

		GridBagConstraints gbc_R_phone_txf = new GridBagConstraints();
		gbc_R_phone_txf.insets = new Insets(0, 0, 5, 0);
		gbc_R_phone_txf.fill = GridBagConstraints.HORIZONTAL;
		gbc_R_phone_txf.gridx = 1;
		gbc_R_phone_txf.gridy = 5;
		R_top_pan.add(R_phone_txf, gbc_R_phone_txf);
		R_phone_txf.setColumns(10);
		
		JPanel R_under_pan = new JPanel();
		R_under_pan.setBorder(new EmptyBorder(0, 20, 10, 20));
		R_under_pan.setBackground(new Color(255, 255, 255));
		input_user_pan.add(R_under_pan);
		R_under_pan.setLayout(new BorderLayout(0, 0));
		
		JPanel R_btn_pan = new JPanel();
		R_btn_pan.setBackground(new Color(255, 255, 255));
		R_under_pan.add(R_btn_pan, BorderLayout.SOUTH);
		
		JButton do_rent_btn = new JButton("대여하기");
		do_rent_btn.setBackground(new Color(255, 255, 255));
		do_rent_btn.setFont(new Font("굴림", Font.BOLD, 20));
		do_rent_btn.setPreferredSize(new Dimension(350, 60));
		do_rent_btn.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				doRent();
			}
		});
		R_btn_pan.add(do_rent_btn);
		
	}
	
	private boolean checkBookValidity()
	{
	    if(L_isbn_txf.getText().trim().isEmpty())
	    {
	        JOptionPane.showMessageDialog(this, "도서를 선택해주세요.");
	        return false;
	    }

	    if(L_title_txf.getText().trim().isEmpty())
	    {
	        JOptionPane.showMessageDialog(this, "도서 제목이 비어 있습니다.");
	        return false;
	    }

	    if(L_autor_txf.getText().trim().isEmpty())
	    {
	        JOptionPane.showMessageDialog(this, "저자 정보가 비어 있습니다.");
	        return false;
	    }

	    if(L_pub_txf.getText().trim().isEmpty())
	    {
	        JOptionPane.showMessageDialog(this, "출판사 정보가 비어 있습니다.");
	        return false;
	    }

	    return true;
	}
	
	private Object[] getBookData()
	{

		Object[] datas = new Object[4];
		
		datas[0] = (String) L_isbn_txf.getText().trim();
		datas[1] = (String) L_title_txf.getText().trim();
		datas[2] = (String) L_autor_txf.getText().trim();
		datas[3] = (String) L_pub_txf.getText().trim();
		
		return datas;
	}
	
	private Object[] getUserData()
	{
	    Object[] datas = new Object[4];

	    datas[0] = Integer.parseInt(R_id_txf.getText().trim());
	    datas[1] = R_name_txf.getText().trim();
	    datas[2] = R_birth_txf.getText().trim();
	    datas[3] = R_phone_txf.getText().trim();

	    return datas;
	}
	
	
	private boolean searchBook()
	{
		if(!checkBookValidity())
		{
			return false;
		}
		Object[] data = getBookData();
		

	    if(!rm.getBM().existBook((String) data[0]))
	    {
	        JOptionPane.showMessageDialog(this, "존재하지 않는 도서입니다.");
	        return false;
	    }
		if(rm.getBM().isRent((String) data[0]))
		{
			JOptionPane.showMessageDialog(this, "대여중인 도서는 대여할 수 없습니다.");
			return false;
		}
		if(rm.getBM().existBook((String) data[0]))
		{
			JOptionPane.showMessageDialog(this, "대여 가능한 도서 입니다.");
			
		}
		return true;
	}
	
	private boolean checkUserValidity()
	{
		String id = R_id_txf.getText().trim();
	    String name = R_name_txf.getText().trim();
	    String birth = R_birth_txf.getText().trim();
	    String phone = R_phone_txf.getText().trim();
	    
	    if(id.isBlank())
	    {
	    	JOptionPane.showMessageDialog(this, "회원번호를 입력해주세요.");
	    	R_id_txf.requestFocus();
	    	return false;
	    }

	    if(name.isBlank() || !name.matches("[가-힣a-zA-Z]+"))
	    {
	        JOptionPane.showMessageDialog(this, "올바른 이름을 입력해주세요.");
	        R_name_txf.requestFocus();
	        return false;
	    }
	    
	    if(birth.isBlank())
	    {
	        JOptionPane.showMessageDialog(this, "생년월일을 입력해주세요.");
	        R_birth_txf.requestFocus();
	        return false;
	    }

	    try
	    {
	    	LocalDate birthDate = LocalDate.parse(birth, DateTimeFormatter.ofPattern("uuuu-MM-dd")
	                .withResolverStyle(ResolverStyle.STRICT));
	        
	        if(birthDate.isAfter(LocalDate.now()))
	        {
	            JOptionPane.showMessageDialog(this, "미래 날짜는 생년월일로 입력할 수 없습니다.");
	            R_birth_txf.requestFocus();
	            return false;
	        }
	    }
	    catch(DateTimeParseException e)
	    {
	        JOptionPane.showMessageDialog(this, "생년월일을 yyyy-MM-dd 형식으로 입력해주세요.");
	        R_birth_txf.requestFocus();
	        return false;
	    }

	    if(phone.isBlank() || !phone.matches("01[0-9]-\\d{3,4}-\\d{4}"))
	    {
	        JOptionPane.showMessageDialog(this, "올바른 전화번호(ex. 010-1234-1234)를 입력해주세요.");
	        R_phone_txf.requestFocus();
	        return false;
	    }
	    
	    if(!id.matches("[0-9]+"))
	    {
	        JOptionPane.showMessageDialog(this, "회원번호는 숫자만 입력해주세요.");
	        R_id_txf.requestFocus();
	        return false;
	    }
	    

	    try
	    {
	    	int userId = Integer.parseInt(id);
	    	if(userId <= 0)
	    	{
	    		JOptionPane.showMessageDialog(this, "회원번호는 양수만 입력해주세요.");
	    		return false;
	    	}
	        
	    }
	    catch(NumberFormatException e)
	    {
	        JOptionPane.showMessageDialog(this, "회원번호가 올바른 범위를 벗어났습니다.");
	        R_id_txf.requestFocus();
	        return false;
	    }

	    return true;
	}
	
	private void doRent()
	{
		if(!searchBook())
		{
			
			return;
		}
		
		if(!checkUserValidity())
		{
			return;
		}
		
		Object[] data = getUserData();
		
		if(!rm.getUM().verifyUser((int)data[0],(String)data[1] ,(String)data[3] ))
		{
			JOptionPane.showMessageDialog(this, "존재하지 않는 회원입니다.");
			return;
		}
		
		book b = rm.getBM().getBook(L_isbn_txf.getText().trim());
		int id = Integer.parseInt(R_id_txf.getText().trim());
		user u = rm.getUM().getUser(id);
		
		if(u.isRent())
		{
			JOptionPane.showMessageDialog(this, "대여중인 회원입니다.");
			return;

		}
		
		int conf = JOptionPane.showConfirmDialog(this, "대여 하시겠습니까?", "대여 확인", JOptionPane.YES_NO_OPTION);
		if(conf == JOptionPane.YES_OPTION)
		{

			if(rm.addRent(b, u))
			{
				JOptionPane.showMessageDialog(this, "대여 성공. 반납은 한달 후 입니다");
				return;
			}
			else
			{
				JOptionPane.showMessageDialog(this, "대여 실패");
				return;
			}
		}

	}

}

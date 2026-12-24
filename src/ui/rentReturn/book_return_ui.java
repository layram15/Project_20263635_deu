package ui.rentReturn;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import logic.rentManager;
import model.rent;
import model.user;

import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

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
		
		JButton return_btn = new JButton("반납 확인");
		return_btn.setFont(new Font("굴림", Font.BOLD, 22));
		return_btn.setBackground(new Color(255, 255, 255));
		return_btn.setPreferredSize(new Dimension(350, 80));
		return_btn.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				if(rentReturn())
				{
					JOptionPane.showMessageDialog(null, "반납 성공");
					return;
				}
				
				JOptionPane.showMessageDialog(null, "반납 실패");
			}
		});
		C_under_pan.add(return_btn, BorderLayout.SOUTH);
		
		JPanel empty_pan = new JPanel();
		empty_pan.setBorder(new EmptyBorder(0, 100, 0, 100));
		base_pan.add(empty_pan, BorderLayout.EAST);
		

	}
	
	private boolean checkUserValidity()
	{
		String id = C_id_txf.getText().trim();
	    String name = C_name_txf.getText().trim();
	    String phone = C_phone_txf.getText().trim();
	    
	    if(id.isBlank())
	    {
	    	JOptionPane.showMessageDialog(this, "회원번호를 입력해주세요.");
	    	C_id_txf.requestFocus();
	    	return false;
	    }

	    if(name.isBlank() || !name.matches("[가-힣a-zA-Z]+"))
	    {
	        JOptionPane.showMessageDialog(this, "올바른 이름을 입력해주세요.");
	        C_name_txf.requestFocus();
	        return false;
	    }
	    

	    if(phone.isBlank() || !phone.matches("01[0-9]-\\d{3,4}-\\d{4}"))
	    {
	        JOptionPane.showMessageDialog(this, "올바른 전화번호(ex. 010-1234-1234)를 입력해주세요.");
	        C_phone_txf.requestFocus();
	        return false;
	    }
	    
	    if(!id.matches("[0-9]+"))
	    {
	        JOptionPane.showMessageDialog(this, "회원번호는 숫자만 입력해주세요.");
	        C_id_txf.requestFocus();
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
	        C_id_txf.requestFocus();
	        return false;
	    }

	    return true;
	}
	
	private Object[] getData()
	{
	    Object[] datas = new Object[3];

	    datas[0] = Integer.parseInt(C_id_txf.getText().trim());
	    datas[1] = C_name_txf.getText().trim();
	    datas[2] = C_phone_txf.getText().trim();

	    return datas;
	}
	
	private boolean rentReturn()
	{
		if(!checkUserValidity())
		{
			return false;
		}
		
		Object[] data = getData();
		
		if(!rm.getUM().verifyUser((int) data[0],(String) data[1] ,(String) data[2] ))
		{
	        JOptionPane.showMessageDialog(this, "존재하지 않는 회원 입니다.");
			return false;
		}
		
		user u = rm.getUM().getUser((int)data[0]);
		
		if(!u.isRent())
		{
	        JOptionPane.showMessageDialog(this, "대여중인 회원이 아닙니다.");
			return false;
		}
		
		rent r = u.getRent();
		
		if(r == null)
		{
		    JOptionPane.showMessageDialog(this, "대여 정보를 찾을 수 없습니다.");
		    return false;
		}
		
		int conf = JOptionPane.showConfirmDialog(this, "대여중인 도서를 반납하시겠습니까?", "반납 확인", JOptionPane.YES_NO_OPTION);
		if(conf == JOptionPane.YES_OPTION)
		{
			return rm.rentReturn(r);
		}
		
		return false;
	}

}

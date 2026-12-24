package ui.add;

import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import logic.bookManager;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.border.LineBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.JTextArea;
import javax.swing.border.CompoundBorder;

public class addBook_ui extends JFrame {
	
	private bookManager bm;
	
	private JTextField isbn_txf;
	private JTextField title_txf;
	private JTextField aut_txf;
	private JTextField pub_txf;
	private JTextField prc_txf;
	private JTextField link_txf;
	private JTextField image_txf;
	private JTextArea desc_txa;
	
	public addBook_ui(bookManager p_bm) {
		
		bm = p_bm;
		
		setTitle("도서 등록");
		setResizable(false);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setSize(new Dimension(1000, 650));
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
		add_btn.setPreferredSize(new Dimension(980, 60));
		add_btn.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				addBook();
			}
		});
		under_pan.add(add_btn, BorderLayout.NORTH);
		
		JPanel mid_pan = new JPanel();
		base_pan.add(mid_pan, BorderLayout.CENTER);
		mid_pan.setLayout(new GridLayout(0, 2, 0, 0));
		
		JPanel L_pan = new JPanel();
		L_pan.setBorder(new EmptyBorder(20, 20, 0, 10));
		mid_pan.add(L_pan);
		L_pan.setLayout(new GridLayout(7, 0, 0, 0));
		
		JPanel isbn_pan = new JPanel();
		isbn_pan.setBorder(new EmptyBorder(5, 0, 5, 0));
		isbn_pan.setBackground(SystemColor.control);
		L_pan.add(isbn_pan);
		isbn_pan.setLayout(new BorderLayout(10, 0));

		JLabel isbn_lab = new JLabel("ISBN");
		isbn_lab.setFont(new Font("굴림", Font.PLAIN, 18));
		isbn_lab.setHorizontalAlignment(SwingConstants.CENTER);
		isbn_lab.setPreferredSize(new Dimension(60,30));
		isbn_pan.add(isbn_lab, BorderLayout.WEST);

		isbn_txf = new JTextField();
		isbn_txf.setBackground(new Color(255, 255, 255));
		isbn_pan.add(isbn_txf, BorderLayout.CENTER);
		isbn_txf.setColumns(10);

		JPanel title_pan = new JPanel();
		title_pan.setBorder(new EmptyBorder(5, 0, 5, 0));
		title_pan.setBackground(SystemColor.control);
		L_pan.add(title_pan);
		title_pan.setLayout(new BorderLayout(10, 0));

		JLabel title_lab = new JLabel("제목");
		title_lab.setFont(new Font("굴림", Font.PLAIN, 18));
		title_lab.setHorizontalAlignment(SwingConstants.CENTER);
		title_lab.setPreferredSize(new Dimension(60,30));
		title_pan.add(title_lab, BorderLayout.WEST);

		title_txf = new JTextField();
		title_pan.add(title_txf, BorderLayout.CENTER);
		title_txf.setColumns(10);

		JPanel aut_pan = new JPanel();
		aut_pan.setBorder(new EmptyBorder(5, 0, 5, 0));
		aut_pan.setBackground(SystemColor.control);
		L_pan.add(aut_pan);
		aut_pan.setLayout(new BorderLayout(10, 0));

		aut_txf = new JTextField();
		aut_pan.add(aut_txf, BorderLayout.CENTER);
		aut_txf.setColumns(10);

		JLabel aut_lab = new JLabel("저자");
		aut_lab.setFont(new Font("굴림", Font.PLAIN, 18));
		aut_lab.setHorizontalAlignment(SwingConstants.CENTER);
		aut_lab.setPreferredSize(new Dimension(60,30));
		aut_pan.add(aut_lab, BorderLayout.WEST);

		JPanel pub_pan = new JPanel();
		pub_pan.setBorder(new EmptyBorder(5, 0, 5, 0));
		pub_pan.setBackground(SystemColor.control);
		L_pan.add(pub_pan);
		pub_pan.setLayout(new BorderLayout(10, 0));

		JLabel pub_lab = new JLabel("출판사");
		pub_lab.setFont(new Font("굴림", Font.PLAIN, 18));
		pub_lab.setHorizontalAlignment(SwingConstants.CENTER);
		pub_lab.setPreferredSize(new Dimension(60,30));
		pub_pan.add(pub_lab, BorderLayout.WEST);

		pub_txf = new JTextField();
		pub_pan.add(pub_txf, BorderLayout.CENTER);
		pub_txf.setColumns(10);

		JPanel prc_pan = new JPanel();
		prc_pan.setBorder(new EmptyBorder(5, 0, 5, 0));
		prc_pan.setBackground(SystemColor.control);
		L_pan.add(prc_pan);
		prc_pan.setLayout(new BorderLayout(10, 0));

		JLabel prc_lab = new JLabel("가격");
		prc_lab.setFont(new Font("굴림", Font.PLAIN, 18));
		prc_lab.setHorizontalAlignment(SwingConstants.CENTER);
		prc_lab.setPreferredSize(new Dimension(60,30));
		prc_pan.add(prc_lab, BorderLayout.WEST);

		prc_txf = new JTextField();
		prc_pan.add(prc_txf, BorderLayout.CENTER);
		prc_txf.setColumns(10);

		JPanel link_pan = new JPanel();
		link_pan.setBorder(new EmptyBorder(5, 0, 5, 0));
		link_pan.setBackground(SystemColor.control);
		L_pan.add(link_pan);
		link_pan.setLayout(new BorderLayout(10, 0));

		JLabel link_lab = new JLabel("관련링크");
		link_lab.setFont(new Font("굴림", Font.PLAIN, 14));
		link_lab.setHorizontalAlignment(SwingConstants.CENTER);
		link_lab.setPreferredSize(new Dimension(60,30));
		link_pan.add(link_lab, BorderLayout.WEST);

		link_txf = new JTextField();
		link_pan.add(link_txf, BorderLayout.CENTER);
		link_txf.setColumns(10);

		JPanel img_pan = new JPanel();
		img_pan.setBorder(new EmptyBorder(5, 0, 5, 0));
		img_pan.setBackground(SystemColor.control);
		L_pan.add(img_pan);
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
		srch_img_btn.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				searchImage();
			}
		});
		img_pan.add(srch_img_btn, BorderLayout.EAST);
		
		JPanel R_pan = new JPanel();
		R_pan.setBorder(new EmptyBorder(40, 10, 10, 20));
		mid_pan.add(R_pan);
		R_pan.setLayout(new BorderLayout(0, 0));
		
		JPanel txa_pan = new JPanel();
		txa_pan.setBorder(new LineBorder(new Color(0, 0, 0)));
		R_pan.add(txa_pan, BorderLayout.CENTER);
		txa_pan.setLayout(new BorderLayout(0, 0));
		
		desc_txa = new JTextArea();
		txa_pan.add(desc_txa, BorderLayout.CENTER);
		
		JLabel desc_lab = new JLabel("도서 설명");
		desc_lab.setFont(new Font("굴림", Font.PLAIN, 18));
		R_pan.add(desc_lab, BorderLayout.NORTH);
		
		setVisible(true);
	}
	
	private boolean checkValidity()
	{
	    if(isbn_txf.getText().trim().isEmpty())
	    {
	        JOptionPane.showMessageDialog(this, "ISBN을 입력해주세요.");
	        isbn_txf.requestFocus();
	        return false;
	    }

	    if(title_txf.getText().trim().isEmpty())
	    {
	        JOptionPane.showMessageDialog(this, "도서 제목을 입력해주세요.");
	        title_txf.requestFocus();
	        return false;
	    }

	    if(aut_txf.getText().trim().isEmpty())
	    {
	        JOptionPane.showMessageDialog(this, "저자를 입력해주세요.");
	        aut_txf.requestFocus();
	        return false;
	    }

	    if(pub_txf.getText().trim().isEmpty())
	    {
	        JOptionPane.showMessageDialog(this, "출판사를 입력해주세요.");
	        pub_txf.requestFocus();
	        return false;
	    }
	    
	    try
	    {
	        int price = Integer.parseInt(prc_txf.getText().trim());

	        if(price < 0)
	        {
	            JOptionPane.showMessageDialog(this, "가격은 0 이상이어야 합니다.");
	            prc_txf.requestFocus();
	            return false;
	        }
	    }
	    catch(NumberFormatException e)
	    {
	        JOptionPane.showMessageDialog(this, "가격은 정수로 입력해주세요.");
	        prc_txf.requestFocus();
	        return false;
	    }
	    
	    return true;

	}
	
	private Object[] getData()
	{

		Object[] datas = new Object[8];
		
		datas[0] = (String) isbn_txf.getText().trim();
		datas[1] = (String) title_txf.getText().trim();
		datas[2] = (String) aut_txf.getText().trim();
		datas[3] = (String) pub_txf.getText().trim();
		datas[4] = Integer.parseInt(prc_txf.getText().trim());
		datas[5] = (String) link_txf.getText().trim();
		datas[6] = (String) image_txf.getText().trim();
		datas[7] = (String) desc_txa.getText().trim();
		
		return datas;
	}
	
	private void searchImage()
	{
		JFileChooser imgChooser = new JFileChooser();
		FileNameExtensionFilter file_filter = new FileNameExtensionFilter("All Images", "jpg", "jpeg",
				"png", "gif");
		imgChooser.setFileFilter(file_filter);
		
		int ret = imgChooser.showOpenDialog(null);
		
	    if(ret == JFileChooser.APPROVE_OPTION)
	    {
	        String filePath = imgChooser.getSelectedFile().getAbsolutePath();
	        image_txf.setText(filePath);
	    }
	}
	
	private void addBook()
	{
		if(!checkValidity())
		{
			return;
		}
		
		if(bm.existBook(isbn_txf.getText().trim()))
		{
		    JOptionPane.showMessageDialog(null, "이미 존재하는 도서");
			return;
		}
		
		Object[] datas = getData();
		
		if(bm.addBook(datas))
		{
		    JOptionPane.showMessageDialog(null, "도서 등록 성공");
		    dispose();
		}
		else
		{
		    JOptionPane.showMessageDialog(null, "도서 등록 실패");
		}
	}
	
}

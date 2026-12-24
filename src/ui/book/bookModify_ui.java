package ui.book;

import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.GridBagLayout;
import javax.swing.border.EmptyBorder;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.border.LineBorder;
import javax.swing.filechooser.FileNameExtensionFilter;

import logic.bookManager;
import model.book;

import javax.swing.SwingConstants;
import javax.swing.JButton;
import javax.swing.JFileChooser;

import java.awt.Font;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class bookModify_ui extends JFrame{
	private JTextField isbn_txf;
	private JTextField title_txf;
	private JTextField aut_txf;
	private JTextField pub_txf;
	private JTextField prc_txf;
	private JTextField link_txf;
	private JTextField image_txf;
	private JTextArea desc_txa;
	
	private bookManager bm;
	
	public bookModify_ui(bookManager p_bm, book b) {
		
		bm = p_bm;
		
		setTitle("도서 수정");
		setResizable(false);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setSize(new Dimension(700, 750));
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
		
		JPanel isbn_pan = new JPanel();
		isbn_pan.setBorder(new EmptyBorder(5, 0, 5, 0));
		isbn_pan.setBackground(new Color(255, 255, 255));
		grid_pan.add(isbn_pan);
		isbn_pan.setLayout(new BorderLayout(10, 0));
		
		JLabel isbn_lab = new JLabel("ISBN");
		isbn_lab.setFont(new Font("굴림", Font.PLAIN, 18));
		isbn_lab.setHorizontalAlignment(SwingConstants.CENTER);
		isbn_lab.setPreferredSize(new Dimension(60,30));
		isbn_pan.add(isbn_lab, BorderLayout.WEST);
		
		isbn_txf = new JTextField();
		isbn_txf.setBackground(new Color(192, 192, 192));
		isbn_pan.add(isbn_txf, BorderLayout.CENTER);
		isbn_txf.setColumns(10);
		
		JPanel title_pan = new JPanel();
		title_pan.setBorder(new EmptyBorder(5, 0, 5, 0));
		title_pan.setBackground(new Color(255, 255, 255));
		grid_pan.add(title_pan);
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
		aut_pan.setBackground(new Color(255, 255, 255));
		grid_pan.add(aut_pan);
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
		pub_pan.setBackground(new Color(255, 255, 255));
		grid_pan.add(pub_pan);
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
		prc_pan.setBackground(new Color(255, 255, 255));
		grid_pan.add(prc_pan);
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
		link_pan.setBackground(new Color(255, 255, 255));
		grid_pan.add(link_pan);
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
		
		JPanel gb_pan = new JPanel();
		gb_pan.setBorder(new EmptyBorder(0, 10, 0, 20));
		gb_pan.setBackground(new Color(255, 255, 255));
		under_pan.add(gb_pan, BorderLayout.CENTER);
		GridBagLayout gbl_gb_pan = new GridBagLayout();
		gbl_gb_pan.columnWidths = new int[]{0, 0, 0};
		gbl_gb_pan.rowHeights = new int[] {200, 0};
		gbl_gb_pan.columnWeights = new double[]{0.0, 1.0, Double.MIN_VALUE};
		gbl_gb_pan.rowWeights = new double[]{1.0, Double.MIN_VALUE};
		gb_pan.setLayout(gbl_gb_pan);
		
		JLabel desc_lab = new JLabel("도서 설명");
		desc_lab.setFont(new Font("굴림", Font.BOLD, 15));
		desc_lab.setHorizontalAlignment(SwingConstants.CENTER);
		desc_lab.setBackground(new Color(255, 255, 255));
		desc_lab.setVerticalAlignment(SwingConstants.TOP);
		GridBagConstraints gbc_desc_lab = new GridBagConstraints();
		gbc_desc_lab.anchor = GridBagConstraints.NORTH;
		gbc_desc_lab.insets = new Insets(5, 10, 0, 10);
		gbc_desc_lab.gridx = 0;
		gbc_desc_lab.gridy = 0;
		gb_pan.add(desc_lab, gbc_desc_lab);
		
		JPanel desc_pan = new JPanel();
		desc_pan.setBorder(new LineBorder(new Color(0, 0, 0)));
		GridBagConstraints gbc_desc_pan = new GridBagConstraints();
		gbc_desc_pan.fill = GridBagConstraints.BOTH;
		gbc_desc_pan.gridx = 1;
		gbc_desc_pan.gridy = 0;
		gb_pan.add(desc_pan, gbc_desc_pan);
		desc_pan.setLayout(new BorderLayout(0, 0));
		
		desc_txa = new JTextArea();
		desc_pan.add(desc_txa, BorderLayout.CENTER);
		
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
				
				approveModify(b);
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
		setData(b);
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
	
	private void setData(book b)
	{
	    isbn_txf.setText(b.getIsbn());
	    title_txf.setText(b.getTitle());
	    aut_txf.setText(b.getAuthor());
	    pub_txf.setText(b.getPub());
	    prc_txf.setText(String.valueOf(b.getPrice()));
	    link_txf.setText(b.getLink());
	    image_txf.setText(b.getImage());
	    desc_txa.setText(b.getDesc());

	    isbn_txf.setEditable(false);
	}
	
	private String nullIfEmpty(Object data)
	{
	    if(data == null || data.toString().trim().isEmpty())
	        return null;

	    return data.toString().trim();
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
	
	private void approveModify(book BOOK)
	{
		if(checkValidity())
		{
			Object[] data = getData();
			int rst = bm.updateBook(data);
			if(rst > 0)
			{
			    JOptionPane.showMessageDialog(this, "수정 성공");
		        BOOK.setTitle((String)data[1]);
		        BOOK.setAuthor((String)data[2]);
		        BOOK.setPub((String)data[3]);
		        BOOK.setPrice((int)data[4]);
		        BOOK.setLink(nullIfEmpty((String)data[5]));
		        BOOK.setImage(nullIfEmpty((String)data[6]));
		        BOOK.setDesc(nullIfEmpty((String)data[7]));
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
		else
		{
			return;
		}
		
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

}

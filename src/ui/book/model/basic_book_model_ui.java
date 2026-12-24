package ui.book.model;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JPanel;

import model.book;
import ui.book.bookDetail_ui;
import ui.book.bookModify_ui;

import java.awt.GridBagLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import java.awt.GridLayout;
import javax.swing.SwingConstants;

import logic.bookManager;

public class basic_book_model_ui extends JPanel {

    private book BOOK;
    private JButton stat_btn;
    private bookModify_ui mod;

    public basic_book_model_ui(book p_BOOK, bookManager bm) {

        BOOK = p_BOOK;

        setPreferredSize(new Dimension(950, 60));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        setLayout(new GridLayout(1, 7, 0, 0));

        JLabel isbn_lab = new JLabel(BOOK.getIsbn());
        isbn_lab.setHorizontalAlignment(SwingConstants.CENTER);
        add(isbn_lab);

        JLabel title_lab = new JLabel(BOOK.getTitle());
        title_lab.setHorizontalAlignment(SwingConstants.CENTER);
        add(title_lab);

        JLabel aut_lab = new JLabel(BOOK.getAuthor());
        aut_lab.setHorizontalAlignment(SwingConstants.CENTER);
        add(aut_lab);

        JPanel stat_panel = new JPanel(new GridBagLayout());

        stat_btn = new JButton("대여가능");
        stat_btn.setPreferredSize(new Dimension(90, 50));

        stat_panel.add(stat_btn);
        add(stat_panel);

        JPanel det_panel = new JPanel(new GridBagLayout());

        JButton det_btn = new JButton("상세");
        det_btn.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				detail();
			}
		});
        det_btn.setPreferredSize(new Dimension(70, 50));

        det_panel.add(det_btn);
        add(det_panel);

        JPanel mod_panel = new JPanel(new GridBagLayout());

        JButton mod_btn = new JButton("수정");
        mod_btn.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				Modify(bm);
				
			}
		});
        mod_btn.setPreferredSize(new Dimension(70, 50));

        mod_panel.add(mod_btn);
        add(mod_panel);

        JPanel del_panel = new JPanel(new GridBagLayout());

        JButton del_btn = new JButton("삭제");
        del_btn.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				delete(bm);
			}
		});
        del_btn.setPreferredSize(new Dimension(70, 50));

        del_panel.add(del_btn);
        add(del_panel);
        setStatColor();
    }
    
    private void setStatColor()
    {
    	System.out.println("UI 생성 시: " + BOOK.isRent());
    		
	    if(BOOK.isRent())
	    {
	        stat_btn.setText("대여중");
	        stat_btn.setBackground(Color.RED);
	    }
	    else
	    {
	        stat_btn.setText("대여가능");
	        stat_btn.setBackground(Color.GREEN);
	    }
    }
    
    private void detail()
    {
    	bookDetail_ui dt_frm = new bookDetail_ui(BOOK);
    }
    
    private void Modify(bookManager bm)
    {
    	if(BOOK.isRent())
    	{
		    JOptionPane.showMessageDialog(null, "대여중인 도서는 수정할 수 없습니다");
    		return;
    	}
    	if(mod == null || !mod.isDisplayable())
    	{
    		mod = new bookModify_ui(bm, BOOK);
    	}
    	
    	mod.toFront();
    }
    
    private void delete(bookManager bm)
    {
    	if(BOOK.isRent())
    	{
		    JOptionPane.showMessageDialog(null, "대여중인 도서는 삭제할 수 없습니다");
    		return;
    	}
    	int cfm = JOptionPane.showConfirmDialog(this, "정말" + BOOK.getIsbn() + " " + BOOK.getTitle() + "해당 도서를 삭제하시겠습니까?", "도서 삭제 확인", JOptionPane.YES_NO_OPTION);
    	if(cfm == JOptionPane.YES_OPTION)
    	{
    		if(bm.Disable(BOOK))
    		{
    		    JOptionPane.showMessageDialog(null, "삭제되었습니다");

    		}
    		else
    		{
    		    JOptionPane.showMessageDialog(null, "삭제에 실패했습니다");

			}
    	}
    	
    	
    }
    
}
package ui.book;

import java.awt.Dimension;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.border.EmptyBorder;

import pub_ui.search_pane;
import ui.book.model.basic_book_model_ui;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import logic.bookManager;
import model.book;

import java.awt.Insets;
import javax.swing.JScrollBar;
import java.awt.ScrollPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JScrollPane;
import javax.swing.border.LineBorder;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;
import javax.swing.SwingWorker;

public class book_ui extends JPanel {
	
	private bookManager bm;
	
	private JPanel list_pan;
	
	public book_ui(bookManager p_bm) {
		
		bm = p_bm;
		setBorder(new EmptyBorder(30, 50, 70, 50));
		setSize(new Dimension(1050, 770));
		setLayout(new BorderLayout(0, 0));
		
		JPanel view_pane = new JPanel();
		view_pane.setBorder(new LineBorder(new Color(0, 0, 0)));
		view_pane.setBackground(new Color(255, 255, 255));
		add(view_pane, BorderLayout.CENTER);
		view_pane.setLayout(new BorderLayout(0, 0));
		
		list_pan = new JPanel();
		list_pan.setBackground(new Color(255, 255, 255));
		list_pan.setLayout(new BoxLayout(list_pan, BoxLayout.Y_AXIS));
		
		JScrollPane scrollPane = new JScrollPane(list_pan);
		scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		view_pane.add(scrollPane, BorderLayout.CENTER);
		
		
		JPanel north_pane = new JPanel();
		north_pane.setPreferredSize(new Dimension(950, 200));
		add(north_pane, BorderLayout.NORTH);
		north_pane.setLayout(new GridLayout(2,1));
		
		
		search_pane search = new search_pane(new String[] {"제목", "저자", "출판사"});
		search.getSearchButton().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				String category = search.getSelectedCategory();
				String word = search.getKeyword();
				
				startSearch(category, word);

			}
		});
		north_pane.add(search);
		
		JPanel info_pan = new JPanel();
		info_pan.setBorder(new EmptyBorder(20, 0, 20, 0));
		north_pane.add(info_pan);
		info_pan.setLayout(new BorderLayout(0, 0));
		
		JPanel label_area_pan = new JPanel();
		label_area_pan.setBorder(new LineBorder(new Color(0, 0, 0)));
		label_area_pan.setBackground(new Color(255, 255, 255));
		info_pan.add(label_area_pan, BorderLayout.CENTER);
		label_area_pan.setLayout(new GridLayout(0, 7, 0, 0));
		
		JLabel lab_isbn = new JLabel("ISBN");
		lab_isbn.setHorizontalAlignment(SwingConstants.CENTER);
		lab_isbn.setFont(new Font("굴림", Font.BOLD, 20));
		label_area_pan.add(lab_isbn);
		
		JLabel lab_tit = new JLabel("제목");
		lab_tit.setHorizontalAlignment(SwingConstants.CENTER);
		lab_tit.setFont(new Font("굴림", Font.BOLD, 20));
		label_area_pan.add(lab_tit);
		
		JLabel lab_aut = new JLabel("저자");
		lab_aut.setHorizontalAlignment(SwingConstants.CENTER);
		lab_aut.setFont(new Font("굴림", Font.BOLD, 20));
		label_area_pan.add(lab_aut);
		
		JLabel lab_stat = new JLabel("상태");
		lab_stat.setHorizontalAlignment(SwingConstants.CENTER);
		lab_stat.setFont(new Font("굴림", Font.BOLD, 20));
		label_area_pan.add(lab_stat);
		
		JLabel lab_info = new JLabel("상세");
		lab_info.setHorizontalAlignment(SwingConstants.CENTER);
		lab_info.setFont(new Font("굴림", Font.BOLD, 20));
		label_area_pan.add(lab_info);
		
		JLabel lab_updt = new JLabel("수정");
		lab_updt.setHorizontalAlignment(SwingConstants.CENTER);
		lab_updt.setFont(new Font("굴림", Font.BOLD, 20));
		label_area_pan.add(lab_updt);
		
		JLabel lab_del = new JLabel("삭제");
		lab_del.setHorizontalAlignment(SwingConstants.CENTER);
		lab_del.setFont(new Font("굴림", Font.BOLD, 20));
		label_area_pan.add(lab_del);
		
		setVisible(true);
	}
	
	private void startSearch(String category, String word)
	{
	    SwingWorker<List<book>, Void> worker =
	        new SwingWorker<List<book>, Void>() {

	        @Override
	        protected List<book> doInBackground() throws Exception {

	            return bm.searchBook(category, word);
	        }

	        @Override
	        protected void done() {
	        	
	            try {
	            	
	                List<book> src_result = get();
	                
	                if(src_result == null)
	                {
	                    JOptionPane.showMessageDialog(
	                            list_pan,
	                            "검색어를 다시 확인해 주세요.",
	                            "검색불가",
	                            JOptionPane.WARNING_MESSAGE
	                        );

	                        return;
	                }

	                list_pan.removeAll();

	                for(book b : src_result) {

	                    basic_book_model_ui model_ui =
	                        new basic_book_model_ui(b, bm);

	                    list_pan.add(model_ui);

	                    list_pan.add(Box.createVerticalStrut(8));
	                }
	                list_pan.revalidate();
	                list_pan.repaint();
	            }
	            catch(Exception e) {
	                e.printStackTrace();
	            }
	        }
	    };
	    
	    worker.execute();
	}

}

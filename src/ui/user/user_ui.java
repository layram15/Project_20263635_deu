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
import java.util.List;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.border.EmptyBorder;

import logic.userManager;
import model.book;
import model.user;
import pub_ui.search_pane;
import ui.book.model.basic_book_model_ui;
import ui.user.model.basic_user_model_ui;

import javax.swing.border.LineBorder;
import javax.swing.SwingConstants;
import javax.swing.SwingWorker;

public class user_ui extends JPanel {
	
	private userManager um;
	
	private JPanel list_pan;
	
	public user_ui(userManager p_um) {
		
		um = p_um;
		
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
		view_pane.add(scrollPane);
		
		JPanel north_pane = new JPanel();
		north_pane.setPreferredSize(new Dimension(950, 200));
		add(north_pane, BorderLayout.NORTH);
		north_pane.setLayout(new GridLayout(2,1));
		
		
		search_pane search = new search_pane(new String[] {"이름", "전화번호", "회원번호"});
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
		
		JLabel lab_id = new JLabel("회원번호");
		lab_id.setHorizontalAlignment(SwingConstants.CENTER);
		lab_id.setFont(new Font("굴림", Font.BOLD, 20));
		label_area_pan.add(lab_id);
		
		JLabel lab_name = new JLabel("이름");
		lab_name.setHorizontalAlignment(SwingConstants.CENTER);
		lab_name.setFont(new Font("굴림", Font.BOLD, 20));
		label_area_pan.add(lab_name);
		
		JLabel lab_phone = new JLabel("전화번호");
		lab_phone.setHorizontalAlignment(SwingConstants.CENTER);
		lab_phone.setFont(new Font("굴림", Font.BOLD, 20));
		label_area_pan.add(lab_phone);
		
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
	    SwingWorker<List<user>, Void> worker =
	        new SwingWorker<List<user>, Void>() {

	        @Override
	        protected List<user> doInBackground() throws Exception {

	            return um.searchUser(category, word);
	        }

	        @Override
	        protected void done() {
	        	
	            try {
	            	
	                List<user> src_result = get();
	                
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
	                
	                for(user u : src_result) {

	                    basic_user_model_ui model_ui =
	                        new basic_user_model_ui(u, um);
	                    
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

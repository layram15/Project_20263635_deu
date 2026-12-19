package pub_ui;

import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import java.awt.BorderLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.Font;

public class search_pane extends JPanel {
	
	private JComboBox<String> category_combo;
	private JTextField search_txf;
	private JButton search_btn;
	
	public search_pane(String[] category) {
		setBorder(new EmptyBorder(20, 0, 20, 0));
		// TODO Auto-generated constructor stub
		
		setPreferredSize(new Dimension(950, 100));
		setLayout(new BorderLayout(0, 0));
		category_combo = new JComboBox<String>(category);
		category_combo.setFont(new Font("굴림", Font.PLAIN, 20));
		category_combo.setPreferredSize(new Dimension(180, 50));
		category_combo.setBackground(new Color(255, 255, 255));
		
		search_txf = new JTextField();
		add(search_txf,BorderLayout.CENTER);
		search_txf.setColumns(10);
		search_txf.setPreferredSize(new Dimension(300, 50));
		
		search_btn = new JButton("검색");
		search_btn.setFont(new Font("굴림", Font.PLAIN, 20));
		search_btn.setBackground(new Color(255, 255, 255));
		search_btn.setPreferredSize(new Dimension(100, 50));
		add(search_btn, BorderLayout.EAST);
		
		JPanel box_pan = new JPanel();
		box_pan.setBorder(new EmptyBorder(0, 0, 0, 30));
		
		add(box_pan, BorderLayout.WEST);
		
		box_pan.add(category_combo);
	}
	
	public String getSelectedCategory() {
	    return (String) category_combo.getSelectedItem();
	}
	
	public String getKeyword()
	{
		return search_txf.getText().trim();
	}
	
	public JButton getSearchButton()
	{
		return search_btn;
	}
	
	public void clearTextField()
	{
		search_txf.setText("");
	}
	
	
}

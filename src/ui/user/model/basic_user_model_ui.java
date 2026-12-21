package ui.user.model;

import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import model.user;

public class basic_user_model_ui extends JPanel {
	
	private user USER;

	public basic_user_model_ui(user p_user) {
		
		USER = p_user;
		
		setPreferredSize(new Dimension(950, 60));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        setLayout(new GridLayout(1, 7, 0, 0));

        JLabel id_lab = new JLabel("New label");
        id_lab.setHorizontalAlignment(SwingConstants.CENTER);
        add(id_lab);

        JLabel name_lab = new JLabel("New label");
        name_lab.setHorizontalAlignment(SwingConstants.CENTER);
        add(name_lab);

        JLabel phone_lab = new JLabel("New label");
        phone_lab.setHorizontalAlignment(SwingConstants.CENTER);
        add(phone_lab);

        JPanel stat_panel = new JPanel(new GridBagLayout());

        JButton stat_btn = new JButton("대여가능");
        stat_btn.setPreferredSize(new Dimension(90, 50));

        stat_panel.add(stat_btn);
        add(stat_panel);

        JPanel det_panel = new JPanel(new GridBagLayout());

        JButton det_btn = new JButton("상세");
        det_btn.setPreferredSize(new Dimension(70, 50));

        det_panel.add(det_btn);
        add(det_panel);

        JPanel mod_panel = new JPanel(new GridBagLayout());

        JButton mod_btn = new JButton("수정");
        mod_btn.setPreferredSize(new Dimension(70, 50));

        mod_panel.add(mod_btn);
        add(mod_panel);

        JPanel del_panel = new JPanel(new GridBagLayout());

        JButton del_btn = new JButton("삭제");
        del_btn.setPreferredSize(new Dimension(70, 50));

        del_panel.add(del_btn);
        add(del_panel);
	}

}

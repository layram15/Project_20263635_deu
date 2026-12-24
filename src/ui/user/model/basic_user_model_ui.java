
package ui.user.model;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import logic.userManager;
import model.rent;
import model.user;
import ui.user.userDetail_ui;
import ui.user.userModify_ui;
import java.awt.Font;

public class basic_user_model_ui extends JPanel {

    private user USER;
    private userManager um;
    private userModify_ui mod;
    private JButton stat_btn;

    public basic_user_model_ui(user p_user, userManager p_um) {

        USER = p_user;
        um = p_um;

        setPreferredSize(new Dimension(950, 60));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        setLayout(new GridLayout(1, 7, 0, 0));

        JLabel id_lab = new JLabel(String.valueOf(USER.getId()));
        id_lab.setHorizontalAlignment(SwingConstants.CENTER);
        add(id_lab);

        JLabel name_lab = new JLabel(USER.getName());
        name_lab.setFont(new Font("굴림", Font.PLAIN, 12));
        name_lab.setHorizontalAlignment(SwingConstants.CENTER);
        add(name_lab);

        JLabel phone_lab = new JLabel(USER.getPhone());
        phone_lab.setFont(new Font("굴림", Font.PLAIN, 12));
        phone_lab.setHorizontalAlignment(SwingConstants.CENTER);
        add(phone_lab);

        JPanel stat_panel = new JPanel(new GridBagLayout());

        stat_btn = new JButton("대여중");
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
                Modify();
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
                delete();
            }
        });

        del_btn.setPreferredSize(new Dimension(70, 50));

        del_panel.add(del_btn);
        add(del_panel);
        
        setStatColor();
    }
    
    private void setStatColor()
    {
    		
	    if(USER.isRent())
	    {
	    	rent r = USER.getRent();
	    	if(r.isOverDue())
	    	{
		        stat_btn.setText("연체");
		        stat_btn.setBackground(Color.RED);
		        return;
	    	}
	        stat_btn.setText("대여중");
	        stat_btn.setBackground(Color.BLUE);
	    }
	    else
	    {
	        stat_btn.setText("대여가능");
	        stat_btn.setBackground(Color.GREEN);
	    }
    }

    private void detail() {
        userDetail_ui dt_frm = new userDetail_ui(USER);
    }

    private void Modify() {
    	
    	if(USER.isRent())
    	{
		    JOptionPane.showMessageDialog(null, "대여중인 회원은 수정할 수 없습니다");
    		return;
    	}

        if (mod == null || !mod.isDisplayable()) {
            mod = new userModify_ui(USER, um);
        }

        mod.toFront();
    }

    private void delete() {
    	
    	if(USER.isRent())
    	{
		    JOptionPane.showMessageDialog(null, "대여중인 회원은 탈퇴 할 수 없습니다");
    		return;
    	}

        int cfm = JOptionPane.showConfirmDialog(
                this,
                "정말 " + USER.getName() + " 회원을 탈퇴시키겠습니까?",
                "회원 탈퇴 확인",
                JOptionPane.YES_NO_OPTION
        );

        if (cfm == JOptionPane.YES_OPTION) {

            if (um.outUser(USER)) {
                JOptionPane.showMessageDialog(this, "회원님이 탈퇴되었습니다");
            } else {
                JOptionPane.showMessageDialog(this, "회원 탈퇴에 실패했습니다");
            }
        }
    }
}

package ui.book.model;

import java.awt.Dimension;

import javax.swing.JPanel;

import model.book;
import java.awt.GridBagLayout;
import javax.swing.JLabel;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JButton;
import java.awt.GridLayout;
import javax.swing.SwingConstants;

public class basic_book_model_ui extends JPanel {

    private book BOOK;

    public basic_book_model_ui(book p_BOOK) {

        BOOK = p_BOOK;

        setPreferredSize(new Dimension(950, 60));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        setLayout(new GridLayout(1, 7, 0, 0));

        JLabel isbn_lab = new JLabel("New label");
        isbn_lab.setHorizontalAlignment(SwingConstants.CENTER);
        add(isbn_lab);

        JLabel title_lab = new JLabel("New label");
        title_lab.setHorizontalAlignment(SwingConstants.CENTER);
        add(title_lab);

        JLabel aut_lab = new JLabel("New label");
        aut_lab.setHorizontalAlignment(SwingConstants.CENTER);
        add(aut_lab);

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

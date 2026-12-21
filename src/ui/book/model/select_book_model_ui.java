package ui.book.model;

import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import model.book;

public class select_book_model_ui extends JPanel {
	private book BOOK;

	public select_book_model_ui(book p_BOOK) {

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

        JPanel slt_panel = new JPanel(new GridBagLayout());

        JButton slt_btn = new JButton("선택");
        slt_btn.setPreferredSize(new Dimension(70, 50));

        slt_panel.add(slt_btn);
        add(slt_panel);
    }
}

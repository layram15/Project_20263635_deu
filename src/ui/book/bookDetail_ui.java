
package ui.book;

import java.awt.Dimension;
import java.awt.Color;
import java.awt.BorderLayout;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.GridLayout;
import java.awt.Font;
import java.awt.Image;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JTextArea;
import javax.swing.ImageIcon;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import model.book;

public class bookDetail_ui extends JFrame {

    private JTextField title_txf;
    private JTextField isbn_txf;
    private JTextField aut_txf;
    private JTextField pub_txf;
    private JTextField prc_txf;

    private JTextField link_txf;
    private JTextField isRent_txf;

    private JLabel T_L_img_lab;
    private JTextArea desc_txa;

    public bookDetail_ui(book b) {

        getContentPane().setBackground(new Color(255, 255, 255));

        JPanel base_pan = new JPanel();
        base_pan.setBackground(new Color(255, 255, 255));
        getContentPane().add(base_pan, BorderLayout.CENTER);
        base_pan.setLayout(new GridLayout(2, 1, 0, 0));

        JPanel top_pan = new JPanel();
        top_pan.setBackground(new Color(255, 255, 255));
        base_pan.add(top_pan);
        top_pan.setLayout(new GridLayout(0, 2, 0, 0));

        JPanel T_L_img_pan = new JPanel();
        T_L_img_pan.setBorder(new EmptyBorder(20, 20, 20, 20));
        T_L_img_pan.setBackground(new Color(255, 255, 255));
        top_pan.add(T_L_img_pan);
        T_L_img_pan.setLayout(new BorderLayout(0, 0));

        JPanel img_pan = new JPanel();
        img_pan.setBorder(new LineBorder(new Color(0, 0, 0)));
        T_L_img_pan.add(img_pan, BorderLayout.CENTER);
        img_pan.setLayout(new BorderLayout(0, 0));

        T_L_img_lab = new JLabel("이미지 없음");
        T_L_img_lab.setHorizontalAlignment(SwingConstants.CENTER);
        img_pan.add(T_L_img_lab, BorderLayout.CENTER);

        JPanel T_R_info_pan = new JPanel();
        T_R_info_pan.setBorder(new EmptyBorder(20, 0, 20, 20));
        T_R_info_pan.setBackground(new Color(255, 255, 255));
        top_pan.add(T_R_info_pan);
        T_R_info_pan.setLayout(new GridLayout(5, 0, 0, 5));

        isbn_txf = new JTextField();
        isbn_txf.setEditable(false);
        isbn_txf.setFont(new Font("굴림", Font.PLAIN, 18));
        T_R_info_pan.add(isbn_txf);

        title_txf = new JTextField();
        title_txf.setEditable(false);
        title_txf.setFont(new Font("굴림", Font.PLAIN, 18));
        T_R_info_pan.add(title_txf);

        aut_txf = new JTextField();
        aut_txf.setEditable(false);
        aut_txf.setFont(new Font("굴림", Font.PLAIN, 18));
        T_R_info_pan.add(aut_txf);

        pub_txf = new JTextField();
        pub_txf.setEditable(false);
        pub_txf.setFont(new Font("굴림", Font.PLAIN, 18));
        T_R_info_pan.add(pub_txf);

        prc_txf = new JTextField();
        prc_txf.setEditable(false);
        prc_txf.setFont(new Font("굴림", Font.PLAIN, 18));
        T_R_info_pan.add(prc_txf);

        JPanel under_pan = new JPanel();
        under_pan.setBorder(new EmptyBorder(0, 20, 30, 20));
        under_pan.setBackground(new Color(255, 255, 255));
        base_pan.add(under_pan);
        under_pan.setLayout(new BorderLayout(0, 0));

        JPanel U_mid_pan = new JPanel();
        U_mid_pan.setBackground(new Color(255, 255, 255));
        U_mid_pan.setBorder(new EmptyBorder(0, 0, 10, 0));
        under_pan.add(U_mid_pan, BorderLayout.NORTH);

        GridBagLayout gbl_U_mid_pan = new GridBagLayout();
        gbl_U_mid_pan.columnWidths = new int[] {0, 0};
        gbl_U_mid_pan.rowHeights = new int[] {0, 0};
        gbl_U_mid_pan.columnWeights = new double[]{1.0, 1.0};
        gbl_U_mid_pan.rowWeights = new double[]{0.0, Double.MIN_VALUE};
        U_mid_pan.setLayout(gbl_U_mid_pan);

        isRent_txf = new JTextField();
        isRent_txf.setEditable(false);
        isRent_txf.setHorizontalAlignment(SwingConstants.CENTER);
        isRent_txf.setFont(new Font("굴림", Font.PLAIN, 20));

        GridBagConstraints gbc_isRent_txf = new GridBagConstraints();
        gbc_isRent_txf.anchor = GridBagConstraints.WEST;
        gbc_isRent_txf.gridx = 0;
        gbc_isRent_txf.gridy = 0;
        U_mid_pan.add(isRent_txf, gbc_isRent_txf);

        link_txf = new JTextField();
        link_txf.setEditable(false);
        link_txf.setHorizontalAlignment(SwingConstants.CENTER);
        link_txf.setFont(new Font("굴림", Font.PLAIN, 20));

        GridBagConstraints gbc_link_txf = new GridBagConstraints();
        gbc_link_txf.fill = GridBagConstraints.HORIZONTAL;
        gbc_link_txf.weightx = 7.0;
        gbc_link_txf.gridx = 1;
        gbc_link_txf.gridy = 0;
        U_mid_pan.add(link_txf, gbc_link_txf);

        JPanel U_center_pan = new JPanel();
        U_center_pan.setBackground(new Color(255, 255, 255));
        U_center_pan.setBorder(new LineBorder(new Color(0, 0, 0)));
        under_pan.add(U_center_pan, BorderLayout.CENTER);
        U_center_pan.setLayout(new BorderLayout(0, 0));

        desc_txa = new JTextArea();
        desc_txa.setEditable(false);
        desc_txa.setFont(new Font("굴림", Font.PLAIN, 18));
        desc_txa.setLineWrap(true);
        desc_txa.setWrapStyleWord(true);

        JScrollPane desc_scroll = new JScrollPane(desc_txa);
        U_center_pan.add(desc_scroll, BorderLayout.CENTER);

        setTitle("도서 상세");
        setResizable(false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(new Dimension(600, 650));
        setLocationRelativeTo(null);

        setVisible(true);
        setData(b);
    }

    private void setData(book b) {

        if (b == null) {
            return;
        }

        isbn_txf.setText(b.getIsbn());
        title_txf.setText(b.getTitle());
        aut_txf.setText(b.getAuthor());
        pub_txf.setText(b.getPub());
        prc_txf.setText(String.valueOf(b.getPrice()));

        isRent_txf.setText(b.isRent() ? "대여중" : "대여가능");
        link_txf.setText(b.getLink());

        desc_txa.setText(b.getDesc());

        String imagePath = b.getImage();

        if (imagePath != null && !imagePath.isBlank()) {

            ImageIcon icon = new ImageIcon(imagePath);

            if (icon.getIconWidth() > 0) {

                int width = T_L_img_lab.getWidth();
                int height = T_L_img_lab.getHeight();

                Image image = icon.getImage().getScaledInstance(
                    width,
                    height,
                    Image.SCALE_SMOOTH
                );

                T_L_img_lab.setIcon(new ImageIcon(image));
                T_L_img_lab.setText("");

            } else {
                T_L_img_lab.setIcon(null);
                T_L_img_lab.setText("이미지를 불러올 수 없습니다.");
            }

        } else {
            T_L_img_lab.setIcon(null);
            T_L_img_lab.setText("이미지 없음");
        }
    }
}

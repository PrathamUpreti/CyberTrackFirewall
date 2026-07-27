/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author prathamupreti1
 */
package util;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class DashboardCard extends JPanel {

    private JLabel valueLabel;
    private JLabel titleLabel;

    public DashboardCard(String title, String value, Color color) {

        setPreferredSize(new Dimension(220,130));
        setBackground(new Color(30,30,30));
        setBorder(new LineBorder(color,2));
        setLayout(new BorderLayout());

        valueLabel = new JLabel(value,SwingConstants.CENTER);
        valueLabel.setFont(new Font("Arial",Font.BOLD,42));
        valueLabel.setForeground(color);

        titleLabel = new JLabel(title,SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial",Font.BOLD,18));
        titleLabel.setForeground(Color.WHITE);

        add(valueLabel,BorderLayout.CENTER);
        add(titleLabel,BorderLayout.SOUTH);
    }

    public void setValue(String value){
        valueLabel.setText(value);
    }

}
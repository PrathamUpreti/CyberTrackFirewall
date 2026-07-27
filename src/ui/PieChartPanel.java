/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author prathamupreti1
 */

package ui;

import util.Statistics;

import javax.swing.*;
import java.awt.*;

public class PieChartPanel extends JPanel {

    public PieChartPanel() {

        setPreferredSize(new Dimension(350,350));
        setBackground(new Color(35,35,35));

        Timer timer = new Timer(500, e -> repaint());
        timer.start();

    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        int total = Statistics.total;

        if(total == 0){

            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Arial",Font.BOLD,22));
            g2.drawString("No Data Available",70,180);
            return;

        }

        int start = 0;

        int allowedAngle =
                (int)(Statistics.allowed * 360.0 / total);

        int deniedAngle =
                (int)(Statistics.denied * 360.0 / total);

        int quarantineAngle =
                360 - allowedAngle - deniedAngle;

        g2.setColor(Color.GREEN);
        g2.fillArc(50,30,250,250,start,allowedAngle);

        start += allowedAngle;

        g2.setColor(Color.RED);
        g2.fillArc(50,30,250,250,start,deniedAngle);

        start += deniedAngle;

        g2.setColor(Color.ORANGE);
        g2.fillArc(50,30,250,250,start,quarantineAngle);

        g2.setColor(Color.WHITE);

        g2.drawString("■ Allowed",40,320);

        g2.setColor(Color.GREEN);
        g2.fillRect(15,310,15,15);

        g2.setColor(Color.WHITE);

        g2.drawString("■ Denied",150,320);

        g2.setColor(Color.RED);
        g2.fillRect(125,310,15,15);

        g2.setColor(Color.WHITE);

        g2.drawString("■ Quarantine",240,320);

        g2.setColor(Color.ORANGE);
        g2.fillRect(215,310,15,15);

    }

}

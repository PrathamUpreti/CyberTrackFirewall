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
import ui.PieChartPanel;
import java.awt.*;
import javax.swing.*;

public class AnalyticsPanel extends JPanel {

    private JLabel allowedLabel;
    private JLabel deniedLabel;
    private JLabel quarantineLabel;
    private JLabel totalLabel;
    private JLabel allowRateLabel;
    private JLabel denyRateLabel;

    public AnalyticsPanel() {

       setLayout(new BorderLayout());
        setBackground(new Color(35,35,35));
        
        JLabel heading = new JLabel("FIREWALL ANALYTICS", SwingConstants.CENTER);

heading.setFont(new Font("Arial", Font.BOLD, 32));
heading.setForeground(new Color(0,170,255));

JPanel headerPanel = new JPanel();
headerPanel.setBackground(new Color(35,35,35));


headerPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
headerPanel.add(heading);

add(headerPanel, BorderLayout.NORTH);

JPanel centerPanel = new JPanel();
PieChartPanel pieChart = new PieChartPanel();

centerPanel.setBackground(new Color(35,35,35));

centerPanel.setLayout(new BorderLayout());

JPanel statsPanel = new JPanel();

statsPanel.setBackground(new Color(35,35,35));
statsPanel.setLayout(new BoxLayout(statsPanel, BoxLayout.Y_AXIS));

statsPanel.setBorder(
        BorderFactory.createEmptyBorder(20,40,20,40));
        

        allowedLabel = createLabel();
        deniedLabel = createLabel();
        quarantineLabel = createLabel();
        totalLabel = createLabel();
        allowRateLabel = createLabel();
        denyRateLabel = createLabel();
        
        allowedLabel.setForeground(Color.GREEN);
deniedLabel.setForeground(Color.RED);
quarantineLabel.setForeground(Color.ORANGE);
totalLabel.setForeground(Color.CYAN);
allowRateLabel.setForeground(Color.WHITE);
denyRateLabel.setForeground(Color.WHITE);

       
statsPanel.add(allowedLabel);
statsPanel.add(Box.createVerticalStrut(15));

statsPanel.add(deniedLabel);
statsPanel.add(Box.createVerticalStrut(15));

statsPanel.add(quarantineLabel);
statsPanel.add(Box.createVerticalStrut(15));

statsPanel.add(totalLabel);
statsPanel.add(Box.createVerticalStrut(15));

statsPanel.add(allowRateLabel);
statsPanel.add(Box.createVerticalStrut(15));

statsPanel.add(denyRateLabel);



centerPanel.setBorder(BorderFactory.createEmptyBorder(
        20, 40, 20, 40));
centerPanel.add(statsPanel, BorderLayout.WEST);
centerPanel.add(pieChart, BorderLayout.EAST);

add(centerPanel, BorderLayout.CENTER);

        Timer timer = new Timer(500, e -> updateAnalytics());
        timer.start();
    }

    private JLabel createLabel() {

        JLabel lbl = new JLabel();
        lbl.setFont(new Font("Arial", Font.BOLD, 20));
        lbl.setForeground(Color.WHITE);

        return lbl;
    }

    private void updateAnalytics() {

        allowedLabel.setText("Allowed Packets : " + Statistics.allowed);
        deniedLabel.setText("Denied Packets : " + Statistics.denied);
        quarantineLabel.setText("Quarantined Packets : " + Statistics.quarantine);
        totalLabel.setText("Total Packets : " + Statistics.total);

        if (Statistics.total == 0) {

            allowRateLabel.setText("Allow Rate : 0%");
            denyRateLabel.setText("Block Rate : 0%");
            return;
        }

        double allowRate =
                Statistics.allowed * 100.0 / Statistics.total;

        double denyRate =
                Statistics.denied * 100.0 / Statistics.total;

        allowRateLabel.setText(
                String.format("Allow Rate : %.2f%%", allowRate));

        denyRateLabel.setText(
                String.format("Block Rate : %.2f%%", denyRate));
    }

}
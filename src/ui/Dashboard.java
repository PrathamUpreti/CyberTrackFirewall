/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author prathamupreti1
 */
package ui;


import engine.FirewallEngine;
import java.awt.*;
import javax.swing.*;

public class Dashboard extends JFrame {

    private JPanel sidebar;
    private JPanel contentPanel;
    private CardLayout cardLayout;
private FirewallEngine engine;
    public Dashboard() {
engine = new FirewallEngine();
        initializeUI();

    }

    private void initializeUI() {

        setTitle("Cyber Track Firewall");
        setSize(1400,800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel=new JPanel(new BorderLayout());

        //---------------- Sidebar ----------------//

        sidebar=new JPanel();

        sidebar.setBackground(new Color(30,30,30));
        sidebar.setPreferredSize(new Dimension(250,800));
        sidebar.setLayout(new BoxLayout(sidebar,BoxLayout.Y_AXIS));

        JLabel title=new JLabel("CYBER TRACK");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial",Font.BOLD,28));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle=new JLabel("Firewall System");
        subtitle.setForeground(Color.LIGHT_GRAY);
        subtitle.setFont(new Font("Arial",Font.PLAIN,16));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(Box.createVerticalStrut(40));
        sidebar.add(title);
        sidebar.add(Box.createVerticalStrut(5));
        sidebar.add(subtitle);
        sidebar.add(Box.createVerticalStrut(40));

        JButton dashboard=createButton("Dashboard");
        JButton simulator=createButton("Traffic Simulator");
        JButton rules=createButton("Rules Management");
        JButton analytics=createButton("Analytics");

        sidebar.add(dashboard);
        sidebar.add(Box.createVerticalStrut(20));

        sidebar.add(simulator);
        sidebar.add(Box.createVerticalStrut(20));

        sidebar.add(rules);
        sidebar.add(Box.createVerticalStrut(20));

        sidebar.add(analytics);

        //---------------- CENTER ----------------//

        cardLayout=new CardLayout();

        contentPanel=new JPanel(cardLayout);

        contentPanel.add(new DashboardPanel(),"dashboard");

        contentPanel.add(new SimulatorPanel(engine),"simulator");

contentPanel.add(new RulesPanel(engine),"rules");

        contentPanel.add(new AnalyticsPanel(),"analytics");

        //---------------- Navigation ----------------//

        dashboard.addActionListener(e->
                cardLayout.show(contentPanel,"dashboard"));

        simulator.addActionListener(e->
                cardLayout.show(contentPanel,"simulator"));

        rules.addActionListener(e->
                cardLayout.show(contentPanel,"rules"));

        analytics.addActionListener(e->
                cardLayout.show(contentPanel,"analytics"));

        //---------------- Layout ----------------//

        mainPanel.add(sidebar,BorderLayout.WEST);
        mainPanel.add(contentPanel,BorderLayout.CENTER);

        add(mainPanel);

    }

    private JButton createButton(String text){

        JButton btn=new JButton(text);

        btn.setMaximumSize(new Dimension(190,50));

        btn.setBackground(new Color(40,40,40));

        btn.setForeground(Color.WHITE);

        btn.setFont(new Font("Arial",Font.BOLD,16));

        btn.setFocusPainted(false);

        btn.setBorder(BorderFactory.createLineBorder(
                new Color(0,170,255),2));

        return btn;

    }

}
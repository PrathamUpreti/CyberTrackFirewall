/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
 

/**
 *
 * @author prathamupreti1
 */
package ui;
import util.CSVExporter;
import util.DashboardCard;
import util.Statistics;
import java.awt.*;
import javax.swing.*;
import javax.swing.Timer;
import model.LogEntry;
import util.LogManager;
import javax.swing.table.DefaultTableModel;

public class DashboardPanel extends JPanel {

    private DashboardCard allowedCard;
    private DashboardCard deniedCard;
    private DashboardCard quarantineCard;
    private DashboardCard totalCard;

    private JTable table;
private DefaultTableModel model;
    public DashboardPanel() {

        setLayout(new BorderLayout());
        setBackground(new Color(35,35,35));

        //-------------------- Cards -----------------------

        JPanel cards = new JPanel(new FlowLayout(FlowLayout.CENTER,25,20));
        cards.setBackground(new Color(35,35,35));
allowedCard = new DashboardCard(
        "ALLOWED",
        String.valueOf(Statistics.allowed),
        Color.GREEN);

deniedCard = new DashboardCard(
        "DENIED",
        String.valueOf(Statistics.denied),
        Color.RED);

quarantineCard = new DashboardCard(
        "QUARANTINE",
        String.valueOf(Statistics.quarantine),
        Color.ORANGE);

totalCard = new DashboardCard(
        "TOTAL",
        String.valueOf(Statistics.total),
        Color.CYAN);
        
cards.add(allowedCard);
cards.add(deniedCard);
cards.add(quarantineCard);
cards.add(totalCard);

Timer timer = new Timer(500, e -> {

    allowedCard.setValue(String.valueOf(Statistics.allowed));
    deniedCard.setValue(String.valueOf(Statistics.denied));
    quarantineCard.setValue(String.valueOf(Statistics.quarantine));
    totalCard.setValue(String.valueOf(Statistics.total));

    refreshLogs();

});

timer.start();

        //--------------------- Table -----------------------

        JLabel title = new JLabel("Recent Packet Activity");
        
        JButton export = new JButton("Export CSV");

export.setBackground(new Color(0,170,255));
export.setForeground(Color.WHITE);

        title.setForeground(Color.WHITE);

        title.setFont(new Font("Arial",Font.BOLD,22));

        JPanel north = new JPanel(new BorderLayout());

        north.setBackground(new Color(35,35,35));

        north.add(cards,BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout());
bottom.setBackground(new Color(35,35,35));

bottom.add(title, BorderLayout.WEST);
bottom.add(export, BorderLayout.EAST);

north.add(bottom, BorderLayout.SOUTH);

        add(north,BorderLayout.NORTH);

        String[] columns = {
    "Time",
    "Source",
    "Destination",
    "Port",
    "Protocol",
    "Action"
};

model = new DefaultTableModel(columns, 0);

table = new JTable(model);

       // Object[][] data={
         //       {"172.24.5.10","8.8.8.8","53","UDP","ALLOW"},
           //     {"203.0.113.100","10.0.0.1","23","TCP","DENY"},
             //   {"198.51.100.5","10.30.0.50","25","TCP","QUARANTINE"}
        //};

        //table=new JTable(data,columns);

        table.setRowHeight(30);

        table.setFont(new Font("Arial",Font.PLAIN,15));

        table.getTableHeader().setFont(new Font("Arial",Font.BOLD,16));

        JScrollPane scroll=new JScrollPane(table);

        add(scroll,BorderLayout.CENTER);
        
        
      export.addActionListener(e -> {

    CSVExporter.exportLogs();

    JOptionPane.showMessageDialog(
            this,
            "Logs exported successfully!");

});  

    }
    public void refreshLogs() {

    model.setRowCount(0);

    for (LogEntry log : LogManager.getLogs()) {

        model.addRow(new Object[]{
                log.getTime(),
                log.getSource(),
                log.getDestination(),
                log.getPort(),
                log.getProtocol(),
                log.getAction()
        });

    }

}

}
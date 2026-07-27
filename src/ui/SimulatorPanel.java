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
import model.Packet;
import util.Statistics;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import model.LogEntry;
import util.LogManager;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class SimulatorPanel extends JPanel {

    private JTextField sourceField;
    private JTextField destinationField;
    private JTextField portField;

    private JComboBox<String> protocolBox;

    private JTable table;
    private DefaultTableModel model;

    private FirewallEngine engine;

   public SimulatorPanel(FirewallEngine engine) {

    this.engine = engine;

    setLayout(new BorderLayout());
    setBackground(new Color(35,35,35));

        

        //------------------- Form --------------------//

        JPanel form = new JPanel(new GridBagLayout());
        form.setPreferredSize(new Dimension(900, 260));
        form.setBackground(new Color(35,35,35));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Traffic Simulator");
        title.setFont(new Font("Arial",Font.BOLD,28));
        title.setForeground(Color.WHITE);

        gbc.gridx=0;
        gbc.gridy=0;
        gbc.gridwidth=2;
        form.add(title,gbc);

        gbc.gridwidth=1;

        // Source

        gbc.gridy++;

        form.add(createLabel("Source IP"),gbc);

        gbc.gridx=1;

        sourceField=new JTextField("172.24.5.10",20);

        form.add(sourceField,gbc);

        // Destination

        gbc.gridx=0;
        gbc.gridy++;

        form.add(createLabel("Destination IP"),gbc);

        gbc.gridx=1;

        destinationField=new JTextField("8.8.8.8");

        form.add(destinationField,gbc);

        // Port

        gbc.gridx=0;
        gbc.gridy++;

        form.add(createLabel("Port"),gbc);

        gbc.gridx=1;

        portField=new JTextField("53");

        form.add(portField,gbc);

        // Protocol

        gbc.gridx=0;
        gbc.gridy++;

        form.add(createLabel("Protocol"),gbc);

        gbc.gridx=1;

        protocolBox=new JComboBox<>(new String[]{"TCP","UDP"});

        form.add(protocolBox,gbc);

        // Button

        gbc.gridx=0;
        gbc.gridy++;
        gbc.gridwidth=2;

        JButton simulate=new JButton("Simulate Packet");

        simulate.setBackground(new Color(0,170,255));
        simulate.setForeground(Color.WHITE);
        simulate.setFont(new Font("Arial",Font.BOLD,16));

        form.add(simulate,gbc);

        //-------------------- Table ---------------------//

        String[] columns={
                "Source",
                "Destination",
                "Port",
                "Protocol",
                "Result"
        };

        model=new DefaultTableModel(columns,0);

        table=new JTable(model);
        table.setBackground(new Color(45,45,45));
table.setForeground(Color.WHITE);

table.setSelectionBackground(new Color(0,170,255));
table.setSelectionForeground(Color.WHITE);

table.setGridColor(new Color(70,70,70));

table.getTableHeader().setBackground(new Color(30,30,30));
table.getTableHeader().setForeground(Color.WHITE);
table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

        table.setRowHeight(28);

        JScrollPane scroll=new JScrollPane(table);
        scroll.getViewport().setBackground(new Color(45,45,45));
scroll.setBorder(BorderFactory.createEmptyBorder());

        JPanel topPanel = new JPanel(new BorderLayout());
topPanel.setBackground(new Color(35,35,35));

topPanel.add(form, BorderLayout.NORTH);

add(topPanel, BorderLayout.NORTH);
add(scroll, BorderLayout.CENTER);;

        //---------------- Button Action ----------------//

        simulate.addActionListener(e->simulatePacket());

    }

    private JLabel createLabel(String text){

        JLabel lbl=new JLabel(text);

        lbl.setForeground(Color.WHITE);

        lbl.setFont(new Font("Arial",Font.BOLD,16));

        return lbl;

    }

    private void simulatePacket(){

        try{

            String src=sourceField.getText();

            String dst=destinationField.getText();

            int port=Integer.parseInt(portField.getText());

            String protocol=protocolBox.getSelectedItem().toString();

            Packet packet=new Packet(src,dst,port,protocol);

            String result=engine.inspect(packet);
            String time = LocalTime.now()
        .format(DateTimeFormatter.ofPattern("HH:mm:ss"));

LogManager.addLog(new LogEntry(
        time,
        src,
        dst,
        port,
        protocol,
        result));
            Statistics.total++;

if(result.equalsIgnoreCase("ALLOW"))
    Statistics.allowed++;

else if(result.equalsIgnoreCase("DENY"))
    Statistics.denied++;

else
    Statistics.quarantine++;

            model.addRow(new Object[]{
                    src,
                    dst,
                    port,
                    protocol,
                    result
            });

        }catch(Exception ex){

            JOptionPane.showMessageDialog(this,
                    "Invalid Packet Data");

        }

    }

}
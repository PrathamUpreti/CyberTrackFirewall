/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author prathamupreti1
 */
package ui;
import util.RuleFileManager;
import engine.FirewallEngine;
import model.FirewallRule;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class RulesPanel extends JPanel {

    private DefaultTableModel model;
private FirewallEngine engine;
    public RulesPanel(FirewallEngine engine) {

    this.engine = engine;

        setLayout(new BorderLayout());
        setBackground(new Color(35,35,35));

        JLabel heading = new JLabel("Firewall Rules Management");
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Arial",Font.BOLD,28));

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.setBackground(new Color(35,35,35));

        JButton add = new JButton("Add Rule");
JButton delete = new JButton("Delete Rule");
JButton save = new JButton("Save Rules");

       top.add(heading);
top.add(Box.createHorizontalStrut(30));
top.add(add);
top.add(delete);
top.add(save);

        add(top,BorderLayout.NORTH);

        String columns[]={
                "Source",
                "Destination",
                "Port",
                "Protocol",
                "Action"
        };

        model=new DefaultTableModel(columns,0);

        JTable table=new JTable(model);

        JScrollPane scroll=new JScrollPane(table);

        add(scroll,BorderLayout.CENTER);
        // Load existing rules into the table
for (FirewallRule rule : engine.getRules()) {

    model.addRow(new Object[]{
        rule.getSource(),
        rule.getDestination(),
        rule.getPort(),
        rule.getProtocol(),
        rule.getAction()
    });

}

        add.addActionListener(e -> {

    JTextField src = new JTextField();
    JTextField dst = new JTextField();
    JTextField port = new JTextField();

    JComboBox<String> protocol =
            new JComboBox<>(new String[]{"TCP","UDP"});
    


    JComboBox<String> action =
            new JComboBox<>(new String[]{
                    "ALLOW",
                    "DENY",
                    "QUARANTINE"
            });

    JPanel panel = new JPanel(new GridLayout(0,2,10,10));

    panel.add(new JLabel("Source IP"));
    panel.add(src);

    panel.add(new JLabel("Destination IP"));
    panel.add(dst);

    panel.add(new JLabel("Port"));
    panel.add(port);

    panel.add(new JLabel("Protocol"));
    panel.add(protocol);

    panel.add(new JLabel("Action"));
    panel.add(action);

    int result = JOptionPane.showConfirmDialog(
            null,
            panel,
            "Add Firewall Rule",
            JOptionPane.OK_CANCEL_OPTION
    );

    if(result == JOptionPane.OK_OPTION){

        FirewallRule rule = new FirewallRule(
                src.getText(),
                dst.getText(),
                Integer.parseInt(port.getText()),
                protocol.getSelectedItem().toString(),
                action.getSelectedItem().toString());

        engine.addRule(rule);

        model.addRow(new Object[]{
                rule.getSource(),
                rule.getDestination(),
                rule.getPort(),
                rule.getProtocol(),
                rule.getAction()
        });
    }

});

delete.addActionListener(e -> {

    int row = table.getSelectedRow();

    if (row != -1) {
        engine.removeRule(row);
        model.removeRow(row);
    }
    
});

save.addActionListener(e -> {

    RuleFileManager.saveRules(engine.getRules());

    JOptionPane.showMessageDialog(
            this,
            "Rules saved successfully!");


});

}
}
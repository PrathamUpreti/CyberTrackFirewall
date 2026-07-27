/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author prathamupreti1
 */
package util;

import java.io.*;
import java.util.List;
import model.FirewallRule;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;

public class RuleFileManager {

    public static void saveRules(List<FirewallRule> rules) {

        try (PrintWriter writer = new PrintWriter(new FileWriter("rules.txt"))) {

            for (FirewallRule rule : rules) {

                writer.println(
                        rule.getSource() + "," +
                        rule.getDestination() + "," +
                        rule.getPort() + "," +
                        rule.getProtocol() + "," +
                        rule.getAction());

            }

        } catch (IOException e) {

            e.printStackTrace();

        }

    }
    public static List<FirewallRule> loadRules() {

    List<FirewallRule> rules = new ArrayList<>();

    File file = new File("rules.txt");

    if (!file.exists()) {
        return rules;
    }

    try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

        String line;

        while ((line = reader.readLine()) != null) {

            String[] parts = line.split(",");

            if (parts.length == 5) {

                rules.add(new FirewallRule(
                        parts[0],
                        parts[1],
                        Integer.parseInt(parts[2]),
                        parts[3],
                        parts[4]
                ));
            }
        }

    } catch (IOException e) {
        e.printStackTrace();
    }

    return rules;
}

}
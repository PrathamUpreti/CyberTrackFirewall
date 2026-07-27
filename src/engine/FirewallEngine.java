/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author prathamupreti1
 */
package engine;
import engine.FirewallEngine;

import java.util.ArrayList;
import java.util.List;
import model.FirewallRule;
import model.Packet;
import util.RuleFileManager;

public class FirewallEngine {

    private ArrayList<FirewallRule> rules;

    public FirewallEngine() {

    rules = new ArrayList<>();

    rules.addAll(util.RuleFileManager.loadRules());
rules.addAll(RuleFileManager.loadRules());
    if (rules.isEmpty()) {
        loadDefaultRules();
    }

}

    private void loadDefaultRules() {

    rules.add(new FirewallRule(
            "ANY",
            "ANY",
            80,
            "TCP",
            "ALLOW"));

    rules.add(new FirewallRule(
            "ANY",
            "ANY",
            443,
            "TCP",
            "ALLOW"));

    rules.add(new FirewallRule(
            "ANY",
            "ANY",
            53,
            "UDP",
            "ALLOW"));

    rules.add(new FirewallRule(
            "ANY",
            "ANY",
            23,
            "TCP",
            "DENY"));

    rules.add(new FirewallRule(
            "ANY",
            "ANY",
            25,
            "TCP",
            "QUARANTINE"));
}

    public String inspect(Packet packet){

        for(FirewallRule rule:rules){

            if(rule.getPort()==packet.getPort()
                    &&
               rule.getProtocol().equalsIgnoreCase(packet.getProtocol())){

                packet.setStatus(rule.getAction());

                return rule.getAction();

            }

        }

        packet.setStatus("DENY");

        return "DENY";

    }
    public void addRule(FirewallRule rule) {
    rules.add(rule);
}

public void removeRule(int index) {
    if (index >= 0 && index < rules.size()) {
        rules.remove(index);
    }
}

public List<FirewallRule> getRules() {
    return rules;
}

}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author prathamupreti1
 */
package util;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import model.LogEntry;

public class CSVExporter {

    public static void exportLogs() {

        try (PrintWriter writer = new PrintWriter(new FileWriter("firewall_logs.csv"))) {

            writer.println("Time,Source,Destination,Port,Protocol,Action");

            for (LogEntry log : LogManager.getLogs()) {

                writer.println(
                        log.getTime() + "," +
                        log.getSource() + "," +
                        log.getDestination() + "," +
                        log.getPort() + "," +
                        log.getProtocol() + "," +
                        log.getAction());

            }

        } catch (IOException e) {

            e.printStackTrace();

        }

    }

}

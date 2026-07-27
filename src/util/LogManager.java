/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author prathamupreti1
 */
package util;

import java.util.ArrayList;
import java.util.List;
import model.LogEntry;

public class LogManager {

    private static List<LogEntry> logs = new ArrayList<>();

    public static void addLog(LogEntry log) {
        logs.add(log);
    }

    public static List<LogEntry> getLogs() {
        return logs;
    }
}

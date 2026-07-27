/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author prathamupreti1
 */
package model;

public class LogEntry {

    private String time;
    private String source;
    private String destination;
    private int port;
    private String protocol;
    private String action;

    public LogEntry(String time,
                    String source,
                    String destination,
                    int port,
                    String protocol,
                    String action) {

        this.time = time;
        this.source = source;
        this.destination = destination;
        this.port = port;
        this.protocol = protocol;
        this.action = action;
    }

    public String getTime() {
        return time;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public int getPort() {
        return port;
    }

    public String getProtocol() {
        return protocol;
    }

    public String getAction() {
        return action;
    }
}

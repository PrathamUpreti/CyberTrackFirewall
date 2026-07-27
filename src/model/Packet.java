/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author prathamupreti1
 */
package model;

public class Packet {

    private String sourceIP;
    private String destinationIP;
    private int port;
    private String protocol;
    private String status;

    public Packet(String sourceIP, String destinationIP, int port, String protocol) {
        this.sourceIP = sourceIP;
        this.destinationIP = destinationIP;
        this.port = port;
        this.protocol = protocol;
        this.status = "PENDING";
    }

    public String getSourceIP() {
        return sourceIP;
    }

    public String getDestinationIP() {
        return destinationIP;
    }

    public int getPort() {
        return port;
    }

    public String getProtocol() {
        return protocol;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
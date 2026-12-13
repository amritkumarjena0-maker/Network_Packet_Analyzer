
public class Packet {

    private String sourceIP;
    private String destinationIP;
    private String protocol;

    private int sourcePort;
    private int destinationPort;
    private int packetSize;

    private long timestamp;

    public Packet(String sourceIP, String destinationIP,
                  String protocol, int sourcePort,
                  int destinationPort, int packetSize) {

        this.sourceIP = sourceIP;
        this.destinationIP = destinationIP;
        this.protocol = protocol.toUpperCase();
        this.sourcePort = sourcePort;
        this.destinationPort = destinationPort;
        this.packetSize = packetSize;
        this.timestamp = System.currentTimeMillis();
    }

    public String getSourceIP() {
        return sourceIP;
    }

    public String getDestinationIP() {
        return destinationIP;
    }

    public String getProtocol() {
        return protocol;
    }

    public int getSourcePort() {
        return sourcePort;
    }

    public int getDestinationPort() {
        return destinationPort;
    }

    public int getPacketSize() {
        return packetSize;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void displayPacket() {

        System.out.println("----------------------------------------");
        System.out.println("Source IP       : " + sourceIP);
        System.out.println("Destination IP  : " + destinationIP);
        System.out.println("Protocol        : " + protocol);
        System.out.println("Source Port     : " + sourcePort);
        System.out.println("Destination Port: " + destinationPort);
        System.out.println("Packet Size     : " + packetSize + " Bytes");
        System.out.println("Timestamp       : " + timestamp);
        System.out.println("----------------------------------------");
    }
}

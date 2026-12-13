
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ReportExporter {

    public void exportReport() {

        List<Packet> packets = PacketCapture.getPackets();

        if (packets.isEmpty()) {
            System.out.println("No packet data available to export.");
            return;
        }

        String fileName = "output/Network_Packet_Report.txt";

        try (FileWriter writer = new FileWriter(fileName)) {

            writer.write("============================================\n");
            writer.write("          NETWORK PACKET ANALYZER\n");
            writer.write("              PACKET REPORT\n");
            writer.write("============================================\n\n");

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

            writer.write("Report Date: " +
                    LocalDateTime.now().format(formatter) + "\n");

            writer.write("Total Packets: " + packets.size() + "\n\n");

            writer.write("--------------------------------------------\n");
            writer.write("             PACKET DETAILS\n");
            writer.write("--------------------------------------------\n");

            int totalBytes = 0;
            int tcp = 0, udp = 0, icmp = 0;

            for (int i = 0; i < packets.size(); i++) {

                Packet p = packets.get(i);

                writer.write("\nPacket Number: " + (i + 1) + "\n");
                writer.write("Source IP       : " + p.getSourceIP() + "\n");
                writer.write("Destination IP  : " + p.getDestinationIP() + "\n");
                writer.write("Protocol        : " + p.getProtocol() + "\n");
                writer.write("Source Port     : " + p.getSourcePort() + "\n");
                writer.write("Destination Port: " + p.getDestinationPort() + "\n");
                writer.write("Packet Size     : " + p.getPacketSize() + " Bytes\n");

                totalBytes += p.getPacketSize();

                switch (p.getProtocol()) {
                    case "TCP":
                        tcp++;
                        break;
                    case "UDP":
                        udp++;
                        break;
                    case "ICMP":
                        icmp++;
                        break;
                }
            }

            writer.write("\n============================================\n");
            writer.write("             NETWORK SUMMARY\n");
            writer.write("============================================\n");

            writer.write("Total Packets : " + packets.size() + "\n");
            writer.write("TCP Packets   : " + tcp + "\n");
            writer.write("UDP Packets   : " + udp + "\n");
            writer.write("ICMP Packets  : " + icmp + "\n");
            writer.write("Total Data    : " + totalBytes + " Bytes\n");

            writer.write("Average Size  : " +
                    String.format("%.2f", (double) totalBytes / packets.size())
                    + " Bytes\n");

            writer.write("\n========== END OF REPORT ==========\n");

            System.out.println("\nReport exported successfully!");
            System.out.println("File: " + fileName);

        } catch (IOException e) {

            System.out.println("Error exporting report: " + e.getMessage());
        }
    }
}

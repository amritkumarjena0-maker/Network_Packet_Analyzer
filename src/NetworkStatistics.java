
import java.util.List;

public class NetworkStatistics {

    public void displayStatistics() {

        List<Packet> packets = PacketCapture.getPackets();

        if (packets.isEmpty()) {
            System.out.println("\nNo packet data available.");
            return;
        }

        int tcpCount = 0;
        int udpCount = 0;
        int icmpCount = 0;

        int totalBytes = 0;
        int largestPacket = 0;
        int smallestPacket = Integer.MAX_VALUE;

        for (Packet packet : packets) {

            int size = packet.getPacketSize();

            totalBytes += size;

            if (size > largestPacket) {
                largestPacket = size;
            }

            if (size < smallestPacket) {
                smallestPacket = size;
            }

            switch (packet.getProtocol()) {

                case "TCP":
                    tcpCount++;
                    break;

                case "UDP":
                    udpCount++;
                    break;

                case "ICMP":
                    icmpCount++;
                    break;
            }
        }

        double averageSize = (double) totalBytes / packets.size();

        System.out.println("\n========================================");
        System.out.println("       NETWORK STATISTICS REPORT");
        System.out.println("========================================");

        System.out.println("Total Packets       : " + packets.size());
        System.out.println("TCP Packets         : " + tcpCount);
        System.out.println("UDP Packets         : " + udpCount);
        System.out.println("ICMP Packets        : " + icmpCount);

        System.out.println("----------------------------------------");

        System.out.println("Total Data          : " + totalBytes + " Bytes");
        System.out.println("Largest Packet      : " + largestPacket + " Bytes");
        System.out.println("Smallest Packet     : " + smallestPacket + " Bytes");

        System.out.printf("Average Packet Size : %.2f Bytes%n", averageSize);

        System.out.println("----------------------------------------");

        System.out.printf("TCP Percentage      : %.2f%%%n",
                tcpCount * 100.0 / packets.size());

        System.out.printf("UDP Percentage      : %.2f%%%n",
                udpCount * 100.0 / packets.size());

        System.out.printf("ICMP Percentage     : %.2f%%%n",
                icmpCount * 100.0 / packets.size());

        System.out.println("========================================");
    }
}

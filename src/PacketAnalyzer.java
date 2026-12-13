
import java.util.List;

public class PacketAnalyzer {

    public void analyzePackets() {

        List<Packet> packets = PacketCapture.getPackets();

        if (packets.isEmpty()) {
            System.out.println("\nNo packets available for analysis.");
            return;
        }

        int tcp = 0;
        int udp = 0;
        int icmp = 0;

        int totalSize = 0;
        int largestPacket = 0;
        int smallestPacket = Integer.MAX_VALUE;

        System.out.println("\n========== PACKET ANALYSIS ==========");

        for (Packet packet : packets) {

            String protocol = packet.getProtocol();
            int size = packet.getPacketSize();

            switch (protocol) {

                case "TCP":
                    tcp++;
                    break;

                case "UDP":
                    udp++;
                    break;

                case "ICMP":
                    icmp++;
                    break;

                default:
                    System.out.println("Unknown Protocol: " + protocol);
            }

            totalSize += size;

            if (size > largestPacket) {
                largestPacket = size;
            }

            if (size < smallestPacket) {
                smallestPacket = size;
            }
        }

        double averageSize = (double) totalSize / packets.size();

        System.out.println("Total Packets  : " + packets.size());
        System.out.println("TCP Packets    : " + tcp);
        System.out.println("UDP Packets    : " + udp);
        System.out.println("ICMP Packets   : " + icmp);

        System.out.println("-------------------------------------");

        System.out.println("Total Data     : " + totalSize + " Bytes");
        System.out.println("Largest Packet : " + largestPacket + " Bytes");
        System.out.println("Smallest Packet: " + smallestPacket + " Bytes");

        System.out.printf("Average Size   : %.2f Bytes%n", averageSize);

        System.out.println("=====================================");
    }
}

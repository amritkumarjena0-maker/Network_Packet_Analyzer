
import java.util.List;

public class PacketFilter {

    public void filterByProtocol(String protocol) {

        List<Packet> packets = PacketCapture.getPackets();

        boolean found = false;

        System.out.println("\n========== " + protocol + " PACKET FILTER ==========");

        System.out.printf("%-17s %-17s %-8s %-10s%n",
                "SOURCE IP", "DESTINATION IP", "PROTOCOL", "SIZE");

        for (Packet packet : packets) {

            if (packet.getProtocol().equalsIgnoreCase(protocol)) {

                System.out.printf("%-17s %-17s %-8s %-10d%n",
                        packet.getSourceIP(),
                        packet.getDestinationIP(),
                        packet.getProtocol(),
                        packet.getPacketSize());

                found = true;
            }
        }

        if (!found) {
            System.out.println("No " + protocol + " packets found.");
        }

        System.out.println("==========================================");
    }

    public void filterBySize(int minimumSize) {

        List<Packet> packets = PacketCapture.getPackets();

        boolean found = false;

        System.out.println("\n========== PACKET SIZE FILTER ==========");

        for (Packet packet : packets) {

            if (packet.getPacketSize() >= minimumSize) {

                packet.displayPacket();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No packets found above the given size.");
        }
    }

    public void filterByIP(String ipAddress) {

        List<Packet> packets = PacketCapture.getPackets();

        boolean found = false;

        for (Packet packet : packets) {

            if (packet.getSourceIP().equals(ipAddress)
                    || packet.getDestinationIP().equals(ipAddress)) {

                packet.displayPacket();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No packets found for IP: " + ipAddress);
        }
    }
}


public class ProtocolDetector {

    public String detectProtocol(Packet packet) {

        if (packet == null) {
            return "UNKNOWN";
        }

        String protocol = packet.getProtocol().toUpperCase();

        switch (protocol) {

            case "TCP":
                return "Transmission Control Protocol (TCP)";

            case "UDP":
                return "User Datagram Protocol (UDP)";

            case "ICMP":
                return "Internet Control Message Protocol (ICMP)";

            default:
                return "Unknown Protocol";
        }
    }

    public boolean isValidProtocol(String protocol) {

        if (protocol == null) {
            return false;
        }

        return protocol.equalsIgnoreCase("TCP")
                || protocol.equalsIgnoreCase("UDP")
                || protocol.equalsIgnoreCase("ICMP");
    }

    public void displayProtocol(Packet packet) {

        System.out.println("\n========== PROTOCOL INFORMATION ==========");

        System.out.println("Source IP      : " + packet.getSourceIP());
        System.out.println("Destination IP : " + packet.getDestinationIP());
        System.out.println("Protocol       : " + detectProtocol(packet));

        System.out.println("==========================================");
    }
}

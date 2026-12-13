
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class PacketManager {

    private final List<Packet> packets = PacketCapture.getPackets();

    public void displayPackets() {

        System.out.println("\n========== ALL NETWORK PACKETS ==========");

        if (packets.isEmpty()) {
            System.out.println("No packets available.");
            return;
        }

        System.out.printf("%-5s %-17s %-17s %-8s %-10s%n",
                "NO.", "SOURCE IP", "DESTINATION IP",
                "PROTOCOL", "SIZE");

        for (int i = 0; i < packets.size(); i++) {

            Packet p = packets.get(i);

            System.out.printf("%-5d %-17s %-17s %-8s %-10d%n",
                    i + 1,
                    p.getSourceIP(),
                    p.getDestinationIP(),
                    p.getProtocol(),
                    p.getPacketSize());
        }

        System.out.println("Total Packets: " + packets.size());
    }

    public void addPacket(Scanner sc) {

        System.out.println("\n========== ADD NEW PACKET ==========");

        System.out.print("Enter Source IP: ");
        String sourceIP = sc.nextLine().trim();

        System.out.print("Enter Destination IP: ");
        String destinationIP = sc.nextLine().trim();

        System.out.print("Enter Protocol (TCP/UDP/ICMP): ");
        String protocol = sc.nextLine().trim().toUpperCase();

        if (!protocol.equals("TCP")
                && !protocol.equals("UDP")
                && !protocol.equals("ICMP")) {

            System.out.println("Invalid protocol!");
            return;
        }

        int sourcePort = 0;
        int destinationPort = 0;

        try {

            if (!protocol.equals("ICMP")) {

                System.out.print("Enter Source Port: ");
                sourcePort = Integer.parseInt(sc.nextLine());

                System.out.print("Enter Destination Port: ");
                destinationPort = Integer.parseInt(sc.nextLine());

                if (sourcePort < 0 || sourcePort > 65535
                        || destinationPort < 0 || destinationPort > 65535) {

                    System.out.println("Invalid port number!");
                    return;
                }
            }

            System.out.print("Enter Packet Size (Bytes): ");
            int size = Integer.parseInt(sc.nextLine());

            if (size <= 0) {
                System.out.println("Packet size must be positive!");
                return;
            }

            Packet packet = new Packet(
                    sourceIP,
                    destinationIP,
                    protocol,
                    sourcePort,
                    destinationPort,
                    size
            );

            PacketCapture.addPacket(packet);

            System.out.println("Packet added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid numeric input!");
        }
    }

    public void searchByIP(Scanner sc) {

        System.out.print("\nEnter IP Address: ");
        String ip = sc.nextLine().trim();

        boolean found = false;

        for (Packet p : packets) {

            if (p.getSourceIP().equals(ip)
                    || p.getDestinationIP().equals(ip)) {

                p.displayPacket();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching packet found.");
        }
    }

    public void deletePacket(Scanner sc) {

        if (packets.isEmpty()) {
            System.out.println("No packets available to delete.");
            return;
        }

        displayPackets();

        try {

            System.out.print("\nEnter Packet Number to Delete: ");
            int index = Integer.parseInt(sc.nextLine());

            if (index >= 1 && index <= packets.size()) {

                PacketCapture.removePacket(index - 1);

                System.out.println("Packet deleted successfully!");

            } else {
                System.out.println("Invalid packet number!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }

    public void sortBySize() {

        if (packets.isEmpty()) {
            System.out.println("No packets available to sort.");
            return;
        }

        Collections.sort(
                packets,
                Comparator.comparingInt(Packet::getPacketSize)
        );

        System.out.println("\nPackets sorted by size successfully!");

        displayPackets();
    }
}


import java.util.ArrayList;
import java.util.List;

public class PacketCapture {

    private static final List<Packet> packets = new ArrayList<>();

    public void generatePackets() {

        if (!packets.isEmpty()) {
            System.out.println("Packets have already been generated.");
            return;
        }

        packets.add(new Packet(
                "192.168.1.10", "142.250.183.14",
                "TCP", 52341, 443, 512));

        packets.add(new Packet(
                "192.168.1.11", "192.168.1.1",
                "UDP", 53000, 53, 128));

        packets.add(new Packet(
                "192.168.1.12", "8.8.8.8",
                "ICMP", 0, 0, 64));

        packets.add(new Packet(
                "192.168.1.13", "172.217.160.78",
                "TCP", 51000, 80, 1024));

        packets.add(new Packet(
                "192.168.1.14", "192.168.1.1",
                "UDP", 54000, 67, 256));

        packets.add(new Packet(
                "10.0.0.5", "192.168.1.20",
                "TCP", 45000, 8080, 2048));

        System.out.println("\nPacket Generation Completed!");
        System.out.println("Total Packets Generated: " + packets.size());
    }

    public static List<Packet> getPackets() {
        return packets;
    }

    public static void addPacket(Packet packet) {
        packets.add(packet);
    }

    public static boolean removePacket(int index) {

        if (index >= 0 && index < packets.size()) {
            packets.remove(index);
            return true;
        }

        return false;
    }
}

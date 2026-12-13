
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        PacketCapture capture = new PacketCapture();
        PacketAnalyzer analyzer = new PacketAnalyzer();
        PacketFilter filter = new PacketFilter();
        PacketManager manager = new PacketManager();
        NetworkStatistics statistics = new NetworkStatistics();
        ReportExporter exporter = new ReportExporter();

        boolean running = true;

        while (running) {

            System.out.println("\n========================================");
            System.out.println("       NETWORK PACKET ANALYZER");
            System.out.println("========================================");
            System.out.println("1. Generate Sample Packets");
            System.out.println("2. Display All Packets");
            System.out.println("3. Analyze Packets");
            System.out.println("4. Add New Packet");
            System.out.println("5. Search Packet by IP");
            System.out.println("6. Filter TCP Packets");
            System.out.println("7. Filter UDP Packets");
            System.out.println("8. Filter ICMP Packets");
            System.out.println("9. Delete Packet");
            System.out.println("10. Sort Packets by Size");
            System.out.println("11. Network Statistics");
            System.out.println("12. Export Report");
            System.out.println("13. Exit");

            System.out.print("\nEnter your choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        capture.generatePackets();
                        break;

                    case 2:
                        manager.displayPackets();
                        break;

                    case 3:
                        analyzer.analyzePackets();
                        break;

                    case 4:
                        manager.addPacket(sc);
                        break;

                    case 5:
                        manager.searchByIP(sc);
                        break;

                    case 6:
                        filter.filterByProtocol("TCP");
                        break;

                    case 7:
                        filter.filterByProtocol("UDP");
                        break;

                    case 8:
                        filter.filterByProtocol("ICMP");
                        break;

                    case 9:
                        manager.deletePacket(sc);
                        break;

                    case 10:
                        manager.sortBySize();
                        break;

                    case 11:
                        statistics.displayStatistics();
                        break;

                    case 12:
                        exporter.exportReport();
                        break;

                    case 13:
                        running = false;
                        System.out.println("\nNetwork Packet Analyzer Closed.");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }

        sc.close();
    }
}

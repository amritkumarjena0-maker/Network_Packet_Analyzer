# Network Packet Analyzer

## Description
Network Packet Analyzer is an intermediate-level Java project that simulates network packet generation, management, filtering, and analysis. It provides network statistics and allows users to export packet reports.

## Features
- Generate sample network packets
- Display all packet details
- Analyze TCP, UDP, and ICMP protocols
- Add custom network packets
- Search packets using IP addresses
- Filter packets by protocol
- Delete packets
- Sort packets by size
- Calculate network statistics
- Export reports to a text file

## Technologies
- Java
- Object-Oriented Programming (OOP)
- ArrayList
- Collections Framework
- File Handling
- Exception Handling

## Requirements
- Java JDK 8 or above
- VS Code or IntelliJ IDEA

## How to Run
Compile:

```bash
javac -d out src/*.java
```

Run:

```bash
java -cp out Main
```

## Algorithm
1. Start the application.
2. Generate sample network packets.
3. Display the main menu.
4. Accept the user's choice.
5. Perform packet management and analysis.
6. Identify TCP, UDP, and ICMP protocols.
7. Calculate network statistics.
8. Export packet information into a text file.
9. Repeat until the user exits.
10. Stop the application.

## Flowchart

```text
       START
         |
         v
    Display Menu
         |
         v
    User Selection
         |
         v
   Perform Operation
         |
         v
   Display Results
         |
         v
    Exit Selected?
      /      \
    No        Yes
    |          |
    v          v
Display Menu   END
```

## Note
This project uses simulated sample packets. It does not capture live network traffic.

## Author
Java Programming Project.

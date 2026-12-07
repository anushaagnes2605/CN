import java.util.Scanner;

public class ARP {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
String[] ip = {"192.168.1.1","192.168.1.2","192.168.1.3" };
String[] mac = {"AA:AA:AA:AA:AA:01","BB:BB:BB:BB:BB:02","CC:CC:CC:CC:CC:03"};
System.out.print("Enter the destination IP address: ");
String destIP = sc.nextLine();
System.out.println("\nARP Request:");
System.out.println("Who has IP address " + destIP + " ? Tell me your MAC address.");
boolean found = false;
for (int i = 0; i < ip.length; i++) {
	if (ip[i].equals(destIP)) {
		System.out.println("\nARP Reply:");
		System.out.println("I have IP address " + ip[i]);
		System.out.println("My MAC address is " + mac[i]);
		System.out.println("\nARP Cache Updated:");
		System.out.println(ip[i] + " --> " + mac[i]);
		found = true;
		break;

	}
}if (!found) {System.out.println("\nNo host found with IP address " + destIP);}
sc.close();
}
}
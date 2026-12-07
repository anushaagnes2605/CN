import java.util.Scanner;
public class RARP {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
String[] mac = {"AA:AA:AA:AA:AA:01","BB:BB:BB:BB:BB:02","CC:CC:CC:CC:CC:03"};
String[] ip = {"192.168.1.1","192.168.1.2","192.168.1.3"};
System.out.print("Enter the MAC address: ");
String destMAC = sc.nextLine();
System.out.println("\nRARP Request:");
System.out.println("Who has MAC address " + destMAC + " ? Tell me the IP address.");
boolean found = false;
for (int i = 0; i < mac.length; i++) {
	if (mac[i].equalsIgnoreCase(destMAC)) {
		System.out.println("\nRARP Reply:");
		System.out.println("I have MAC address " + mac[i]);
		System.out.println("My IP address is " + ip[i]);
		found = true;
		break;
	}
}if (!found) {
System.out.println("\nMAC address not found in RARP table.");}
sc.close();
}
}
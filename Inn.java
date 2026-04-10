package overSaHotel;
import java.util.*;
import java.*;
// code ni eman
public class Inn {
	static Scanner input = new Scanner(System.in);
	public static void main(String[] args) {

		int hotel[][] = new int[7][5];
		
		while (true){
			System.out.println("===== Hotel Reservation System =====");
			System.out.println("1. View Rooms");
			System.out.println("2. Check in");
			System.out.println("3. Check out");
			System.out.println("4. Exit");
			System.out.print("Enter Choice: ");
			int C = input.nextInt();
			
			switch (C) {
			case 1: 
				System.out.println("------------------------");
				for (int i = 6; i >= 0; i--) {
				System.out.print("Floor " + (i + 1) + ": ");
				for (int j = 0; j < 5; j++){
					System.out.print("[" + hotel[i][j] + "]");
				}
				System.out.println();
			}
			break;
			case 2: 
				System.out.print("Enter Floor (1-7): ");
				int floorIn = input.nextInt();
				
				System.out.print("Enter Room (1-5): ");
				int roomIn = input.nextInt();
				
				if (hotel[floorIn - 1][roomIn - 1] == 0) {
					hotel[floorIn - 1][roomIn - 1] = 1;
					System.out.println("Checked in successfully!");
				}
				else {
					System.out.println("Room already occupied. :(");
				}
				break;
			case 3: 
				System.out.print("Enter Floor (1-7): ");
				int floorOut = input.nextInt();
				
				System.out.print("Enter Room (1-5): ");
				int roomOut = input.nextInt();
				
				if (hotel[floorOut - 1][roomOut -1] == 1) {
					hotel[floorOut - 1][roomOut -1] = 0;
					System.out.println("Checked out sucessfully!");
				}
				else {
					System.out.println("Room is already empty.");
				}
				break;
			case 4:
				System.out.println();
				System.out.println("Thank you for Visiting our Hotel <3");
				return;
				
			default: 
				System.out.println("Invalid Choice :(");
			}
		}
	}

}

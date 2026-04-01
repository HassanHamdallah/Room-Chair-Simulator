/*
 Name : Hassan Khaled 
 Id : 1220438
 Section : 2
 Lab Section : 2 
 */
package Assignment2;
import java.util.Random;
public class Driver {
	private static final int SEEDVALUE = 10 ;
public static void main (String[]args) {
	Room []rooms = new Room[3];
	Random r = new Random(SEEDVALUE);
	int count = 201;
	for (int j = 0 ; j < rooms.length ; j++) {
		int NumOfChairs = r.nextInt(31)+20 ;
		Chair []chairs = new Chair[NumOfChairs];
		double length = r.nextDouble(21)+30 ;
	       double width = r.nextDouble(11)+20 ;
		   rooms[j]=new Room(count,length,width,chairs);
		   count ++ ;
	for(int i = 0 ; i < chairs.length ; i++) {
	 double distanceFromFrontWall = r.nextDouble(rooms[j].getLength());
	 int r012 = r.nextInt(3);
	 String color ;
	 if (r012 == 0 )
		 color = "red" ;
     else if(r012 == 1)
     	 color = "yellow" ; 	
     else
    	 color = "white" ;
	 chairs[i] = new Chair();
	 chairs[i].setDistanceFromFrontWall(distanceFromFrontWall);
	 chairs[i].setColor(color);
	}
	}
	displayRooms(rooms);
	 }
 
public static void displayRooms (Room[]room ) {
System.out.print("number    length    width    total chairs    red    yellow    white");
System.out.print("\n\n");
	for(int i = 0 ; i < room.length ; i++) {
		room[i].displayRoomInfo();
		System.out.print("\n\n");
	}	
}
}





  
   
   
   
   
   
   
   
   
   
   
   

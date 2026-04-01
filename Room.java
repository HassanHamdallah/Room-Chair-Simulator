/*
 Name : Hassan Khaled 
 Id : 1220438
 Section : 2
 Lab Section : 2 
 */
package Assignment2;
public class Room {
    private int number ;
    private double length ;
    private double width ;
    private Chair [] chairs ;
    public Room (int number , double length , double width ,Chair[] chairs){
        this.number = number ;
        this.length = length ;
        this.width = width;
        this.chairs = chairs  ;

    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public Chair[] getChairs() {
        return chairs;
    }

    public void setChairs(Chair[] chairs) {
        this.chairs = chairs;
    }

    public void displayRoomInfo( ) {
        System.out.print("  "+this.number+"      ");
        System.out.printf("%.2f    ",this.length);
        System.out.printf("%.2f    ",this.width);
        System.out.print("     "+this.chairs.length+"        ");
        int countRed = 0 , countYellow = 0 , countWhite = 0 ;
        for(int i = 0 ; i < this.chairs.length ; i++){
            if (chairs[i].getColor().equals("red")) {
                countRed ++ ;
            } else if (chairs[i].getColor().equals("yellow")) {
                countYellow ++ ;
            }
            else if (chairs[i].getColor().equals("white")){
                countWhite ++ ;
            }
        }
        System.out.print(" "+countRed+"     ");
        System.out.print("  "+countYellow+"      ");
        System.out.print("  "+countWhite);

    }

}

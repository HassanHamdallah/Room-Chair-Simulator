/*
 Name : Hassan Khaled 
 Id : 1220438
 Section : 2
 Lab Section : 2 
 */
package Assignment2;
import java.util.Date ;
public class Chair {
    private double weight  ;
    private double distanceFromFrontWall ;
    private String color  ;
    private Date dateManufactured ;
    public Chair(double weight , double distanceFromFrontWall , String color ,Date dateManufactured ){
        this.distanceFromFrontWall = distanceFromFrontWall ;
        this.color = color ;
    }
    public Chair(){
        this(5.5 ,0,null,new Date(110,9,10));
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setDistanceFromFrontWall(double distanceFromFrontWall) {
        this.distanceFromFrontWall = distanceFromFrontWall;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setDateManufactured(Date dateManufactured) {
        this.dateManufactured = dateManufactured;
    }

    public double getWeight() {
        return weight;
    }

    public double getDistanceFromFrontWall() {
        return distanceFromFrontWall;
    }

    public String getColor() {
        return color;
    }

    public Date getDateManufactured() {
        return dateManufactured;
    }

    public void moveChairForward(double distance){
        this.distanceFromFrontWall = this.distanceFromFrontWall - distance;
    }

    public void moveChairBackward(double distance){
        this.distanceFromFrontWall = this.distanceFromFrontWall + distance;
    }

}

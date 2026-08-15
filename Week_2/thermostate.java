import java.util.*;
public class thermostate
{
    private String location;
    private int temprature;
    private static int activCount = 0; 
    private static int MAX = 30;
    private static int MIN = 16;

    thermostate(String location,int temperature)
    {
        this.location = location;
        this.temprature = temperature;
        activCount++;
      
        if(this.temprature < MIN)
        {
            raise();
        }
        else if(this.temprature > MAX)
        {
            lower();
        }
    }
    void raise()
    {
        temprature = temprature + 1;
        
    }
    void lower()
    {
        temprature = temprature - 1;
       
    }
    void gettemprature()
    {
        System.out.println("Current Temprature = " + temprature);
    }

    
    public static void main(String[] args)
    {
        thermostate t = new thermostate("living_room" , 15);
        t.gettemprature();
        thermostate a = new thermostate("bedroom_2" , 31);
        a.gettemprature();


    }
}
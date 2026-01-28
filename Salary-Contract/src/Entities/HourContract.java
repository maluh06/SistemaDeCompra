package Entities;
import java.util.Date;

public class HourContract {
    protected Date date;
    protected double valuePerHour;
    protected int hours;

    public double TotalValue(){
        return valuePerHour * hours;
    }

}

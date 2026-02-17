/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package q3;

/**
 *
 * @author Raquel Barros
 */
public sealed abstract class Clock permits BR, US {
    protected int hour;
    
    protected int minute;
    
    protected int second;

    /**
     * @return the hour
     */
    public int getHour() {
        return hour;
    }

    /**
     * @param hour the hour to set
     */
    public void setHour(int hour) {
        if (hour >= 24){
            this.hour = 24;
            return;
        }
        this.hour = hour;
    }

    /**
     * @return the minute
     */
    public int getMinute() {
        return minute;
    }

    /**
     * @param minute the minute to set
     */
    public void setMinute(int minute) {
        if (minute >= 60){
            this.minute = 60;
            return;
        }
        this.minute = minute;
    }

    /**
     * @return the second
     */
    public int getSecond() {
        return second;
    }

    /**
     * @param second the second to set
     */
    public void setSecond(int second) {
         if (second >= 60){
            this.second = 60;
            return;
         }
        this.second = second;
    }
    
    public String getTime(){
        return hour + ":" + minute + ":" + second;
    }
    abstract Clock convert(Clock clock);

}

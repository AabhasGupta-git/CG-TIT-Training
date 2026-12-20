/*4. Clock Angle Between Hour and Minute Hands
        Scenario
        At Heritage Clockmakers, apprentice Karan checks the accuracy of large lobby analog clocks by calculating the smaller angle in degrees between the hour hand and the minute hand at any given time (such as 3:30).
        Remember the minute hand moves 6 degrees per minute, while the hour hand moves 30 degrees per hour plus 0.5 degrees per minute. Report the smaller angle (0 to 180 degrees).
        1. Hand Positions: Hour angle = (hour % 12) * 30 + minute * 0.5; minute angle = minute * 6.
        2. Smaller Angle: Absolute difference between hands, subtracting from 360 if above 180.
        Problem Requirement
        Compute the smaller angle in degrees between the hour and minute hands for a given hour and minute.
        Sample Input


        Time: 3:30
        Sample Output


Smaller Hand Angle at 3:30 -> 75.0 degrees*/
import java.util.Scanner;
public class ClockAngle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Input Hour: ");
        int Hour = sc.nextInt();
        System.out.println("Input Minute: ");
        int minute = sc.nextInt();
        double HourAngle = (Hour%12)*30.0 + minute*0.5   ;
        double MinAngle = minute * 6.0 ;
        double angle = Math.abs(HourAngle - MinAngle);

                if (angle > 180.0) {
                    angle = 360.0 - angle;
                }
        System.out.println("Smaller Hand Angle at: "+ Hour+":"+minute+ " "+ angle);
            }


            }


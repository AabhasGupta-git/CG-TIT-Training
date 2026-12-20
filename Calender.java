/*3.Calendar Next-Day Date Rollover Calculator
Scenario
Before sending scheduled reminder letters at Meridian Bank, clerk Vikram checks what tomorrow's exact
 calendar date will be from any given day, month,
and year—correctly rolling over 30-day months, 31-day months, leap-year February (29 days vs 28 days),
 and December 31 into January 1 of the next year.
Compute tomorrow's exact date starting from 28-02-2024 and verify it rolls smoothly to 29-02-2024.
1. Month Length Rule: Handle 31-day months, 30-day months, and leap-aware February.
2. Year Rollover: December 31 moves to 01-01 of (year + 1).
Problem Requirement
Calculate the exact next calendar date accounting for month lengths, leap years, and year rollover.
Sample Input
Current Date: 28-02-2024
Sample Output
Next Date: 29-02-2024
 */
import java.util.Scanner;
public class Calender {
public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int day = sc.nextInt();
    int month = sc.nextInt();
    int year = sc.nextInt();
    int daysInMonth ;
    if(day==31 && month ==12) {
        day = 01;
        month = 01;
        year++;
    }
    else{
    boolean isleap = false;
        if(year % 400==0 || (year % 4 ==0 && year % 100 != 0)){
        isleap =true;}
            if(month==2){
                if(isleap){
                   daysInMonth =29;
                   if(day>0&&day<daysInMonth){
                    day++;}
                   else if(day==daysInMonth){
                    day=01;
                    month++;}}

                else if(!isleap){
                    daysInMonth=28;
                    if(day>0&&day<daysInMonth){
                    day++;

                    }
                    else if(day==daysInMonth){
                    day=01;
                    month++;

                }}}
    else if(month==4||month==9||month==6||month==11){
        daysInMonth=30;
        if(day>0&&day<daysInMonth){
            day++;
        }
        else if(day==daysInMonth){
            day=01;
            month++;
        }
    }
    else if(month==1||month==3||month==5||month==7||month==8||month==10||month==12){
        daysInMonth=31;
        if(day>0&&day<daysInMonth){
            day++;
        }
        else if(day==daysInMonth){
            day=01;
            month++;

        }}}
    System.out.println(day+"-"+month+"-"+year);
}}








/*9. Smart Thermostat Seasonal Energy Mode Selector
Scenario
At GreenTower Offices, the facility panel selects an air-conditioning mode from season ('S' Summer, 'W' Winter) and current room temperature in Celsius. In Summer: >28 C triggers 'High Cool', 23-28 C triggers 'Eco Cool', <23 C triggers 'Fan Only'.
In Winter: <16 C triggers 'High Heat', 16-22 C triggers 'Eco Heat', >22 C triggers 'Fan Only'.
Determine the active mode for Summer at 26 C and display recommended target temperature.
1. Season Choice: Branch cleanly on 'S' vs 'W'.
2. Temp Thresholds: Apply matching cooling/heating bands and display active mode.
Problem Requirement
Select the thermostat operating mode from season letter and indoor temperature.
Sample Input
Season: 'S' (Summer) | Room Temp: 26 C
Sample Output
Season: Summer | Temp: 26 C -> Mode: Eco Cool*/

import java.util.Scanner;
public class SeasonalEnergyModeSelector {
    static void Season(char currentseason, int temperature) {
        String recommandation="";
        String season = "";
        switch (currentseason) {
            case 'S': {
                season = "Summer";
                if (temperature > 28) {
                    recommandation = "High cool";break;
                } else if (temperature >= 23 && temperature <= 28) {
                    recommandation = "Eco cool";break;
                } else if (temperature < 23) {
                    recommandation = "Fan only";break;
                }
            }
            case 'W': {
                season ="winter";
                if (temperature < 16) {
                    recommandation = "High heat";
                    break;
                }
                else if (temperature >= 16 && temperature <= 22)
                {
                    recommandation = "Eco heat";break;
                }
                else
                {
                    recommandation = "Fan only";break;
                }
            }
        }
        System.out.println("season: " +  season);
        System.out.println("Temperature: " + temperature + "Mode--->" + recommandation);
}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input Season(S/W): ");
        char currentseason = sc.next().charAt(0);
        System.out.println("Input Temperature in celcius: ");
        int temperature = sc.nextInt();
        Season(currentseason,temperature);
        }
    }


/*2. Freight Cargo Multi-Zone Distance and Hazard Tariff
Scenario
At Continental Haulage, dispatchers price shipments using destination zone ('N' = North Rs 12/kg, 'S' = South Rs 15/kg, 'E' = East Rs 18/kg, 'W' = West Rs 14/kg).
Shipments weighing over 50 kg carry a 10% heavy-load handling fee, and hazardous cargo adds a flat Rs 500.00 safety escort surcharge. Finally, priority overnight
service multiplies the combined charge by 1.25.
Calculate the full tariff for a 60 kg hazardous priority shipment heading to Zone 'E'.
1. Zone Base: Multiply weight by zone rate (N:12, S:15, E:18, W:14).
2. Surcharges: Add 10% of base if weight > 50 kg, then add Rs 500.00 if hazardous.
3. Priority Multiplier: Multiply combined total by 1.25 when overnight priority is selected.
Problem Requirement
Compute total freight charge combining zone rate, heavy-load fee, hazard escort fee, and priority multiplier.
Sample Input


Zone: 'E' | Weight: 60 kg | Hazardous: Yes | Priority: Yes
Sample Output


Zone Base Charge  : Rs 1080.00
Heavy Fee (10%)   : Rs 108.00
Hazard Escort Fee : Rs 500.00
Priority Total    : Rs 2110.00
*/

import java.util.Scanner;
public class FreightCargoMultiZoneDistance {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char zone = sc.next().charAt(0);
        int baseAmount;
        int weight =sc.nextInt();
        int heavyfee =0;
        boolean hazardous = sc.nextBoolean();
        boolean priority  = sc.nextBoolean();


        switch(zone){
            case 'E':
                baseAmount=18 * weight;
                if(weight>50){
                    heavyfee= baseAmount/10;
                    if(hazardous){
                        if(priority){
                            System.out.println("zoneBaseCharge: "+ baseAmount);
                            System.out.println("Heavyfee: "+ heavyfee);
                            System.out.println("Hazard Escort Fee: "+ 500);
                            System.out.println("priority Total: "+ (1.25*(baseAmount+heavyfee+500)));
                        }
                        else{
                            System.out.println("zoneBaseCharge: "+ baseAmount);
                            System.out.println("Heavyfee: "+ heavyfee);
                            System.out.println("Hazard Escort Fee: "+ 500);
                            System.out.println("priority Total: "+ (baseAmount+heavyfee+500));
                        }

                    }
                    else{
                        if(priority){
                            System.out.println("zoneBaseCharge: "+ baseAmount);
                            System.out.println("Heavyfee: "+ heavyfee);
                            System.out.println("Hazard Escort Fee: "+ 0);
                            System.out.println("priority Total: "+ (1.25*(baseAmount+heavyfee+500)));
                        }
                        else{
                            System.out.println("zoneBaseCharge: "+ baseAmount);
                            System.out.println("Heavyfee: "+ heavyfee);
                            System.out.println("Hazard Escort Fee: "+ 0);
                            System.out.println("priority Total: "+ (baseAmount+heavyfee+500));
                        }

                    }
                }
                else{
                    System.out.println("zoneBaseCharge: "+ baseAmount);
                    System.out.println("Heavyfee: "+ heavyfee);
                    System.out.println("Hazard Escort Fee: "+ 500);
                    System.out.println("priority Total: "+ (1.25*(baseAmount+heavyfee+500)));

                }


                break;
            case 'W':
                baseAmount =14 * weight;
                if(weight>50){
                    heavyfee= baseAmount/10;
                    if(hazardous){
                        if(priority){
                            System.out.println("zoneBaseCharge: "+ baseAmount);
                            System.out.println("Heavyfee: "+ heavyfee);
                            System.out.println("Hazard Escort Fee: "+ 500);
                            System.out.println("priority Total: "+ (1.25*(baseAmount+heavyfee+500)));
                        }
                        else{
                            System.out.println("zoneBaseCharge: "+ baseAmount);
                            System.out.println("Heavyfee: "+ heavyfee);
                            System.out.println("Hazard Escort Fee: "+ 500);
                            System.out.println("priority Total: "+ (baseAmount+heavyfee+500));
                        }

                    }
                    else{
                        if(priority){
                            System.out.println("zoneBaseCharge: "+ baseAmount);
                            System.out.println("Heavyfee: "+ heavyfee);
                            System.out.println("Hazard Escort Fee: "+ 0);
                            System.out.println("priority Total: "+ (1.25*(baseAmount+heavyfee+500)));
                        }
                        else{
                            System.out.println("zoneBaseCharge: "+ baseAmount);
                            System.out.println("Heavyfee: "+ heavyfee);
                            System.out.println("Hazard Escort Fee: "+ 0);
                            System.out.println("priority Total: "+ (baseAmount+heavyfee+500));
                        }

                    }
                }
                else{
                    System.out.println("zoneBaseCharge: "+ baseAmount);
                    System.out.println("Heavyfee: "+ heavyfee);
                    System.out.println("Hazard Escort Fee: "+ 500);
                    System.out.println("priority Total: "+ (1.25*(baseAmount+heavyfee+500)));

                }

                break;
            case 'N':
                baseAmount =12 * weight;
                if(weight>50){
                    heavyfee= baseAmount/10;
                    if(hazardous){
                        if(priority){
                            System.out.println("zoneBaseCharge: "+ baseAmount);
                            System.out.println("Heavyfee: "+ heavyfee);
                            System.out.println("Hazard Escort Fee: "+ 500);
                            System.out.println("priority Total: "+ (1.25*(baseAmount+heavyfee+500)));
                        }
                        else{
                            System.out.println("zoneBaseCharge: "+ baseAmount);
                            System.out.println("Heavyfee: "+ heavyfee);
                            System.out.println("Hazard Escort Fee: "+ 500);
                            System.out.println("priority Total: "+ (baseAmount+heavyfee+500));
                        }

                    }
                    else{
                        if(priority){
                            System.out.println("zoneBaseCharge: "+ baseAmount);
                            System.out.println("Heavyfee: "+ heavyfee);
                            System.out.println("Hazard Escort Fee: "+ 0);
                            System.out.println("priority Total: "+ (1.25*(baseAmount+heavyfee+500)));
                        }
                        else{
                            System.out.println("zoneBaseCharge: "+ baseAmount);
                            System.out.println("Heavyfee: "+ heavyfee);
                            System.out.println("Hazard Escort Fee: "+ 0);
                            System.out.println("priority Total: "+ (baseAmount+heavyfee+500));
                        }

                    }
                }
                else{
                    System.out.println("zoneBaseCharge: "+ baseAmount);
                    System.out.println("Heavyfee: "+ heavyfee);
                    System.out.println("Hazard Escort Fee: "+ 500);
                    System.out.println("priority Total: "+ (1.25*(baseAmount+heavyfee+500)));

                }

                break;
            case 'S':
                baseAmount =15 * weight;
                if(weight>50){
                    heavyfee= baseAmount/10;
                    if(hazardous){
                        if(priority){
                            System.out.println("zoneBaseCharge: "+ baseAmount);
                            System.out.println("Heavyfee: "+ heavyfee);
                            System.out.println("Hazard Escort Fee: "+ 500);
                            System.out.println("priority Total: "+ (1.25*(baseAmount+heavyfee+500)));
                        }
                        else{
                            System.out.println("zoneBaseCharge: "+ baseAmount);
                            System.out.println("Heavyfee: "+ heavyfee);
                            System.out.println("Hazard Escort Fee: "+ 500);
                            System.out.println("priority Total: "+ (baseAmount+heavyfee+500));
                        }

                    }
                    else{
                        if(priority){
                            System.out.println("zoneBaseCharge: "+ baseAmount);
                            System.out.println("Heavyfee: "+ heavyfee);
                            System.out.println("Hazard Escort Fee: "+ 0);
                            System.out.println("priority Total: "+ (1.25*(baseAmount+heavyfee+500)));
                        }
                        else{
                            System.out.println("zoneBaseCharge: "+ baseAmount);
                            System.out.println("Heavyfee: "+ heavyfee);
                            System.out.println("Hazard Escort Fee: "+ 0);
                            System.out.println("priority Total: "+ (baseAmount+heavyfee+500));
                        }

                    }
                }
                else{
                    System.out.println("zoneBaseCharge: "+ baseAmount);
                    System.out.println("Heavyfee: "+ heavyfee);
                    System.out.println("Hazard Escort Fee: "+ 500);
                    System.out.println("priority Total: "+ (1.25*(baseAmount+heavyfee+500)));

                }
                break;


        }



    }
}

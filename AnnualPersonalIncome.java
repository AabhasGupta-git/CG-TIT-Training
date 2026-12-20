/*1.Annual Personal Income Tax Progressive Slab Calculator
Scenario
At Summit Advisory, tax consultant Priya prepares quick annual tax estimates for salaried clients. Under a four-band progressive schedule, income up to Rs 300000 is tax-free (0%), income between Rs 300001 and Rs 700000 pays 5%, income between Rs 700001 and Rs 1200000 pays 10%, and every Rupee above Rs 1200000 pays 15%. A 4% health-and-education cess applies on top of the calculated base tax.
Compute the exact base tax, 4% cess, total annual tax, and net take-home income for a client earning Rs 1400000.00.
1. Progressive Bands: 0-3L @ 0%, 3L-7L @ 5%, 7L-12L @ 10%, >12L @ 15%.
2. Cess: Add 4% cess on the computed base tax.
3. Report: Print base tax, cess, total tax, and net take-home income.
Problem Requirement
Calculate progressive income tax across four slabs, add 4% cess, and report net annual take-home pay.
Sample Input
Annual Taxable Income: Rs 1400000.00
Sample Output
Base Tax       : Rs 100000.00
Cess (4%)      : Rs 4000.00
Total Tax      : Rs 104000.00
Net Take-Home  : Rs 1296000.00
*/

import java.util.Scanner;
public class AnnualPersonalIncome {
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int AnnualIncome = sc.nextInt();
        int TaxOnIncome ;
        int BaseTax= 0;
        int Cess=0;
        int TotalTax=0;
        int NetTakeHome=0;
        if(AnnualIncome>1200000){
            TaxOnIncome = AnnualIncome-1200000;
            BaseTax = (15*TaxOnIncome)/100;
            TaxOnIncome=1200000-700000;
            BaseTax+=(10*TaxOnIncome)/100;
            TaxOnIncome=700000-300000;
            BaseTax+=(5*TaxOnIncome)/100;
            Cess =(4* BaseTax)/100;
            TotalTax=BaseTax+Cess;
            NetTakeHome=AnnualIncome-TotalTax;
            System.out.println("Base Tax: "+ BaseTax);
            System.out.println("Cess: "+Cess);
            System.out.println("TotalTax: "+TotalTax);
            System.out.println("Net Take-Home: "+ NetTakeHome);
        }
        else if(AnnualIncome>700000 && AnnualIncome<=1200000){

            TaxOnIncome=AnnualIncome-700000;
            BaseTax+=(10*TaxOnIncome)/100;
            TaxOnIncome=700000-300000;
            BaseTax+=(5*TaxOnIncome)/100;
            Cess =(4* BaseTax)/100;
            TotalTax=BaseTax+Cess;
            NetTakeHome=AnnualIncome-TotalTax;
            System.out.println("Base Tax: "+ BaseTax);
            System.out.println("Cess: "+Cess);
            System.out.println("TotalTax: "+TotalTax);
            System.out.println("Net Take-Home: "+ NetTakeHome);
        }
        else if(AnnualIncome>300000 && AnnualIncome<=700000) {
            TaxOnIncome = AnnualIncome - 300000;
            BaseTax += (5 * TaxOnIncome) / 100;
            Cess = (4 * BaseTax) / 100;
            TotalTax = BaseTax + Cess;
            NetTakeHome = AnnualIncome - TotalTax;
            System.out.println("Base Tax: " + BaseTax);
            System.out.println("Cess: " + Cess);
            System.out.println("TotalTax: " + TotalTax);
            System.out.println("Net Take-Home: " + NetTakeHome);
        }
        else {
            NetTakeHome=AnnualIncome-TotalTax;
            System.out.println("Base Tax: "+ BaseTax);
            System.out.println("Cess: "+Cess);
            System.out.println("TotalTax: "+TotalTax);
            System.out.println("Net Take-Home: "+ NetTakeHome);
        }

    }

}


/*2. Grid 90-Degree Clockwise Floor Plan Rotator
Scenario
Architect Diya rotates a 3-by-3 floor-plan grid ([[1,2,3],[4,5,6],[7,8,9]]) exactly 90 degrees clockwise so the top entrance faces right instead.
Swap row and column positions, then reverse every row left-to-right to achieve the crisp 90-degree clockwise rotation in place.
1. Two-Step Rotation: First flip across main diagonal, then reverse each row left to right.
2. Print: Display all 3 rotated rows.
Problem Requirement
Rotate a 3-by-3 square grid 90 degrees clockwise in place and print the rotated rows.
Sample Input


Original: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Sample Output



Rotated 90 Clockwise:[7, 4, 1][8, 5, 2][9, 6, 3]
*/
import java.util.Scanner;
public class RotatateMatirx {
    static void Rotate90degree(int[][] arr, int n){

        for(int j =0;j<n;j++){

           for(int i =n-1;i>=0;i--){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            int n = 3;
            int[][] arr = new int[n][n];       
            System.out.println("Enter 9 elements:");
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    arr[i][j] = sc.nextInt();
                }
            }
            Rotate90degree(arr, n);
      sc.close();

       


        }
    }


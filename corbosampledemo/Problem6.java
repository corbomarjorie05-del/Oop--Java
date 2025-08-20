/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package corbosampledemo;

import static java.util.EnumSet.range;
import java.util.Scanner;

/**
 *
 * @author User
 */
public class Problem6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter range: ");
        int range = sc.nextInt();
        sc.close();
        
        for (int i = 1; i <= range; i++) {
            for (int j = 1; j <= range; j++) {
                System.out.println(i * j + " ");
            }
               System.out.println();
               
          }
       }
    }
    


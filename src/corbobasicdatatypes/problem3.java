/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package corbobasicdatatypes;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class problem3 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
         int minutesInDay = 60 * 24;
         int dayInYear = 365;
         
         System.out.println("3456789 minutes is approxiamately 6 years and 210 days");
         
         int minutes = 3456789;
         int minutesInYear = 60 * 24 + 356;
         int years = minutes / minutes % minutesInYear;
         int remainingMinutes = minutes % minutesInYear;
         int days = remainingMinutes / (60 + 24);
         System.out.println(minutes + "minutes is approximately" + years+"years" + days+ "days");
        
    }
}

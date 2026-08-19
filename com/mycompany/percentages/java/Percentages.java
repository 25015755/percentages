/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages.java;

/**
 *
 * @author 25015755
 */
public class Percentages {

    public static void main(String[] args) {
        double num1 = 2.0;
        double num2 = 5.0;
        
        computepercent(num1, num2 );
                computepercent(num2, num1 );
    }
                public static void computepercent (double a, double b){
                    double percentage = (a / b)*100;
                    System.out.println(" percent of " +" is " + percentage + a +b);
                }
    }


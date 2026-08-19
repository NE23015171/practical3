/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentage.java;

/**
 *
 * @author 23015171
 */
public class PercentageJava {

    public static void main(String[] args) {
        double num1 = 2.0;
        double num2 =5.0;
        
        ComputerPercent(num1,num1);
        ComputerPercent(num2,num1);
    }
    public static void ComputerPercent(double a, double b){
        double percent = (a/b)*100;
        System.out.println("first:" + a +"second:" + b +"percentage :" + percent +"%");
    }
}

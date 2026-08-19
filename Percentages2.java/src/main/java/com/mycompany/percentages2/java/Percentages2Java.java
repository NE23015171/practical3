/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages2.java;

/**
 *
 * @author 23015171
 */
import java.util.Scanner;

public class Percentages2Java {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System .out.print("Enter first number : ");
        double num1 = input.nextDouble();
        
        System.out.print("Enter secoind number :");
        Double num2 = input.nextDouble();
        
        ComputerPercent(num1,num2);
        ComputerPercent(num2,num1);
        
        input.close();
    }
    public static void ComputerPercent(double a , double b ){
        double percent = (a/b)*100;
        System.out.print("first : " +a+"Second : " + b + ",percentage" + percent+ "%");
        
    }
}

package org.example;
import java.sql.SQLOutput;
import java.util.Scanner;

public class TemperatureAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String day1Temp = "";
        String day2Temp = "";
        String day3Temp = "";

        System.out.print("Enter Day 1 High Temperature (e.g., 28.5): ");
        day1Temp = sc.nextLine();

        System.out.print("Enter Day 2 High Temperature (e.g., 28.5): ");
        day2Temp = sc.nextLine();

        System.out.print("Enter Day 3 High Temperature (e.g., 28.5): ");
        day3Temp = sc.nextLine();

        double day1TempPrimitive = 0.0;
        double day2TempPrimitive = 0.0;
        double day3TempPrimitive = 0.0;

        try{
            day1TempPrimitive = Double.parseDouble(day1Temp);
        } catch (NumberFormatException e) {
            System.err.println("Error: Invalid input for Day 1 temperature. Please enter a numerical value. (Using default 0.0.)");
        }

        try{
            day2TempPrimitive = Double.parseDouble(day2Temp);
        } catch (NumberFormatException e) {
            System.err.println("Error: Invalid input for Day 2 temperature. Please enter a numerical value. (Using default 0.0.)");
        }


        System.out.println("\n--- Temperature Analysis ---");
        System.out.println("Parsed Day 1 Temp (primitive double): " + day1TempPrimitive);
        System.out.println("Parsed Day 2 Temp (primitive double): " + day2TempPrimitive);

        Double day1TempWrapper = Double.valueOf(day1TempPrimitive);
        Double day2TempWrapper = Double.valueOf(day2TempPrimitive);

        int comparisonResult = day1TempWrapper.compareTo(day2TempWrapper);
        if(comparisonResult < 0) {
            System.out.println("Day 1 ("+day1TempPrimitive+" °C) was cooler than Day 2 ("+day2TempPrimitive + " °C).");
        }else if (comparisonResult > 0){
            System.out.println("Day 1 ("+day1TempPrimitive+" °C) was warmer than Day 2 ("+day2TempPrimitive + " °C).");
        }else{
            System.out.println("Day 1 ("+day1TempPrimitive+" °C) was the same temperature as Day 2 ("+day2TempPrimitive + " °C).");
        }

        float day1TempFloat = day1TempWrapper.floatValue();
        int day2TempInt = day2TempWrapper.intValue();

        System.out.println("\nExtracted Day 1 Temp (primitive float from Double wrapper):" + day1TempFloat);
        System.out.println("Extracted Day 2 Temp (primitive int from Double wrapper, truncated): " + day2TempInt);

        try{
            day3TempPrimitive = Double.parseDouble(day3Temp);
        }catch(NumberFormatException e){
            System.err.println("Error: Invalid input for Day 3 temperature. Please enter a numerical value. (Using default 0.0.)");
        }

        Double day3TempWrapper = Double.valueOf(day3TempPrimitive);

        double maxTemp = Math.max(day1TempPrimitive, Math.max(day2TempPrimitive, day3TempPrimitive));

        System.out.println("\nThe highest temperature ever recorded was: "+maxTemp + "°C");
    }
}
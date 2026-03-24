package com.example;

public class Solution {
   public static void task01() {
        String numStr = "35a";
        try {
            int num = Integer.parseInt(numStr);
        } catch (NumberFormatException e) {
            System.err.println("Hiba! A szám formátuma nem megfelelő!");
            System.err.println(e.getMessage());
            e.printStackTrace();
            
        }       
    }
}

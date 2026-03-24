package com.example;

import java.util.Scanner;

public class Cal {
    int num;
    public void input(){
        System.out.print("Szám: ");
        try(Scanner sc = new Scanner(System.in)){
            String numStr = sc.nextLine();
            num = Integer.parseInt(numStr);
            if (num <= 0) {
                throw new RosszSzamException();
            }
        }
    }
    public void print(){}
}

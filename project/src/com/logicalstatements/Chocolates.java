package com.logicalstatements;

public class Chocolates {

	public static void main(String[] args) {
		int chocolatesBought = 5;
        int freeChocolates = 3;
        int wrapper=2;
        int wrappersneeded=4;
        int totalChocolates = chocolatesBought + freeChocolates;

        int wrappers = wrapper+totalChocolates;
        int extraChocolates = 0;

        
        while (wrappers >= wrappersneeded) {
            int newchocolates = wrappers / wrappersneeded;
            extraChocolates += newchocolates;
            wrappers = wrappers % wrappersneeded + newchocolates; 
        }

        int finalTotal = totalChocolates + extraChocolates;

        System.out.println("Final total chocolates: " + finalTotal);

	}

}

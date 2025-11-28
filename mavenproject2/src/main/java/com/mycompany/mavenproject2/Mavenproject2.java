/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject2;

/**
 *
 * @author Bryan
 */
import java.util.Scanner;
 
 
public class Mavenproject2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String customerName = sc.nextLine();
        char again = 'Y';
 
        String[] mealItems = {"Burger", "Spaghetti", "Fried Chicken", "Rice Meal", "Pizza Slice"};
        double[] mealPrices = {50, 60, 75, 40, 55};
 
        String[] drinkItems = {"Softdrink", "Iced Tea", "Coffee", "Milk Tea", "Bottled Water"};
        double[] drinkPrices = {20, 25, 30, 45, 15};
 
        String[] snackItems = {"Fries", "Hotdog", "Nachos", "Sandwich", "Chips"};
        double[] snackPrices = {30, 35, 40, 25, 20};
 
        String[] dessertItems = {"Ice Cream", "Cake", "Donut", "Halo-Halo", "Brownies"};
        double[] dessertPrices = {40, 45, 30, 55, 35};
 
        do {
            System.out.println("\nWelcome, " + customerName + "!");
            System.out.println("Please choose a category:");
            System.out.println("1 - Meals");
            System.out.println("2 - Drinks");
            System.out.println("3 - Snacks");
            System.out.println("4 - Desserts");
            System.out.print("Your choice: ");
            int categoryChoice = sc.nextInt();
 
            double price = 0;
            int itemChoice, quantity;
 
            if (categoryChoice == 1) {
                System.out.println("\nMeals:");
                for (int i = 0; i < mealItems.length; i++) {
                    System.out.println((i + 1) + " - " + mealItems[i] + " (" + mealPrices[i] + ")");
                }
                System.out.print("Choose your item: ");
                itemChoice = sc.nextInt();
                if (itemChoice >= 1 && itemChoice <= mealItems.length) {
                    price = mealPrices[itemChoice - 1];
                } else {
                    System.out.println("Invalid choice.");
                    continue;
                }
            } else if (categoryChoice == 2) {
                System.out.println("\nDrinks:");
                for (int i = 0; i < drinkItems.length; i++) {
                    System.out.println((i + 1) + " - " + drinkItems[i] + " (" + drinkPrices[i] + ")");
                }
                System.out.print("Choose your item: ");
                itemChoice = sc.nextInt();
                if (itemChoice >= 1 && itemChoice <= drinkItems.length) {
                    price = drinkPrices[itemChoice - 1];
                } else {
                    System.out.println("Invalid choice.");
                    continue;
                }
            } else if (categoryChoice == 3) {
                System.out.println("\nSnacks:");
                for (int i = 0; i < snackItems.length; i++) {
                    System.out.println((i + 1) + " - " + snackItems[i] + " (" + snackPrices[i] + ")");
                }
                System.out.print("Choose your item: ");
                itemChoice = sc.nextInt();
                if (itemChoice >= 1 && itemChoice <= snackItems.length) {
                    price = snackPrices[itemChoice - 1];
                } else {
                    System.out.println("Invalid choice.");
                    continue;
                }
            } else if (categoryChoice == 4) {
                System.out.println("\nDesserts:");
                for (int i = 0; i < dessertItems.length; i++) {
                    System.out.println((i + 1) + " - " + dessertItems[i] + " (" + dessertPrices[i] + ")");
                }
                System.out.print("Choose your item: ");
                itemChoice = sc.nextInt();
                if (itemChoice >= 1 && itemChoice <= dessertItems.length) {
                    price = dessertPrices[itemChoice - 1];
                } else {
                    System.out.println("Invalid choice.");
                    continue;
                }
            } else {
                System.out.println("Invalid category!");
                continue;
            }
 
            System.out.print("\nEnter quantity: ");
            quantity = sc.nextInt();
            double total = price * quantity;
            System.out.println("\nOrder Summary for: " + customerName);
            System.out.println("Total Price: " + total);
            System.out.println("Thank you for ordering!");
            System.out.print("\nDo you want to order again? (Y/N): ");
            again = sc.next().charAt(0);
        } while (again == 'Y' || again == 'y');
 
        System.out.println("\nThank you! Come again!");
    }
}

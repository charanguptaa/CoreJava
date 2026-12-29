
package com.assignments;

import java.util.Scanner;

public class Resturant {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double vegTotalBill = 0;
        double nonVegTotalBill = 0;
        double totalBill = 0;

        String yn = "";

        System.out.println("Welcome to My Restaurant");

        do {

            System.out.println("\nSelect Food Category");
            System.out.println(" Veg");
            System.out.println(" Non-Veg");

            String category = sc.next().toLowerCase();

            switch (category) {

                case "veg" -> {

                    String vgc = "";

                    do {

                        System.out.println("\nVegetarian Menu");
                        System.out.println("vb - Veg Biryani - Rs.170");
                        System.out.println("pb - Paneer Biryani - Rs.200");
                        System.out.println("cb - Cashew Biryani - Rs.220");
                        System.out.println("mb - Mushroom Biryani - Rs.190");

                        System.out.println("Enter a Veg Item:");
                        String vegItem = sc.next().toLowerCase();

                        double vegPrice = 0;
                        String itemName = "";

                        switch (vegItem) {

                            case "vb" -> {
                            	vegPrice = 170;
                                itemName = "Veg Biryani";
                            }

                            case "pb" -> {
                            	vegPrice = 200;
                                itemName = "Paneer Biryani";
                            }

                            case "cb" -> {
                            	vegPrice = 220;
                                itemName = "Cashew Biryani";
                            }

                            case "mb" -> {
                            	vegPrice = 190;
                                itemName = "Mushroom Biryani";
                            }

                            default -> System.out.println(
                                "Entered item is not available"
                            );
                        }

                        if (vegPrice > 0) {

                            System.out.println("Enter Quantity:");
                            int quantity = sc.nextInt();

                            if (quantity > 0) {

                                double itemTotal = vegPrice * quantity;

                                vegTotalBill += itemTotal;

                                System.out.println("Item Name: " + itemName);
                                System.out.println("Price: " + vegPrice);
                                System.out.println("Quantity: " + quantity);
                                System.out.println("Total Price: " + itemTotal);

                            } else {
                                System.out.println("Invalid Quantity");
                            }
                        }

                        System.out.println(
                            "Do you want to continue with Veg items? Y/N"
                        );

                        vgc = sc.next();

                    } while (vgc.equalsIgnoreCase("y"));

                    System.out.println("Total Veg Bill: " + vegTotalBill);

                    System.out.println(
                        "Do you want to continue with another category? Y/N"
                    );

                    yn = sc.next();
                }

                case "non-veg" -> {

                    String nvgc = "";

                    do {

                        System.out.println("\nNon-Vegetarian Menu");
                        System.out.println("cb - Chicken Biryani - Rs.300");
                        System.out.println("mb - Mutton Biryani - Rs.350");
                        System.out.println("eb - Egg Biryani - Rs.180");
                        System.out.println("pb - Prawns Biryani - Rs.320");
                        System.out.println("fb - Fish Biryani - Rs.280");

                        System.out.println("Enter a Non-Veg Item:");
                        String nvgItem = sc.next().toLowerCase();

                        double price = 0;
                        String itemName = "";

                        switch (nvgItem) {

                            case "cb" -> {
                                price = 300;
                                itemName = "Chicken Biryani";
                            }

                            case "mb" -> {
                                price = 350;
                                itemName = "Mutton Biryani";
                            }

                            case "eb" -> {
                                price = 180;
                                itemName = "Egg Biryani";
                            }

                            case "pb" -> {
                                price = 320;
                                itemName = "Prawns Biryani";
                            }

                            case "fb" -> {
                                price = 280;
                                itemName = "Fish Biryani";
                            }

                            default -> System.out.println(
                                "Entered item is not available"
                            );
                        }

                        if (price > 0) {

                            System.out.println("Enter Quantity:");
                            int quantity = sc.nextInt();

                            if (quantity > 0) {

                                double itemTotal = price * quantity;

                                nonVegTotalBill += itemTotal;

                                System.out.println("Item Name: " + itemName);
                                System.out.println("Price: " + price);
                                System.out.println("Quantity: " + quantity);
                                System.out.println("Total Price: " + itemTotal);

                            } else {
                                System.out.println("Invalid Quantity");
                            }
                        }

                        System.out.println(
                            "Do you want to continue with Non-Veg items? Y/N"
                        );

                        nvgc = sc.next();

                    } while (nvgc.equalsIgnoreCase("y"));

                    System.out.println(
                        "Total Non-Veg Bill: " + nonVegTotalBill
                    );

                    System.out.println(
                        "Do you want to continue with another category? Y/N"
                    );

                    yn = sc.next();
                }

                default -> {

                    System.out.println("Entered category is not available");

                    System.out.println(
                        "Do you want to continue? Y/N"
                    );

                    yn = sc.next();
                }
            }

        } while (yn.equalsIgnoreCase("y"));

        // Final Bill Calculation

        totalBill = vegTotalBill + nonVegTotalBill;

        System.out.println("\n========== FINAL BILL ==========");

        System.out.println("Total Veg Bill: Rs." + vegTotalBill);

        System.out.println("Total Non-Veg Bill: Rs." + nonVegTotalBill);

        System.out.println("--------------------------------");

        System.out.println("Total Bill: Rs." + totalBill);

        System.out.println("Thank You! Visit Again.");

        sc.close();
    }
}

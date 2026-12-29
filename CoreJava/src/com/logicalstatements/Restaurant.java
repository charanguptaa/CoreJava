package com.logicalstatements;

import java.util.Scanner;

public class Restaurant {

	public static void main(String[] args) {
		System.out.println("Welcome to my restaraunt	");

		Scanner sc = new Scanner(System.in);
		String yn="";
		
		double totalBill=0;
		double vegTotalBill = 0;
		double nonVegTotalBill = 0;
		double dessertsTotalBill = 0;
		double softDrinkTotalBill = 0;
		double gst=0;
		double finalBill=0;

		do {
			System.out.println("Enter a category");
			String category = sc.next();

		switch (category) {
		case "veg" -> {

			String vgc = "";
			do {
				System.out.println("Enter a veg Item");
				String vegItem = sc.next();
				switch (vegItem) {

				case "vb" -> {
					double vegBiryaniPrice = 170;
					System.out.println("Price of Veg Biryani is " + vegBiryaniPrice);
					vegTotalBill += vegBiryaniPrice;
				}
				case "pb" -> {
					double paneerBiryaniPrice = 200;
					System.out.println("Price of Paneer Biryani is " + paneerBiryaniPrice);
					vegTotalBill += paneerBiryaniPrice;
				}

				case "cb" -> {
					double cashewBiryaniPrice = 220;
					System.out.println("Price of Cashew Biryani is " + cashewBiryaniPrice);
					vegTotalBill += cashewBiryaniPrice;
				}

				case "mb" -> {
					double mushroomBiryaniPrice = 190;
					System.out.println("Price of Mushroom Biryani is " + mushroomBiryaniPrice);
					vegTotalBill += mushroomBiryaniPrice;
				}
				default -> System.out.println("Entered Item is not available");

				}
				System.out.println("Do you want to continue with veg items click Y for yes and N for no");
				vgc = sc.next();
			} while (vgc.equalsIgnoreCase("y"));
            totalBill+=vegTotalBill;

			System.out.println("Total Veg Bill " + vegTotalBill);
			System.out.println("**************************************");
			
			System.out.println("Do you want to continue whith another category");
			yn=sc.next();

		}

		case "non-veg" -> {

			String nvgc = "";
			do {
				System.out.println("Enter a non veg  item");
				String nvgItem = sc.next();
				switch (nvgItem) {
				case "cb" -> {
					double chickenBiryani = 300;
					System.out.println("Chicken Biryani " + chickenBiryani);
					nonVegTotalBill += chickenBiryani;
				}

				case "mb" -> {
					double muttonBiryani = 350;
					System.out.println("Mutton Biryani " + muttonBiryani);
					nonVegTotalBill += muttonBiryani;
				}

				case "eb" -> {
					double eggBiryani = 180;
					System.out.println("Egg Biryani " + eggBiryani);
					nonVegTotalBill += eggBiryani;
				}

				case "pb" -> {
					double prawnsBiryani = 320;
					System.out.println("Prawns Biryani " + prawnsBiryani);
					nonVegTotalBill += prawnsBiryani;
				}

				case "fb" -> {
					double fishBiryani = 280;
					System.out.println("Fish Biryani " + fishBiryani);
					nonVegTotalBill += fishBiryani;
				}
				default -> System.out.println("Entered item is not avialable");
				}
				
				System.out.println("Do you want to continue with non veg items click Y for yes and N for no");
				nvgc = sc.next();
			} while (nvgc.equalsIgnoreCase("y"));
            totalBill+=nonVegTotalBill;
			System.out.println("Total Non Veg Bill is " + nonVegTotalBill);
			System.out.println("*******************************");
			System.out.println("Do you want to continue whith another category");
			yn=sc.next();

		}
		case "desserts" -> {
			String d = "";
			do {
				System.out.println("Enter a dessert  item");
				String dessertItem = sc.next();
				switch (dessertItem) {

				case "ic" -> {
					double iceCream = 100;
					System.out.println("Ice Cream " + iceCream);
					dessertsTotalBill += iceCream;
				}

				case "gj" -> {
					double gulabJamun = 80;
					System.out.println("Gulab Jamun " + gulabJamun);
					dessertsTotalBill += gulabJamun;
				}

				case "cb" -> {
					double brownie = 120;
					System.out.println("Chocolate Brownie " + brownie);
					dessertsTotalBill += brownie;
				}

				case "rs" -> {
					double rasmalai = 100;
					System.out.println("Rasmalai " + rasmalai);
					dessertsTotalBill += rasmalai;
				}

				case "ks" -> {
					double kesari = 70;
					System.out.println("Kesari " + kesari);
					dessertsTotalBill += kesari;
				}
				default -> System.out.println("Enterd item is not avaialable");
				}

				System.out.println("Do you want to continue with desserts click Y for yes and N for no");
				d = sc.next();
			} while (d.equalsIgnoreCase("y"));
            totalBill+=dessertsTotalBill;

			System.out.println("Dessersts total bill is " + dessertsTotalBill);
			System.out.println("*******************************");
			
			System.out.println("Do you want to continue whith another category");
			yn=sc.next();
		}

		case "softdrinks" -> {
			String sd = "";
			do {
				System.out.println("Enter the soft drink");
				String softDrink = sc.next();
				switch (softDrink) {
				case "cc" -> {
					double cocaCola = 50;
					System.out.println("Coca Cola " + cocaCola);
					softDrinkTotalBill += cocaCola;
				}

				case "sp" -> {
					double sprite = 50;
					System.out.println("Sprite " + sprite);
					softDrinkTotalBill += sprite;
				}

				case "tu" -> {
					double ThumsUp = 50;
					System.out.println("ThumsUp " + ThumsUp);
					softDrinkTotalBill += ThumsUp;
				}

				case "pp" -> {
					double pepsi = 50;
					System.out.println("Pepsi " + pepsi);
					softDrinkTotalBill += pepsi;
				}

				case "mw" -> {
					double mountainDew = 60;
					System.out.println("Mountain Dew " + mountainDew);
					softDrinkTotalBill += mountainDew;
				}
				default -> System.out.println("enter soft deink is not avilable ");
				}

				System.out.println("Do you want to continue with soft drinks click Y for yes and N for no");
				sd = sc.next();
			} while (sd.equalsIgnoreCase("y"));
            totalBill+=softDrinkTotalBill;

			System.out.println("Soft Drinks Total bill "+softDrinkTotalBill);
			System.out.println("*******************************");
			
			

			System.out.println("Do you want to continue whith another category");
			yn=sc.next();
			
			System.out.println("*******************************");
			System.out.println("Total Veg Bill " + vegTotalBill);
			System.out.println("Total Non Veg Bill is " + nonVegTotalBill);
			System.out.println("Dessersts total bill is " + dessertsTotalBill);
			System.out.println("Soft Drinks Total bill "+softDrinkTotalBill);
			System.out.println("*******************************");
			System.out.println("Total bill : "+totalBill);
			gst=totalBill*0.18;
			System.out.println("GST :"+gst);
			finalBill=totalBill+gst;
			System.out.println("Total Bill with GST :"+finalBill);
			
		}
		
		default -> 	System.out.println("Entered category is not available");
		}
		
		}while(yn.equalsIgnoreCase("y"));
		sc.close();

	}

}

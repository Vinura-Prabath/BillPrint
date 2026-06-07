import java.util.*;
class BillPrint{
      public static void main(String args[]){
             Scanner input=new Scanner(System.in);
             

             System.out.println("==================================================================================================================");
             System.out.println(" __          __  __                                      _                  _ __  __            _");
             System.out.println(" \\ \\        / / |  |                                    | |                (_)  \\/  |          | |");
             System.out.println("  \\ \\  /\\  / /__|  |  ____ ___   _  __ ____   ___       | |_ ____           _| \\  / |  __ _ _ _| |_");
             System.out.println("   \\ \\/  \\/ / _  \\ |/  __/  _  \\| ' _ ' _  \\/  _ \\      | __/ _  \\         | | |\\/| |/  _' |  _|  _|");
             System.out.println("    \\  /\\  /   __/ |   (_| (_)  | |  | |  | |  __/      | || (_)  |        | | |  | |  (_| | | | |_");
             System.out.println("     \\/  \\/\\____|__|\\____\\_____/|_|  |_|  |_|\\___|      \\___\\____/         |_|_|  |_|\\__,__|_|  \\__|");
             System.out.println("\n");
             System.out.println("===================================================================================================================");

             System.out.println("\n");
             System.out.print("Enter Customer Phone Number -");
             String Number=input.next();
             System.out.print("Enter Customer Name         -");
             String Name=input.next();
             System.out.println("\n");
             System.out.println("=====================================================================================================================");

             System.out.println("\n");
             System.out.print("Basmathi Qyt(Kg)  -");
             int Basmathi=input.nextInt();
             double BasmathiPrice = 250.0;
             System.out.println("");

             System.out.print("Dhal Qyt(Kg)      -");
             int Dhal=input.nextInt();
             double dhalPrice = 180.0;
             System.out.println("");
             

             System.out.print("Sugar  Qyt(Kg)    -");
             int Sugar=input.nextInt();
             double sugarPrice = 150.0;
             System.out.println("");

             System.out.print("Higland  Qyt      -");
             int Higland=input.nextInt();
             double HighlandPrice = 1200.0;
             System.out.println("");

             System.out.print("Yoghurt  Qyt      -");
             int Youghurt=input.nextInt();
             double YoghurtPrice = 50.0;
             System.out.println("");

             System.out.print("Flour  Qyt(Kg)    -");
             int Flour=input.nextInt();
             double FlourPrice = 120.0;
             System.out.println("");

             System.out.print("Soap  Qyt         -");
             int Soap=input.nextInt();
             double SoapPrice = 160.0;
             System.out.println("\n");

             

             System.out.println("+----------------------------------------------------------------------------+");
             System.out.println("|              _   __  __          ______ _______                            |");
             System.out.println("|             (_) |  \\/  |   /\\   | __  \\__   __ |                           |");
             System.out.println("|              _  | \\  / |  /  \\  | |__) |  | |                              |");
             System.out.println("|             | | | |\\/| | / /\\ \\ |  _   /  | |                              |");
             System.out.println("|             | | | |  | |/ ____ \\| |  \\ \\  | |                              |");
             System.out.println("|             |_| |_|  |_/_/    \\_\\_|   \\_\\ |_|                              |");
             System.out.println("|                   225,Galle Road,Panadura.                                 |");
             System.out.println("|                                                                            |");
             System.out.println("+----------------------------------------------------------------------------+");
             System.out.printf("|                      # Tel   : %-44s| \n", Number);
             System.out.printf("|                      # Name  : %-44s| \n",Name);
                        
             double totalBasmathi = Basmathi * BasmathiPrice;
             double totalDhal = Dhal * dhalPrice;
             double totalSugar = Sugar * sugarPrice;
             double totalHighland = Higland * HighlandPrice;
             double totalYoghurt = Youghurt * YoghurtPrice;
             double totalFlour = Flour * FlourPrice;
             double totalSoap = Soap * SoapPrice;

             
             double subtotal = totalBasmathi + totalDhal + totalSugar + totalHighland + 
                               totalYoghurt + totalFlour + totalSoap;

             
             double discount = subtotal * 0.10;
             double price = subtotal - discount;
 
           
             System.out.println("+-----------------+-----------------+---------------------+------------------+");
             System.out.printf("| %-12s    | %10s      | %13s       | %12s     |\n", "", "Qty", "Unit Price", "Price");
             System.out.println("+-----------------+-----------------+---------------------+------------------+");
             System.out.printf("| %-12s    | %10d      | %13.1f       | %13.1f    |\n", "# Basmathi", Basmathi, BasmathiPrice, totalBasmathi);
             System.out.printf("| %-12s    | %10d      | %13.1f       | %13.1f    |\n", "# Dhal", Dhal, dhalPrice, totalDhal);
             System.out.printf("| %-12s    | %10d      | %13.1f       | %13.1f    |\n", "# Sugar", Sugar, sugarPrice, totalSugar);
             System.out.printf("| %-12s    | %10d      | %13.1f       | %13.1f    |\n", "# Highland", Higland, HighlandPrice, totalHighland);
             System.out.printf("| %-12s    | %10d      | %13.1f       | %13.1f    |\n", "# Yoghurt", Youghurt, YoghurtPrice, totalYoghurt);
             System.out.printf("| %-12s    | %10d      | %13.1f       | %13.1f    |\n", "# Flour", Flour, FlourPrice, totalFlour);
             System.out.printf("| %-12s    | %10d      | %13.1f       | %13.1f    |\n", "# Soap", Soap, SoapPrice, totalSoap);
             System.out.println("+-----------------+-----------------+---------------------+------------------+");

             System.out.printf("|                                   | %-20s| %13.1f    |\n", "Total", subtotal);
             System.out.println("|                                   +---------------------+------------------+");
             System.out.printf("|                                   | %-20s| %13.1f    |\n", "Discount (10%)", discount);
             System.out.println("|                                   +---------------------+------------------+");
             System.out.printf("|                                   | %-20s| %13.1f    |\n", "Price", price);
             System.out.println("+----------------------------------+----------------------+------------------+");
             
             
             System.out.print("\nEnter Customer given Amount - ");
             double cash = input.nextDouble();
             double change = cash - price;

           
             System.out.println("\n+-------------------------+-------------------------+");
             System.out.printf("| %-23s | %-23.1f |\n", "Net Amount", price);
             System.out.println("+-------------------------+-------------------------+");
             System.out.printf("| %-23s | %-23.1f |\n", "Cash", cash);
             System.out.println("+-------------------------+-------------------------+");
             System.out.printf("| %-23s | %-23.0f |\n", "Change", change);
             System.out.println("+-------------------------+-------------------------+");
             
             
             int balance = (int)change; 

			 int r5000 = balance / 5000;
			 balance %= 5000;

			 int r2000 = balance / 2000;
			 balance %= 2000;

			 int r1000 = balance / 1000;
			 balance %= 1000;
			
			 int r500 = balance / 500;
			 balance %= 500;
			
			 int r100 = balance / 100;
			 balance %= 100;
			
			 int r50 = balance / 50;
			 balance %= 50;
			
			 int r20 = balance / 20;
			 balance %= 20;
			
			 int r10 = balance / 10;
			 balance %= 10;
			
			 int r5 = balance / 5;
			 balance %= 5;
			
			 int r2 = balance / 2;
			 balance %= 2;
			
			 int r1 = balance / 1;
			 balance %= 1;
             
             int totalNotes = r5000 + r2000 + r1000 + r500 + r100 + r50 + r20;
             int totalCoins = r10 + r5 + r2 + r1;
             
            
             System.out.println("+-----------------------+-------+");
             System.out.println("|         Value         |   No  |");
             System.out.println("+-----------------------+-------+");
             System.out.printf("|        Rs.5000        |   %-3d |\n", r5000);
             System.out.println("+-----------------------+-------+");
             System.out.printf("|        Rs.2000        |   %-3d |\n", r2000);
             System.out.println("+-----------------------+-------+");
             System.out.printf("|        Rs.1000        |   %-3d |\n", r1000);
             System.out.println("+-----------------------+-------+");
             System.out.printf("|        Rs.500         |   %-3d |\n", r500);
             System.out.println("+-----------------------+-------+");
             System.out.printf("|        Rs.100         |   %-3d |\n", r100);
             System.out.println("+-----------------------+-------+");
             System.out.printf("|        Rs.50          |   %-3d |\n", r50);
             System.out.println("+-----------------------+-------+");
             System.out.printf("|        Rs.20          |   %-3d |\n", r20);
             System.out.println("+-----------------------+-------+");
             System.out.printf("|        Rs.10          |   %-3d |\n", r10);
             System.out.println("+-----------------------+-------+");
             System.out.printf("|        Rs.5           |   %-3d |\n", r5);
             System.out.println("+-----------------------+-------+");
             System.out.printf("|        Rs.2           |   %-3d |\n", r2);
             System.out.println("+-----------------------+-------+");
             System.out.printf("|        Rs.1           |   %-3d |\n", r1);
             System.out.println("+-----------------------+-------+");
             System.out.printf("|      No of Notes      |   %-3d |\n", totalNotes);
             System.out.println("+-----------------------+-------+");
             System.out.printf("|      No of Coins      |   %-3d |\n", totalCoins);
             System.out.println("+-----------------------+-------+");
            
            
             System.out.println("----------------------------------");
             System.out.println("  THANK YOU FOR SHOPPING WITH US  ");
             System.out.println("----------------------------------");
		}  
}

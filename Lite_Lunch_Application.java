import java.util.Scanner;

public class Lite_Lunch_Application {
    public static void main(String[] args){
        String option = "";
        
        //Outter do while loop to check the option based on users input if they want to continue the next order
        do{
            int orderNo = 0, quantity = 0;
            double price = 0.0, totalPrices = 0.0;
            String itemDetails = "", orderedItems = "";
            boolean freeCoffee = false, freeSoftDrink = false;
            
            System.out.println("\n\tWelcome to Lite Lunch Lounge Restaurant!!");
            
            //Inner do while loop to check the option based on users input if they want to continue order the next item
            do{
                //Call out the displayMenu() method
                displayMenu();
                //Call out the getOrderNo(String promptMessage) method to get the return order
                orderNo = getOrderNo("Enter the item number you wish to order(1-8): ");
                //Call out the getQuantity() method to get the return quantity
                quantity = getQuantity("Quantity: ");
                //Call out the getPrice(orderNo, quantity) method to get the calculate price of each item
                price = getPrice(orderNo, quantity);
                //Sum up all the prices
                totalPrices += price;
                //Get free items if users have ordered the orderNo 6, 7, and 8
                switch (orderNo) {
                    case 6 -> freeCoffee = true;
                    case 7 -> freeSoftDrink = true;
                    case 8 -> {
                        freeCoffee = true;
                        freeSoftDrink = true;
                    }
                    default -> {
                    }
                }
                //Create the string itemDetails by adding the getItemName(orderNo) method, quantity of that item and price 
                itemDetails = getItemName(orderNo) + " x" + quantity + "\t- RM " + String.format("%.2f", price);
                //Add the string itemDetails into the orderedItems
                orderedItems += itemDetails + "\n"; 
                
                //Call out the getOption(String promptMessage) method to get the return option
                option = getOption("Do you want to order next item[Y/N]: ");
            }while(option.equals("Y"));
            
            //Call out the displayReceipt(orderedItems, totalPrices, freeCoffee, freeSoftDrink) method
            displayReceipt(orderedItems, totalPrices, freeCoffee, freeSoftDrink);
            
            //Call out the getOption(String promptMessage) method to get the return option
            option = getOption("Do you want to continue to the next order[Y/N]: ");
        }while(option.equals("Y"));  
    }
    
    /**
     * Display menu with item numbers, item names, and each price
     */
    public static void displayMenu(){
        System.out.println("");
        System.out.println("Menu:");
        System.out.println("------------------------------------------------------------");
        System.out.println("|\t\t   Item\t\t\t\t|  Price  |");
        System.out.println("------------------------------------------------------------");
        System.out.println("|1. Coffee\t\t\t\t\t| RM 1.80 |");
        System.out.println("|2. Soft Drink\t\t\t\t\t| RM 2.00 |");
        System.out.println("|3. Dessert\t\t\t\t\t| RM 3.50 |");
        System.out.println("|4. Starter\t\t\t\t\t| RM 4.00 |");
        System.out.println("|5. Main Course\t\t\t\t\t| RM 8.00 |");
        System.out.println("|6. Main Course + Dessert\t\t\t| RM 11.00|");
        System.out.println("|7. Main Course + Starter\t\t\t| RM 11.50|");
        System.out.println("|8. Combo(Main Course + Starter + Dessert)\t| RM 15.00|"); 
        System.out.println("------------------------------------------------------------");
    }
    
    /**
     * Prompt message to get user input the order number
     * @param promptMessage
     * @return an integer order
     */
    public static int getOrderNo(String promptMessage){
        Scanner sc = new Scanner(System.in);
        int order = 0;
        System.out.print(promptMessage);
        order = sc.nextInt(); 
        //Check whether the input have out of range and reprompt users to enter again if out of range
        while(order < 1 || order > 8){
            System.out.println("INVALID ITEM NUMBER! PLEASE ENTER THE NUMBER 1-8.");
            System.out.print(promptMessage);
            order = sc.nextInt();
        }
        return order;
    }
    
    /**
     * Prompt message to get user input the quantity
     * @param promptMessage
     * @return an integer quantity
     */
    public static int getQuantity(String promptMessage){
        Scanner sc = new Scanner(System.in);
        int quantity = 0;
        System.out.print(promptMessage);
        quantity = sc.nextInt();
        //Check whether the input is negative number and reprompt users to enter again if is negative number
        while(quantity < 1){
            System.out.println("INVALID QUANTITY! QUANTITY MUST BE A POSITIVE NUMBER! PLEASE ENTER AGAIN!");
            System.out.print(promptMessage);
            quantity = sc.nextInt();
        }
        return quantity;
    }
    
    /**
     * Calculate the price based on the order number and quantity user's input
     * @param order
     * @param quantity
     * @return a double price
     */
    public static double getPrice(int order, int quantity){
        double price = 0.0;
        price = switch(order){
            case 1-> quantity * 1.80;
            case 2-> quantity * 2.00;
            case 3-> quantity * 3.50;
            case 4-> quantity * 4.00;
            case 5-> quantity * 8.00;
            case 6-> quantity * 11.00;
            case 7-> quantity * 11.50;
            case 8-> quantity * 15.00;
            default -> 0.0;
        };
        return price;
    }
    
    /**
     * String the item name based on the order number
     * @param order
     * @return item name
     */
    public static String getItemName(int order){
        switch(order){
            case 1-> {
                return "Coffee";
            }
            case 2->{
                return "Soft Drink";
            }
            case 3->{
                return "Dessert";
            }
            case 4->{
                return "Starter";
            }
            case 5->{
                return "Main Course";
            }
            case 6->{
                return "Main Course+Dessert";
            }
            case 7->{
                return "Main Course+Starter";
            }
            case 8->{
                return "Combo(Main Course+Starter+Dessert)";//
            }
            default ->{
                return "UNKNOWN";
            }
        }
    }
    
    /**
     * Display all the items and free items if the users got in the receipt
     * @param orderedItems
     * @param totalPrices
     * @param freeCoffee
     * @param freeSoftDrink 
     */
    public static void displayReceipt(String orderedItems, double totalPrices, boolean freeCoffee, boolean freeSoftDrink){
        System.out.println("");
        System.out.println("----------------------RECEIPT----------------------");
        System.out.println("");
        System.out.println("Ordered Items:");
        System.out.println(orderedItems);
        System.out.println("Free Items:");
        if(freeCoffee){
            System.out.println("- Free Coffee");
        }
        if(freeSoftDrink){
            System.out.println("- Free Soft Drink");
        }
        if(!freeCoffee && !freeSoftDrink){
            System.out.println("No free items");
        }
        System.out.println("---------------------------------------------------");
        System.out.printf("Total Price:\t\t\t\tRM %.2f\n", totalPrices);
        System.out.println("***************************************************");
        System.out.println("\tThank you for ordering!");
        System.out.println("***************************************************");
        System.out.println("");
    }
    
    /**
     * Prompt message to get users input whether to continue order next items or continue the next order
     * @param promptMessage
     * @return option
     */
    public static String getOption(String promptMessage){
        Scanner sc=new Scanner(System.in);
        String option="";
        System.out.print(promptMessage);
        option=sc.next().toUpperCase();
        return option;
    }
}
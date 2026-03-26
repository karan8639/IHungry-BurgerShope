/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.ihungryburgershope;

import java.io.PrintStream;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 *
 * @author Lenovo
 */
public class IHungryBurgerShope {

    //--------------------------------------------global variable decleration----------------------------------------------------------//
    private static final String[] customer_name = new String[100];
    private static final String[] nextId = new String[100];
    private static final String[] customer_phonenumber = new String[100];
    private static final int[] burger_quantity = new int[100];
    private static final double[] totalprice = new double[100];
    private static int counter = 0;
    private static final String[] st_value = {"Cancel", "Preparing", "Delivered"};
    private static final String[] Status = new String[100];
    private static final int temp[] = new int[totalprice.length];

    //----------------------------------------------sub methods--------------------------------------------//
    public static boolean checkinput(String str) {
        boolean a = false;
        String[] cusid = Arrays.copyOf(customer_phonenumber, customer_phonenumber.length);

        for (String e : cusid) {

            if (str.equals(e)) {
                a = true;

            }
        }
        return a;
    }

    public static void DescendingSort() {
        int count = 0;
        double[] totalasc = Arrays.copyOf(totalprice, totalprice.length);
        boolean[] used = new boolean[totalprice.length]; // to avoid duplicate index reuse

        Arrays.sort(totalasc); // Ascending
        for (double num : totalasc) {

            for (int i = 0; i < counter; i++) {

                if (!used[i] && num == totalprice[i]) {

                    temp[count] = i;
                    count++;
                    used[i] = true;

                    break;
                }
            }
        }
    }

    public final static void clearConsole() {

        try {
            final String os = System.getProperty("os.name");
            if (os.contains("Windows")) {

                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {

                System.out.print("\033[H\003[2J");
                System.out.flush();

            }
        } catch (final Exception e) {

            e.printStackTrace();

        }

    }

    //------------------------------------------------option 1 place_order----------------------------// 
    static void Place_Order() {
        Scanner input = new Scanner(System.in);
        String tx;
        String nextI;
        String customer_p;
        String customer_n;
        int burger_qu;
        double totalp;

        do {
            clearConsole();
            System.out.println(" -------------------------------------------------------------");
            System.out.println("|                   Place Order                               |");
            System.out.println(" -------------------------------------------------------------");

            while (true) {
                nextI = String.format("B%04d", counter + 1);

                System.out.print("Order ID -  " + nextI + "\n============\n\n");
                System.out.print("Enter Customer ID (phone no.): ");
                customer_p = input.next();
                System.out.println();

                System.out.print("Customer Name    : ");
                customer_n = input.next();

                System.out.println();

                System.out.print("Enter Burger Quantity  -  ");
                burger_qu = input.nextInt();
                final int burger_price = 500;

                System.out.println();

                totalp = (burger_qu * burger_price);
                System.out.print("Total value -  " + totalp);

                break;

            }

            System.out.println();

            System.out.print("\tAre you confirming the order  - ");
            tx = input.next().toUpperCase();
            if (!tx.equals("N") && tx.equals("Y")) {

                nextId[counter] = nextI;
                customer_phonenumber[counter] = customer_p;
                customer_name[counter] = customer_n;
                burger_quantity[counter] = burger_qu;
                totalprice[counter] = totalp;
                Status[counter] = st_value[1];
                counter++;

            }

            System.out.print("\n\ndo you want to place another order (Y/N)->");
            tx = input.next().toUpperCase();
        } while (!tx.equals("N") && tx.equals("Y"));

    }

    //------------------------------------------------option 2 Search best customer---------------------------------------------------// 
    static void searchbest_customer() {

        Scanner input = new Scanner(System.in);

        String tx;

        do {
            clearConsole();

            DescendingSort();
            System.out.println(" -------------------------------------------------------------");
            System.out.println("|                   search best customer                      |");
            System.out.println(" -------------------------------------------------------------");

            int i = 0;

            System.out.printf("%-15s \t %-10s \t %-10s\n", "customer_id", "     name ", "         total");
            while (i < counter) {
                System.out.println(" -------------------------------------------------------------");
                int x = temp[(counter - i) - 1];
                System.out.printf("%-15s \t\t %-10s \t %.2f\n", customer_phonenumber[x], customer_name[x], totalprice[x]);

                i++;
            }

            System.out.print("\n\n\tdo you want to main menu (Y/N)->");
            tx = input.next().toUpperCase();
        } while (!tx.equals("Y") && tx.equals("N"));

    }

    //------------------------------------------------option 3 search order---------------------------------------------------// 
    static void searchorder() {

        String tx;
        String x = "\n\ndo you want o search another order details (Y/N)->";

        do {
            clearConsole();

            Scanner input = new Scanner(System.in);
            System.out.println(" -------------------------------------------------------------");
            System.out.println("|                   Search Order details                      |");
            System.out.println(" -------------------------------------------------------------");
            System.out.print("Enter Order ID   : ");
            String orderId = input.next();
            int i = 0;

            while (!orderId.equals(nextId[i])) {

                if (orderId == null) {

                    x = "invalid order id  Do you want to enter again  (Y/N)->";
                    break;
                }

                i++;

            }

            System.out.println("---------------------------------------------------------------------------------");
            System.out.printf("|%-15s %-15s %-12s %-8s %-10s  %-15s|\n", "OrderID", "CustomerID", "Name", "Quantity", "OrderValue", "OrderStatus");
            System.out.println("---------------------------------------------------------------------------------");
            System.out.printf("|%-15s %-15s %-12s %4d \t %.2f \t %-4s  |\n", nextId[i], customer_phonenumber[i], customer_name[i], burger_quantity[i], totalprice[i], Status[i]);
            System.out.println("---------------------------------------------------------------------------------");

            System.out.print(x);
            tx = input.next().toUpperCase();
        } while (!tx.equals("N") && tx.equals("Y"));

    }

    //------------------------------------------------option 4 Search customer---------------------------------------------------// 
    static void search_customer() {

        String tx;
        String x = "\n\ndo you want o search another customer order details (Y/N)->";

        do {
            clearConsole();

            Scanner input = new Scanner(System.in);
            System.out.println(" -------------------------------------------------------------");
            System.out.println("|                   Search customer details                      |");
            System.out.println(" -------------------------------------------------------------");
            System.out.print("Enter Customer ID   : ");
            String cusId = input.next();

            int i = 0;
            int[] l = new int[0];

            if (checkinput(cusId)) {
                int j = 0;
                for (String a : customer_phonenumber) {

                    if (cusId.equals(a)) {

                        l = new int[j + 1];
                        l[j] = i;

                        j++;
                    } else if (cusId == null) {

                        x = "invalid customer id  Do you want to enter again  (Y/N)->";
                        break;
                    }

                    i++;

                }

                System.out.println("\n\n");
                System.out.println("CustomerID - " + cusId);
                System.out.println("Name       - " + customer_name[l[0]]);
                System.out.println("\nCustomer Order Details");
                System.out.println("===========================");
                System.out.println("\n");

                System.out.println("-----------------------------------------------------");
                System.out.printf("%-15s %-15s %-12s \n", "OrderID", "Quantity", "OrderValue");
                System.out.println("------------------------------------------------------");

                for (int k = 0; k < l.length; k++) {

                    System.out.printf("%-15s %8d  \t %.2f \n", nextId[l[k]], burger_quantity[l[k]], totalprice[l[k]]);
                    System.out.println("------------------------------------------------------");
                }

            } else {
                x = "invalid customer id  Do you want to enter again  (Y/N)->";
                break;

            }

            System.out.print(x);
            tx = input.next().toUpperCase();
        } while (!tx.equals("N") && tx.equals("Y"));

    }

    //=========================================================================================================================================//
    public static int[] getindex(String l) {

        int j = 0;
        int[] st = new int[counter];

        for (int i = 0; i < Status.length; i++) {

            if (l.equals(Status[i])) {

                st[j] = i;
                j++;

            }

        }

        int f[] = new int[j];
        f = st;

        return f;

    }

//---------------------------------------------view options------------------------------------------------//
    public static void Delivered_Order() {
        Scanner input = new Scanner(System.in);

        String tx;
        do {
            clearConsole();

            int j = 0;
            int[] st = new int[Status.length];

            System.out.println(" -------------------------------------------------------------");
            System.out.println("|                    delivered order                          |");
            System.out.println(" -------------------------------------------------------------");

            st = getindex(st_value[2]);

            if (st_value[2].equals(Status[st[0]])) {

                System.out.println("\n\n---------------------------------------------------------------------------------");
                System.out.printf("|%-15s %-15s %-12s %-8s %-10s |\n", "OrderID", "CustomerID", "Name", "Quantity", "OrderValue");
                System.out.println("---------------------------------------------------------------------------------");

                for (int k = 0; k < st.length; k++) {

                    System.out.printf("|%-15s %-15s %-12s %4d \t %.2f  |\n", nextId[st[k]], customer_phonenumber[st[k]], customer_name[st[k]], burger_quantity[st[k]], totalprice[st[k]]);
                    System.out.println("---------------------------------------------------------------------------------");

                }
            }

            System.out.print("\n\ndo you want to go to home page (Y/N)-> ");
            tx = input.next().toUpperCase();
        } while (!tx.equals("Y") && tx.equals("N"));

    }

    public static void Preparing_Order() {

        Scanner input = new Scanner(System.in);
        String tx;
        do {
            clearConsole();
            int j = 0;
            int[] st = new int[Status.length];

            System.out.println(" -------------------------------------------------------------");
            System.out.println("|                      preparing order                        |");
            System.out.println(" -------------------------------------------------------------");

            st = getindex(st_value[1]);

            if (st_value[1].equals(Status[st[0]])) {
                System.out.println("\n\n---------------------------------------------------------------------------------");
                System.out.printf("|%-15s %-15s %-12s %-8s %-10s |\n", "OrderID", "CustomerID", "Name", "Quantity", "OrderValue");
                System.out.println("---------------------------------------------------------------------------------");

                for (int k = 0; k < st.length; k++) {

                    System.out.printf("|%-15s %-15s %-12s %4d \t %.2f  |\n", nextId[st[k]], customer_phonenumber[st[k]], customer_name[st[k]], burger_quantity[st[k]], totalprice[st[k]]);
                    System.out.println("---------------------------------------------------------------------------------");

                }
            }

            System.out.print("\n\ndo you want to go to home page (Y/N)-> ");
            tx = input.next().toUpperCase();
        } while (!tx.equals("Y") && tx.equals("N"));

    }

    public static void Cancel_Order() {
        Scanner input = new Scanner(System.in);
        String tx;
        do {
            clearConsole();

            int j = 0;
            int[] st = new int[Status.length];

            System.out.println(" -------------------------------------------------------------");
            System.out.println("|                        cancel order                         |");
            System.out.println(" -------------------------------------------------------------");

            st = getindex(st_value[0]);

            if (st_value[0].equals(Status[st[0]])) {

                System.out.println("\n\n---------------------------------------------------------------------------------");
                System.out.printf("|%-15s %-15s %-12s %-8s %-10s |\n", "OrderID", "CustomerID", "Name", "Quantity", "OrderValue");
                System.out.println("---------------------------------------------------------------------------------");

                for (int k = 0; k < st.length; k++) {

                    System.out.printf("|%-15s %-15s %-12s %4d \t %.2f  |\n", nextId[st[k]], customer_phonenumber[st[k]], customer_name[st[k]], burger_quantity[st[k]], totalprice[st[k]]);
                    System.out.println("---------------------------------------------------------------------------------");

                }
            }

            System.out.print("\n\ndo you want to go to home page (Y/N)-> ");
            tx = input.next().toUpperCase();
        } while (!tx.equals("Y") && tx.equals("N"));

    }

    //------------------------------------------------option 5 view order---------------------------------------------------// 
    static void view_order() {

        clearConsole();
        Scanner input = new Scanner(System.in);

        System.out.println(" -------------------------------------------------------------");
        System.out.println("|                   view order details                        |");
        System.out.println(" -------------------------------------------------------------");
        System.out.println("\t(01) Delivered");
        System.out.println("\t(02) Preparing");
        System.out.println("\t(03) Cancel");
        System.out.print("Enter an option to continue   : ");
        int op = input.nextInt();

        switch (op) {

            case 1:
                Delivered_Order();
                break;

            case 2:
                Preparing_Order();
                break;

            case 3:
                Cancel_Order();
                break;

        }

    }

//------------------------------------------------update order details options-------------------------------------------------//
    public static void Statuss(int i) {
        clearConsole();

        Scanner input = new Scanner(System.in);
        System.out.println("Status Update");
        System.out.println("=================");

        System.out.println("Order ID    - " + nextId[i]);
        System.out.println("Customer ID - " + customer_phonenumber[i]);
        System.out.println("Name        - " + customer_name[i]);
        System.out.println();
        System.out.println("\t(00) Cancel");
        System.out.println("\t(01) Preparing");
        System.out.println("\t(02) Delivered");
        System.out.print("Enter your order status - ");
        int op = input.nextInt();

        Status[i] = st_value[op];
        System.out.println("\n\tupdate order Status success fully.....\n");
        System.out.println("new order status - " + Status[i]);

    }

    public static void quantity(int i) {
        Scanner input = new Scanner(System.in);
        clearConsole();
        System.out.println("Quantity Update");
        System.out.println("=================");

        System.out.println("Order ID    - " + nextId[i]);
        System.out.println("Customer ID - " + customer_phonenumber[i]);
        System.out.println("Name        - " + customer_name[i]);

        System.out.print("\nEnter your quantity update value - ");
        int upvalue = input.nextInt();

        burger_quantity[i] = upvalue;
        totalprice[i] = (burger_quantity[i] * 500);
        System.out.println("\n\tupdate order quantity success fully.....\n");
        System.out.println("new order quantity - " + burger_quantity[i]);
        System.out.println("new order quantity - " + totalprice[i]);

    }

    //------------------------------------------------option 6 update order details---------------------------------------------------// 
    static void updateorder_details() {

        Scanner input = new Scanner(System.in);
        String tx;
        String x = "\n\ndo you want o search another order details (Y/N)->";

        do {
            clearConsole();
            System.out.println(" -------------------------------------------------------------");
            System.out.println("|                  update Order details                       |");
            System.out.println(" -------------------------------------------------------------");

            System.out.print("Enter Order ID   : ");
            String orderId = input.next();
            int i = 0;

            while (!orderId.equals(nextId[i])) {

                if (orderId == null) {

                    x = "invalid order id  Do you want to enter again  (Y/N)->";
                    break;
                }

                i++;

            }
            System.out.println("Order ID    - " + nextId[i]);
            System.out.println("Customer ID - " + customer_phonenumber[i]);
            System.out.println("Name        - " + customer_name[i]);
            System.out.println("Quantity    - " + burger_quantity[i]);
            System.out.println("Order value - " + totalprice[i]);
            System.out.println("OrderStatus - ");

            System.out.println("what do you want to update ?");
            System.out.println("\t(01) Quantity");
            System.out.println("\t(02) Status\n");
            System.out.print("Enter your option - ");
            int op = input.nextInt();

            switch (op) {

                case 1:
                    quantity(i);
                    break;
                case 2:
                    Statuss(i);
                    break;

            }

            System.out.print(x);
            tx = input.next().toUpperCase();
        } while (!tx.equals("N") && tx.equals("Y"));

    }

    //------------------------------------------------option 7 exit---------------------------------------------------// 
    static void exit() {

        clearConsole();
        System.out.println("\n\t\tYou left the program...\n");
        System.exit(0);
    }

    //------------------------------------------------------main menu----------------------------------------------------------//
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        do {
            clearConsole();

            System.out.println(" -------------------------------------------------------------");
            System.out.println("|                   iHungry Burger                            |");
            System.out.println(" -------------------------------------------------------------");

            System.out.println(" [1] Place Order \t\t [2] Search Best Customeer ");
            System.out.println(" [3] Search Order\t\t [4] Search Customer ");
            System.out.println(" [5] View Order  \t\t [6] Update Order Details ");
            System.out.println(" [7] Exit");

            System.out.print("\n\nEnter an option to continue  ->");

            int option = input.nextInt();
            switch (option) {

                case 1:
                    clearConsole();

                    Place_Order();

                    break;

                case 2:
                    clearConsole();
                    searchbest_customer();
                    break;

                case 3:
                    clearConsole();
                    searchorder();
                    break;

                case 4:

                    clearConsole();
                    search_customer();
                    break;
                case 5:

                    clearConsole();
                    view_order();
                    break;

                case 6:
                    clearConsole();
                    updateorder_details();
                    break;

                case 7:
                    exit();
                    break;

            }

        } while (true);

    }
}

// Main.java
import java.awt.*;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
//        Product p1 = new Product("Tea",10.5,5);
//        Product p2= new Product(p1);
//        p2.name= "Coffee";
        Scanner sc = new Scanner(System.in);   // reading input: provided for you
        Product[] products = new Product[10];  // an array with room for 10 products
        int count = 0;
            // how many products are stored so far
        double total=0.0;
        double avgPrice=0.0;
        double sum=0.0;
        int avgPriceInt=0;
        int choice;
        do {
            System.out.println("\n--- Campus Cafe Inventory ---");
            System.out.println("1. Add product");
            System.out.println("2. Display all products");
            System.out.println("3. Total stock value");
            System.out.println("4. Average price");
            System.out.println("5. Restock a product");
            System.out.println("6. Duplicate a product");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine();   // clears the leftover newline after nextInt()
            if (choice < 0 || choice > 6) {
                System.out.println("Invalid choice, try again.");
            }
            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Quantity: ");
                    int quantity = sc.nextInt();
                    sc.nextLine();
                    if (count>=10) {
                        System.out.println("Maximum products are added");
                    } else if (price<=0 || quantity<= 0) {
                        System.out.println("Please entre valid quantity and price");
                    }
                    else
                    {
                        Product p = new Product(name,price,quantity);
                        products[count]=p;
                        count++;
                    }
                    // TODO: if the array is full (count is 10), print a message
                    // TODO: else if price <= 0 or quantity < 0, print an error message
                    // TODO: otherwise create the Product with the parameterized
                    //       constructor, store it at products[count] and increase count
                    break;
                case 2:
                    if (count==0)
                    {
                        System.out.println("There are no products");
                    }
                    else {
                        for(int i=0;i<count;i++)
                        {
                            System.out.print(i+1 + " ");
                            products[i].display();
                        }
                    }
                    // TODO: if count is 0 print a message, otherwise loop from 0 to
                    //       count - 1 and call display() on each product
                    //       (print the number i + 1 before each one)
                    break;
                case 3:
                    // TODO: loop over the stored products, add up stockValue()
                    //       and print the total (message if count is 0)
                    if (count<0)
                    {
                        System.out.println("There are no products");
                    }
                    else
                    {
                        for(int i=0;i<count;i++)
                        {

                            total+=products[i].stockValue();
                        }
                        System.out.println("Total Stock value : " +total);
                    }
                    break;
                case 4:
                    // TODO: calculate the average price as a double and print it
                    //       also print it rounded down using an explicit cast
                    for(int i=0;i<count;i++)
                    {
                        sum+= products[i].price;
                    }
                    avgPrice=sum/count;
                    avgPriceInt= (int) avgPrice;
                    System.out.println("Average price: "+ avgPrice);
                    System.out.println("Rounded : "+ avgPriceInt);
                    break;
                case 5:
                    System.out.print("Product number: ");
                    int num = sc.nextInt();
                    System.out.print("Quantity to add: ");
                    int extra = sc.nextInt();
                    sc.nextLine();
//                    System.out.println("Products : " + count);
                    if (num < 1 || num > count || extra <= 0)
                    {
                        System.out.println("Enter the right product number and quantity to add");
                    }
                    else
                    {
                        products[num-1].quantity+=extra;
                    }
                    // TODO: check num is between 1 and count and extra is above 0,
                    //       otherwise print an error; then add extra to the quantity
                    //       of products[num - 1]
                    break;
                case 6:
                    System.out.print("Prśoduct number: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    if ( count == 10 ||  n>count ||  n<1 ) {
                        System.out.println("Please check if product number is correct or the number of product is already reached limits");
                    }
                    else {
                        Product pCopy= new Product(products[n-1]);
                        pCopy.name= pCopy.name+"(Copy)";
                        products[count]=pCopy;
                        count++;
                    }
                    // TODO: check n is between 1 and count (and the array is not full)
                    // TODO: create a copy of products[n - 1] with the copy constructor,
                    //       add " (copy)" to the copy's name, store it at
                    //       products[count] and increase count
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
            }
        } while (choice != 0);
        System.out.println("Products created in total: " + Product.totalProducts);
    }
}

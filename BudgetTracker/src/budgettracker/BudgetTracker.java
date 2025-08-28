package budgettracker;

import java.sql.Connection;
import java.util.Scanner;

public class BudgetTracker {

    public static void main(String[] args) {
        System.out.println("Welcome to BudgetTracker");

        Scanner in = new Scanner(System.in);
              Connection conn = DatabaseConnection.connect();
     if (conn == null) {
            System.out.println(" Failed to connect to database.");
            return;
            
        }
        
         boolean running =true;
         while (running) {
        System.out.println("");

        System.out.println("Please select what you want to do : ");
        System.out.println("");
        System.out.println("1. Add transaction");
        System.out.println("2.Delete transaction");
        System.out.println("3. List transaction");
        System.out.println("4.exit");

     
         
        
         String choice = in.nextLine();
            switch (choice) {

                case "1":
                  
                    System.out.println("add transaction");
                    System.out.println("");
                    System.out.println("Your choose add ! ");
                    
                    System.out.print("Enter Name : ");
                    String description=in.nextLine();
                    
                      System.out.print("Enter Amount : ");
                    double amount=in.nextDouble();
                    in.nextLine();
                    
                      System.out.print("Enter Category : ");
                    String category=in.nextLine();
                    
                    addTransaction.add(description, amount, category);
                    
                    System.out.println("");
                    System.out.println("Succesfully added");
                    System.out.println("");
                     
                    break;
                case "2":
                    System.out.println("Delete transaction");
                    
                    System.out.println("");
                    System.out.println("You choose delete! ");
                     System.out.print("Enter ID to Delete!  : ");
                    
                    int id=in.nextInt();
                      in.nextLine(); 
                    
                    deleteTransaction.delete(id);
                    System.out.println("");
                    System.out.println("Deleted succesfully");
                    System.out.println("");

                    break;
                case "3":
                    System.out.println("List transaction");
                    
                   listTransaction.list();
  
                    break;
                case "4":
                    System.out.println("exit");
                 running =false;
                    break;
            }
         }
         
        }

       
          
        
    }


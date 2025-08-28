/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package budgettracker;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class addTransaction {
    
  public static void add(String description,Double amount,String category) {
       
     Connection conn=DatabaseConnection.connect();
     
      if(conn!=null){
          try{
          String sql = "Insert into budget (description,amount ,category) values(?,?,?)";
          PreparedStatement stmt = conn.prepareStatement(sql);
          stmt.setString(1,description);
          stmt.setDouble(2, amount);
          stmt.setString(3, category);
          
          stmt.executeUpdate();
          
         stmt.close();
             
            } catch (Exception e) {
                e.printStackTrace();
            }
      }
  }
}
    


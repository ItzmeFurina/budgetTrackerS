/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package budgettracker;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class listTransaction {
     
    
    public static void list(){
        
        Connection conn=DatabaseConnection.connect();
        
        if(conn!=null){
            try{
              String sql="select * from budget";
              
              PreparedStatement stmt =conn.prepareStatement(sql);
              
              ResultSet rs = stmt.executeQuery();
              
            
                System.out.println("");
                System.out.println("Transaction list ");
                 System.out.println(" ||Description|| Amount||category||Date");
                while(rs.next()){
                String description = rs.getString("description");
                double amount = rs.getDouble("amount");
                String category = rs.getString("category");
               java.sql.Date date=rs.getDate("date");
               
                System.out.println(" ||  "+description+"   ||"+amount+"   ||"+category+"     ||"+date);
                }
              
                
            }
            catch(Exception e){
                e.printStackTrace();
            }
        }
    }
    
    
}

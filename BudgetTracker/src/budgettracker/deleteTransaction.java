/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package budgettracker;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class deleteTransaction {
    
    
    public static void delete(int id){
        
        Connection conn = DatabaseConnection.connect();
         
        if(conn!=null){
            try{
        String sql = "delete from budget where(id=?)";
       PreparedStatement stmt = conn.prepareStatement(sql);
       stmt.setInt(1,id);
       stmt.executeUpdate();
            }
            catch(Exception e){
                e.printStackTrace();
            }
        }
    }
}

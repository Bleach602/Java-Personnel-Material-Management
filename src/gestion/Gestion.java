/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestion;

import java.sql.*;
import javax.swing.*;
/**
 *
 * @author DX
 */
public class Gestion {

    Connection con;
    
      public Gestion(){
       
       try{
          Class.forName("com.mysql.cj.jdbc.Driver");
       }
       
       catch(ClassNotFoundException e){
           System.err.println(e);// pour afficher les erreurs 
       }
       
       try{
           con = DriverManager.getConnection("jdbc:mysql://localhost:3306/db_gestion","root","");
         // jdbc:mysql://localhost:3306/db_gestion?zeroDateTimeBehavior=CONVERT_TO_NULL [root on Default schema]
       }
       catch(SQLException e){
          System.err.println(e);
       }
       
     

       
       
} 
     Connection obtenirconnecxion(){
    return con;
    
   }
 public static void main(String[] args) {

      
    }   
}

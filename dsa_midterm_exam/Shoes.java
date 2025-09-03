/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa_midterm_exam;

/**
 *
 * @author User
 */
public class Shoes {
    String name;
    String color;
    double price;
    
    public Shoes (String name,String color, double price){
        this.name = name;
        this.color = color;
        this.price = price;
    }
        public Shoes(){
            
        
    
    
    
    }
      @Override
    public String toString (){
        String info = String.format(
                 "Name: %-15s COLOR: %-15s \t PRICE: %.2f",
                 name,color,price
        );
        
        return info;       
        }
        
    
}

    
    


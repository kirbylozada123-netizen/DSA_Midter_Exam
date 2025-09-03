/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dsa_midterm_exam;

/**
 *
 * @author User
 */
public class DSA_Midterm_Exam {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Shoes shoes1 = new shoes ("Nike","black",450);
        Shoes shoes2 = new shoes ("New Balance","white",500);
        Shoes shoes3 = new shoes ("Air jordan","blue",600);
        Shoes shoes4 = new shoes ("kobe","pink",550)
        Shoes [] shoes = new  shoes[10];
        
        Array arr = new Array (shoes);
        arr.addElement(shoes1);
        arr.addElement(shoes2);
        arr.addElement(shoes3);
        arr.addElement(shoes4);
       
        
        arr.showElement();
        
        
        
        
    }
    
}

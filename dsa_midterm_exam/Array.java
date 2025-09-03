/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa_midterm_exam;

/**
 *
 * @author User
 */
public class Array {
    Object[] list;
    int count;

    public Array(Object[] list) {
        this.list = list;
    }

    public void addElement(Object o) {
list [count] = o;                                                                                                                                                                                    
count += 1;


    }

    public void addElementAfter(Object o,int i) { 
        count += 1;
        shiftToRight(i);
        list[i+1] = o;
        
        

    }

    public void delete() {
        count--;
        list[count] = null;
    }

    public void deleteElementAt(int i) { 
       list[i] = null;
       count --;
    shiftToLeft(i);
}

    public int findElement(Object o) {
    
        for (int i = 0; i < count; i++) {
            if(o == list [i]){  
                return i;
            }
        }
        return -1;
    }
       
       
public void showElement() {
        for (Object object : list) {
            if (object != null){
                System.out.println(object);
            }
        }
    }

    private void shiftToLeft(int index){
        for (int i = index; i < count; i++){
            list[i] = list[i+1];
            
           }
        list[count]= null;
        }

    private void shiftToRight(int index) {
        for (int i = count; i >= index; i--) {
           
            list[i+1] = list[i];
        }
        
    }
        
        
    }
    


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package umfst.oop.labor1;

/**
 *
 * @author Klemi
 */
public class Employee extends Person {
    private String jobTitle;
    
     public Employee(String name, int age) {
        super(name, age);
    }
     
      public Employee(String name, int age, String jobTitle) {
        super(name, age);
        this.jobTitle = jobTitle;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }
      
      
    @Override
      public void print()
    {
        super.print();
        System.out.println("i work as a "+ jobTitle);
    }
      

      
      
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}

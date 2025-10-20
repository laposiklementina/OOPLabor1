/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package umfst.oop.labor1;

/**
 *
 * @author Klemi
 */
public class Manager extends Employee {
    double salary;
    int numberEmp;
    
    
    public Manager(String name, int age, double salary, int numberEmp) {
        super(name, age);
        this.salary = salary;
        this.numberEmp=numberEmp;
    }
  

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getNumberEmp() {
        return numberEmp;
    }

    public void setNumberEmp(int numberEmp) {
        this.numberEmp = numberEmp;
    }
    
    
    @Override
    public void print()
    {
        super.print();
        System.out.println( " because I'm a manager, their salary is: "+ (salary/2*10)*numberEmp);
    }

    
    
    
    
    
    
    
    
    
    
    
    
    
    
}

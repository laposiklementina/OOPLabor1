/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package umfst.oop.labor1;

/**
 *
 * @author Klemi
 */
public class Labor1 {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        System.out.println("Hello World!");
        Person first = new Person("Klementina",20);
        System.out.println("Hello World, itt:"+first.getName());
        Person second = new Person("Edit", 19);
        second.setName("Balog Edit");
        System.out.println("Hello World, itt:"+second.getName());
        Employee third = new Employee("Edit", 19);
        System.out.println("Hello World, itt:"+third.getName());
        Employee fourth = new Manager("Andi", 19,4000,25);
        fourth.print();
        
        
    }
}

package com.collectionss;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Employee implements Comparable<Employee> {
    int id;
    String name;
    int marks;

    public Employee(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(Employee e) {
       
            return -(this.id-e.id);
        }
    

    @Override
    public String toString() {
        return "Employee id=" + id + ", name=" + name + ", marks=" + marks ;
    }
}

public class SortingObjects {
    public static void main(String[] args) {
        Employee e1 = new Employee(2, "mani", 99);
        Employee e2 = new Employee(1, "ajith", 10);
        Employee e3 = new Employee(3, "adithya", 80);

        List<Employee> l = new ArrayList<>();
        l.add(e1);
        l.add(e2);
        l.add(e3);

        Collections.sort(l); // uses compareTo()
          for(Employee s:l) {
        System.out.println(s);
    }
}
}

package myproject;

public class Employee {
    // Employee sinifinin dəyişənləri
    Integer id;
    String name;
    String surname;
    String phone;
    String address;
    int salary;

    // Default konstruktor
    public Employee() {
        this.id = 1;
        this.name = null; 
        this.surname = null; 
        this.phone = null; 
        this.address = null; 
        this.salary = 0;
        System.out.println("Default konstruktor işə salındı");
    }

    // Name parametrini qəbul edən konstruktor
    public Employee(String name) {
        this.id = 2;
        this.name = name;
        this.surname = null;
        this.phone = null; 
        this.address = null; 
        this.salary = 0;
        System.out.println("Name konstruktoru işə salındı");
    }

    // Name və Surname parametrini qəbul edən konstruktor
    public Employee(String name, String surname) {
        this.id = 3;
        this.name = name;
        this.surname = surname;
        this.phone = null; 
        this.address = null; 
        this.salary = 0;
        System.out.println("Name və Surname konstruktoru işə salındı");
    }

    // Name, Phone və Salary parametrini qəbul edən konstruktor
    public Employee(String name, String phone, int salary) {
        this.id = 4;
        this.name = name;
        this.surname = null; 
        this.phone = phone;
        this.address = null; 
        this.salary = salary;
        System.out.println("Name, Phone və Salary konstruktoru işə salındı");
    }
}

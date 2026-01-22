package org.example;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println("Addition: " + c.addition(5,2));
        System.out.println("Soustraction: " + c.soustraction(5, 3));
        System.out.println("Multiplication: " + c.multiplication(5, 3));
        System.out.println("Division: " + c.division(6, 3));
    }
}
package org.example;

public class App {
  public static void main(String[] args) {
    Converter convert = new Converter();
    System.out.println(convert.toPounds(50));
    System.out.println(convert.toPounds(16));
    System.out.println(convert.toPoundsAndOunces(50));
    System.out.println(convert.toPoundsAndOunces(16));
  }
}

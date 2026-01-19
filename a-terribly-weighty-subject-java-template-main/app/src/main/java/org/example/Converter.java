package org.example;

public class Converter {

public String toPounds(int ounces){
  double pounds = ounces / 16.0;
  String unitName;
if(pounds == 1) {
  unitName = "lb";
} else
   {unitName = "lbs";}
   return String.format("%.4f %s",pounds, unitName);
}


public String toPoundsAndOunces(int ounces){
  int pounds = ounces / 16;
  int remainder = ounces % 16;
  String unitName;
  if(pounds == 1) {
    unitName = "lb";
  } else {
    unitName = "lbs";}
  return pounds + " " + unitName + " " + remainder + " oz";
}

}




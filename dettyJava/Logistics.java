import java.util.Scanner;

public class Logistics{
     
     public static int calculateWage(int successfulDelivery) {
             int amountPerParcel = 0;
             
             if (successfulDelivery < 50) {
                 
                  amountPerParcel = 160;
             
             } else if (successfulDelivery >= 50 && successfulDelivery <= 59) {
                  
                  amountPerParcel = 200;

             } else if (successfulDelivery >= 60 && successfulDelivery <= 69) {
                  
                  amountPerParcel = 250;
             
             } else if (successfulDelivery >= 70) {
             
                  amountPerParcel = 500;
             
             }
             int wage = successfulDelivery * amountPerParcel + 5000;
             
             return wage;
             
         }

         public static void main(String[] args) {
             Scanner input = new Scanner(System.in);
             
             System.out.print("Enter number of successful delivery: ");
             
             int successfulDelivery = input.nextInt();
             
             int wage = calculateWage(successfulDelivery);
             
             
             System.out.println("Rider's wage is: " + wage);
             
              }
        }
            
                  
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
             
     

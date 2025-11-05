import java.util.Scanner;

public class Main{
    public static void main(String[] args){

        double weight;
        int choice;
        double newWeight;

        Scanner scanner=new Scanner(System.in);

        System.out.println("Weight Conversion Program");
        System.out.println("choice 1: convert lbs to kgs");
        System.out.println("choice 2: convert kgs to lbs");

        System.out.print("Enter a choice(1 or 2): ");
        choice=scanner.nextInt();

        if(choice==1){
            System.out.print("Enter the weight in lbs: ");
            weight=scanner.nextDouble();
            newWeight=weight * 0.453592;
            System.out.printf("The new weight in kgs is %.2f", newWeight);
        }
        else if(choice==2){
            System.out.print("Enter the weight in kgs: ");
            weight=scanner.nextDouble();
            newWeight=weight * 2.20462;
            System.out.printf("The new weight in lbs is %.2f:", newWeight);
        }
        else{
            System.out.println("That is not a valid choice");
        }


        scanner.close();
    }

}
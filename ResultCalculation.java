import java.util.Scanner;

class ResultCalculation {
    public static void main(String[] args) 
    {
        int i;
        float total = 0, avr;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number of subjects :");
        int n = sc.nextInt();
        int[] marks = new int[n];

        // System.out.println("Enter 5 subjects marks:");

        for (i = 0; i < n; i++) 
        {
            System.out.println("Enter S" + (i + 1) + " subject marks:");
            marks[i] = sc.nextInt();
        }

        for (i = 0; i < n; i++) 
        {
            total = total + marks[i];
        }

        System.out.println("Total Marks : " + total);
        avr = total / n;
        System.out.println("Average Marks : " + avr);

        if (avr >= 90) 
        {
            System.out.println("Grade A");
            System.out.println("Result : Pass");
        } 
          else if (avr >= 75 && avr < 90) 
        {
            System.out.println("Grade B");
            System.out.println("Result : Pass");
        } 
          else if (avr >= 60 && avr < 75) 
        {
            System.out.println("Grade C");
            System.out.println("Result : Pass");
        }

        
          else if (avr >= 40 && avr < 60) 
        {
            System.out.println("Grade D");
            System.out.println("Result : Pass");
        }
         else if (avr < 40) 
        {
            System.out.println("Result : Fail");
        }

    }
}
import java.util.Scanner;
public class  IT26100664Lab5Q1{
	
	public static void main(String[] args){
		
		//declare the variable
		int num1,num2,num3;
		
		//create a Scanner object to read input
		Scanner input = new Scanner(System.in);
		
		//promt user to input
		System.out.print("Enter the first integer: ");
		num1 = input.nextInt();
		System.out.print("Enter the second integer: ");
		num2 = input.nextInt();
		System.out.print("Enter the third integer: ");
		num3 = input.nextInt();
		
		//declare smallest & largest num
		int smallest = num1;
		int largest  = num1;
		
		//condition
		if(num2<smallest){
			smallest = num2;
		}	
		if(num3<smallest){
			smallest = num3;
		}	
		if(num2>largest){
			largest = num2;
		}
		if(num3>largest){
			largest = num3;
		}
		
		System.out.println(" ");
		//output the result
		System.out.println("User entered numbers are : " + num1 + " " + num2 + " " + num3);
		System.out.println("The smallest number is : " + smallest);
		System.out.println("The largest number is : " + largest);
		
	}
}
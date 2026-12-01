import java.util.Scanner;
public class  IT26100664Lab5Q2{
	public static void main(String[] args){
		
		//create a Scanner object to read input
		Scanner input = new Scanner(System.in);
		int mem;
		
		//promt user to input
		System.out.print("Enter the number of new number inroduced: ");
		mem = input.nextInt();
		
		//condition
		if (mem>=0){
			switch(mem){
				case 0:
					System.out.println(" ");
					System.out.println("No prize");
					break;
				
				case 1:
					System.out.println(" ");
					System.out.println("Pen");
					break;
				
				case 2:
					System.out.println(" ");
					System.out.println("No Umbrella");
					break;
				
				case 3:
					System.out.println(" ");
					System.out.println("Bag");
					break;
					
				case 4:
					System.out.println(" ");
					System.out.println("Travelling chair");
					break;
					
				default:
					System.out.println(" ");
					System.out.println("Head phone");
					break;
				
			}
		}else{
			System.out.println("Input must be a number 0 or greater");
		}
		
	}
}
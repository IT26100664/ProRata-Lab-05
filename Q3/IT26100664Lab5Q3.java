import java.util.Scanner;
public class IT26100664Lab5Q3{
	
	public static final double charges = 48000;
	
	public static void main(String[] args){
		
		Scanner input = new Scanner(System.in);
		
		int startdate , enddate;
		double totalamount , discount;
		
		System.out.print("Enter Start Date (1-31): ");
		startdate = input.nextInt();
		System.out.print("Enter End Date (1-31): ");
		enddate = input.nextInt();
		System.out.println(" ");
		
		if(startdate>=1 && startdate <= 31 && enddate>=1 && enddate<=31){
			int numberofdays = enddate - startdate;
		    double roomprice = numberofdays * charges;
			
			
			if(numberofdays < 0){
				System.out.println("Error : Start Date must be less than End Date");	
			}
			else if (numberofdays<3){
				System.out.println("Room charge per day : Rs. 48000.0/=");
				System.out.println("Number of days reserved: "+ numberofdays);
				totalamount = roomprice;
				System.out.print("Total amount to be paid: "+ totalamount);
			}	
			else if(numberofdays >= 3 && numberofdays<=4){
				System.out.println("Room charge per day : Rs. 48000.0/=");
				System.out.println("Number of days reserved: "+ numberofdays);
				discount=roomprice*10/100;
				totalamount=roomprice-discount;
				System.out.println("Total amount to be paid: "+ totalamount);
			}	
			else if(numberofdays>=5){
				System.out.println("Room charge per day : Rs. 48000.0/=");
				System.out.println("Number of days reserved: "+ numberofdays);
				discount=roomprice*20/100;
				totalamount=roomprice-discount;
				System.out.println("Total amount to be paid: "+ totalamount);
			}	
		}else{
			System.out.println("Error : Days must be between 1 and 31");
			}	   
	}
}
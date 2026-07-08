import java.util.Scanner;
class EvenOdd{
  public ststic void main(String [] args){
      Scanner sc = new Scanner(System.in);
	  
	  System.out.println("Enter number:");
	  int num = sc.nextInt();
	  
	  if (num % 2 == 0){
		  System.out.println(num + " is an even number");
	  } else {
		  System.out.println(num + " is an add number");
	  }
	  sc.close();
  }
  
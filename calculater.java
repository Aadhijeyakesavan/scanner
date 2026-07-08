class Calculator {
	public static void main(String[]args){
		Scanner sc = new Scanner(System.in);
		
		System .out println("Enter first number:");
		int a = sc.nextInt();
		
		System.out.println("Enter secont number:");
		int b = sc.nextInt();
		
		System.out.println("Enter operator( +,-,*,/):");
		char op = sc.next().charAt(0);
		
		if (op == '+'){
			System.out.println(" Result = "+(a + b));
		} else if (op == '-'){
			System.out.println(" Result = "+(a - b));
		} else if (op == '*'){
			System.out.println(" Result = "+(a * b));
		}else if (op == '/'){
			System.out.println(" Result = "+(a / b));
			if (b ! = 0){
				System.out.println("Division by zero is notpossible.");
			}
		}else{
		     System.out.println("Invaild Operator");
		}
		sc.close():
	}
}
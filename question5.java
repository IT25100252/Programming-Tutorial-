import java.util.Scanner;
class Calculator{
	
	public int add(int n1, int n2){
		int answer;
		
		answer = n1 + n2;
		return answer;
		
	}
	
	public int multiply(int n1, int n2){
		int answer;
		
		answer = n1 * n2;
		return answer;
		
	}
	
	public int square(int n){
		int answer;
		
		answer = n * n;
		return answer;
		
	}
	
}

public class question5{
	public static void main(String []args){
		
		Calculator calc = new Calculator();
		
		int answer1;
		int answer2;
		
		answer1 = calc.square(calc.add(calc.multiply(3,4),calc.multiply(5,7)));
		answer2 = calc.add(calc.square(calc.add(4,7)),calc.square(calc.add(8,3)));
		
		System.out.println("Answer for number 1 = " + answer1);
		System.out.println("Answer for number 2 = " + answer2);
		
		
	}
}
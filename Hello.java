package demo;
import java.util.Scanner;

public class Hello {

	public static void main(String[] args) {
		
		int a,b,c;
		int big;
		Scanner sc = new Scanner(System.in);
		System.out.println(" enter a b c values");
		a=   sc.nextInt();
		b=   sc.nextInt();
		c=   sc.nextInt();
		
		int small;
		
		if(a>b) {
			big =a;
			small=b;
		}
		else {
			big =b;
			small=a;
		}
		
		if(c> big) {
			big=c;
		}
		if(c<small) {
			small =c;
		}
		
		System.out.println("max---->"+big);
		
		System.out.println("min---->"+small);
		
	}
	

}


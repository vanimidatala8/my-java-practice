package NewExcercise;

import java.util.Scanner;

public class Vowel1 {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
System.out.println("Input the Letter");
char Letter=sc.next().toLowerCase().charAt(0);

if((Letter=='a')||(Letter=='e')||(Letter=='i')||(Letter=='o')||(Letter=='u')) {

System.out.println("Its a Vowel");
	}
	else {
		
		System.out.println("Its a Consonant");
	}
}
}
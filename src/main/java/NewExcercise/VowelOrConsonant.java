package NewExcercise;

import java.util.Scanner;

public class VowelOrConsonant {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
				
	System.out.println("Enter the Letter");
	int letter=sc.next().toLowerCase().charAt(0);
	
			
	
	if(( letter=='a')||( letter=='e')||( letter=='i')||( letter=='o')||
			( letter=='u')){
		
		System.out.println("its a vowel");
	}
		else {
			
			System.out.println("its a consonent");
		}
	}
	}



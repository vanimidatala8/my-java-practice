package myproject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Basics {
	
	public static void main(String[] args) {
		WebDriver dr=new ChromeDriver();
		dr.get("https://www.google.com/");
		dr.manage().window().maximize();
		
		
	}
	

}

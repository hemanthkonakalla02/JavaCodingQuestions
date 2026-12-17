package com.java.coding;

import java.util.Scanner;


public class CountUpperCaseLowerCase 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String:");
		String s=sc.nextLine();
		int upperCase=0;
		int lowerCase=0;
		char[] charArray = s.toCharArray();
		for(int i=0;i<=charArray.length-1;i++)
		{
			if(Character.isUpperCase(s.charAt(i)))
			{
				upperCase++;
			}
			else
			{
				lowerCase++;
			}
		}
		
		System.out.println("UpperCase letters count is :"+upperCase);
		System.out.println("LowerCase letters count is :"+lowerCase);
		sc.close();
		
		
	}

}

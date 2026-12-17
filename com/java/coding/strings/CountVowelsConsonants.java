package com.java.coding;

import java.util.Scanner;

public class CountVowelsConsonants 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String:");
		String s=sc.nextLine().toLowerCase();
		char[] charArray = s.toCharArray();
		int vowels=0;
		int consonants=0;
		for(int i=0;i<=charArray.length-1;i++)
		{
			if(s.charAt(i) == 'a' || s.charAt(i)=='e' || s.charAt(i)=='i' || s.charAt(i)=='o'||s.charAt(i)=='u')
			{
				vowels++;
			}
			else
			{
				consonants++;
			}
		}
		
		System.out.println("Vowels count in entered String is :"+vowels);
		System.out.println("Consonants count in entered String is :"+consonants);
		sc.close();
		
	}

}

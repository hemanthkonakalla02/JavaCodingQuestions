package com.java.coding.strings;

import java.util.Arrays;
import java.util.Scanner;

public class Anagram 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String1:");
		String s1=sc.nextLine();
		System.out.println("Enter the String2:");
		String s2=sc.nextLine();
		
		if(s1.length()!=s2.length())
		{
			System.out.println("Entered Strings are not anagrams");
			return;
		}
		
		char[] charArray1 = s1.toCharArray();
		char[] charArray2 = s2.toCharArray();
		
		Arrays.sort(charArray1);
		Arrays.sort(charArray2);
		for(int i=0;i<=charArray1.length-1;i++)
		{
			if(charArray1[i]!=charArray2[i])
			{
				System.out.println("Entered Strings are not anagrams");
				return;
			}
		}
		
		System.out.println("Entered Strings are anagrams");
		sc.close();
		
	}

}

package com.java.coding.strings;

import java.util.Scanner;

public class ReverseEachWordInSentence 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Sentence:");
		String s =sc.nextLine();
		String rev="";
		
		for(int i=s.length()-1;i>=0;i--)
		{
			rev+=s.charAt(i);
		}
		String[] split = rev.split(" ");
		for(int i=split.length-1;i>=0;i--)
		{
			System.out.print(split[i]+" ");
		}
		
		System.out.println();
		sc.close();
		
	}

}

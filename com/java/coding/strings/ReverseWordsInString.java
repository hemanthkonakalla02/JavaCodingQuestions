package com.java.coding.strings;

import java.util.Scanner;

public class ReverseWordsInString 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String:");
		String s=sc.nextLine();
		String[] split = s.split(" ");
		for(int i=split.length-1;i>=0;i--)
		{
			System.out.print(split[i]+" ");
		}
		System.out.println();
		sc.close();
		
	}

}

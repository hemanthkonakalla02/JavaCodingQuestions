package com.java.coding;

import java.util.Scanner;

public class CountWordsInString 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String:");
		String s=sc.nextLine();
		int count=0;
		String[] split = s.split(" ");
		for(int i=0;i<=split.length-1;i++)
		{
			count++;
		}
		
		System.out.println("Words Count in entered String is :"+count);
		sc.close();
		
	}

}

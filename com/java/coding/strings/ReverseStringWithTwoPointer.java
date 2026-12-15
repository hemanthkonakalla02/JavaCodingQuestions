package com.java.coding.strings;

import java.util.Scanner;

public class ReverseStringWithTwoPointer 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String:");
		String s=sc.nextLine();
		int left=0;
		int right=s.length()-1;
		char[] charArray = s.toCharArray();
		
		while(left<right)
		{
			char temp=charArray[left];
			charArray[left]=charArray[right];
			charArray[right]=temp;
			left++;
			right--;
		}
		
		System.out.println("Reverse of entered String is :"+new String(charArray));
		sc.close();
	}

}

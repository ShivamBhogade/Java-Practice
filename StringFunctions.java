package com.Stringss;

public class StringFunctions {

	public static void main(String[] args) {
		String str = "Kodnest Technology";
		System.out.println(str.length()); // for get length of String
		System.out.println(str.toUpperCase()); // to convert into uppercase
		System.out.println(str.toLowerCase());// to convert to lowercase
		System.out.println(str.charAt(3));// to find the which character at index 3
		System.out.println(str.indexOf('T'));// to fin the index of T
		System.out.println(str.startsWith("K"));// to check my string starting with K or not
		System.out.println(str.endsWith("y"));// to check my string is ending with Y or not
		System.out.println(str.replace('e', 'a'));// to replace the 'e' and place 'a' in the place of e
		System.out.println(str.substring(7));// to get substring that is starting from index 7
		System.out.println(str.substring(3, str.length()));// to get substring that is started from index 3 and upto length of string-1
		System.out.println(str.concat(str));// to concat the string
		
		char arr[] = str.toCharArray();// to convert string to array of char
		System.out.print("[ ");
		for(char c : arr) {   // enhanced for loop
			System.out.print(c);
		}
		System.out.println("]");
		
		
		
		String s2 = new String();
		String s3 = new String("");
		String s4 = new String(" ");
		
		System.out.println(s2.isEmpty());  // to check string is empty or not
		System.out.println(s3.isEmpty());
		System.out.println(s4.isEmpty());
		System.out.println("-------------");
		System.out.println(s2.isBlank());  // to check string is blank or not
		System.out.println(s3.isBlank());
		System.out.println(s4.isBlank());
		
		System.out.println("============");
		String str1 = "Kodnest Technology Pvt Lmt";
		String strr[]=str1.split("o");               // plitting of the string from 'o' character
		System.out.print("[");
		for(String st:strr) {
			System.out.print(st);
		}
		System.out.println("]");
		
		
		String s = new String("         Bhakta Prahlaad    ");
		System.out.println(s.trim());  // for triming both leading and trailing spaces
		}
}

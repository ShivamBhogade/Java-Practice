package com.collection;
import java.util.*;
public class CustomArray {
		private int arr[];
		 private int capacity;
		 private int CurrentSize = 0;
		
		public Arrays(int capacity) {
			this.capacity = capacity;
			arr = new int[capacity];
			
			
		}
		public void add(int value) {
			if( CurrentSize < arr.length) {
			arr[CurrentSize] = value;
			CurrentSize++;
			}
			else {
				System.out.println("Array is full can not add :" + value);
			}
			display();
			System.out.println();	
	}
		public void remove() {
			System.out.println("Removing arrays last element");
			if(0 < CurrentSize) {
			arr[CurrentSize-1] = 0;
			CurrentSize--;
			}
			else {
				System.out.println("Array is empty");
			}
			display();
			System.out.println();	
		}
		public void update(int index, int key) {
			if(index < CurrentSize) {
			arr[index] = key;
			}
			else {
				System.out.println("Entered index is not in a bound");
			}
			display();
			System.out.println();
		}
		public void updateAll(int value) {
			for(int i =0;i<CurrentSize;i++) {
				arr[i] = value;
			}
			display();
			System.out.println();
		}
		public void display() {
			if(CurrentSize == 0) {
				System.out.println("[]");
				return;
			}		
			System.out.print("[");
			for(int i = 0; i < CurrentSize;i++) {
				System.out.print(arr[i]);
				if(i!=CurrentSize-1) {
					System.out.print(", ");
				}
				else {
					System.out.print("]");
				}
			}
		}
		
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter size of the array: ");
			CustomArray arrays = new CustomArray(sc.nextInt());
	        arrays.add(10);
	        arrays.add(20);
			arrays.add(30);
			arrays.add(40);
			arrays.add(50);
			arrays.add(60);	
	
			arrays.update(2, 100);
			arrays.updateAll(1);
			
				
		}

}

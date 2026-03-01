package com.IllyaX;

public class Sorter {
	public static void printArray(int[] numbers) {
		for(int temp: numbers) {  // fridge
			System.out.println(temp);
		}
		System.out.println();
	}
	
	public static void sort(int[] numbers) {
		for (int times = 0; times < numbers.length; times++) {
			for (int i = 1; i < numbers.length; i++) {
				if (numbers[i-1] > numbers[i]) {
					int temp = numbers[i-1]; 
					numbers[i-1] = numbers[i];
					numbers[i] = temp;
				}
			}
		}
	}
	
	public static void insertSort(int[] numbers) {
		if (numbers[0] > numbers[1]) {
			int temp = numbers[0]; 
			numbers[0] = numbers[1];
			numbers[0] = temp;
		}
		for (int i = 2; i < numbers.length; i++) {
			for (int j = 0; j < i; j++) {
				if (numbers[i] < numbers[j]) {
					int temp = numbers[j]; 
					numbers[j-1] = numbers[i];
					numbers[i] = temp;
				}
			}
		}
	}
}


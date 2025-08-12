package Sorting;

import java.util.Scanner;

public class InsertionSort {
	public static void InsertionSort(int[] arr) {
		int current=0,j;
		for(int i=1;i<arr.length;i++) {
			current=arr[i];
			j=i-1;
			while(j>=0 && arr[j]>current) {
				arr[j+1]=arr[j];
				j--;
			}
			arr[j+1]=current;
			
		}
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the array size: ");
		int a=sc.nextInt();
		int arr[]=new int[a];
		for(int i=0;i<a;i++) {
			arr[i]=sc.nextInt();
		}
		InsertionSort(arr);
		// TODO Auto-generated method stub

	}

}

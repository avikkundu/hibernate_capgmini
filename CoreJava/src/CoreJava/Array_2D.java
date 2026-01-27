package CoreJava;

import java.util.Scanner;

public class Array_2D {

	public static void printElements() {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		
		System.out.println("Enter elements");
		for(int i=0;i<arr.length;i++)arr[i]=sc.nextInt();
		
		System.out.println("Enter rows and cols");
		int rows=sc.nextInt();
		int cols=sc.nextInt();
		
		int[][] arr2=new int[rows][cols];
		
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				arr2[i][j]=sc.nextInt();
			}
		}
		
		int[][] index=new int[arr.length][arr.length];
		
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				if(arr2[i][j]==arr[i]) {/*logic*/}
			}
		}
		
		
	}
	
	public static void rowWiseSum(int arr[][]) {
	   
		int sum=0;
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[0].length;j++) {
				sum+=arr[i][j];
			}
			System.out.println("Row Sum= "+sum);
		}
	}
	public static void colWiseSum(int arr[][]) {
		
		int sum=0;
		
		for(int i=0;i<arr[0].length;i++) {
			for(int j=0;j<arr.length;j++) {
				sum+=arr[j][i];
			}
			System.out.println("Column Sum= "+sum);
		}
	}
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		int[] arr=new int[0];
		
		System.out.println("Enter number of rows and columns");
		int rows=sc.nextInt();
		int cols=sc.nextInt();
		
		int[][] a=new int[rows][cols];
		System.out.println("Enter elements");
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++)
				a[i][j]=sc.nextInt();
		}
		
		System.out.println("Displaying elements");

		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++)
				System.out.print(a[i][j]+" ");
			System.out.println();
		}
		

	}

}

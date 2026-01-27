package CoreJava;
import java.util.*;

public class Array {

	public void  takeIntArray() {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size");
		int n=sc.nextInt();
		int[] array=new int[n];
		
		for(int i=0;i<n;i++)
			array[i]=sc.nextInt();
		
		System.out.println("Printig array elements");
		
		for(int i:array)
			System.out.println(i+" ");
		System.out.println();
		
		
	}
	public void  takeIntArraySum() {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size");
		int n=sc.nextInt();
		int[] array=new int[n];
		
		for(int i=0;i<n;i++)
			array[i]=sc.nextInt();
		
		
		int sum=0;
		for(int i:array)
			sum+=i;
		System.out.println("Sum :: "+sum);
		System.out.println();
		
		
	}
	public void  takeIntEvenOddArraySum() {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size");
		int n=sc.nextInt();
		int[] array=new int[n];
		
		for(int i=0;i<n;i++)
			array[i]=sc.nextInt();
		
		
		int esum=0,osum=0;
		for(int i:array)
		{
			if(i%2==0)esum+=i;
			else osum+=i;
		}
		System.out.println("Even Sum :: "+esum);
		System.out.println("Odd Sum :: "+osum);
		 
		
		
	}
	public void  takeBooleanArray() {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size");
		int n=sc.nextInt();
		boolean[] array=new boolean[n];
		
		for(int i=0;i<n;i++)
			array[i]=sc.nextBoolean();
		
		System.out.println("Printig array elements");
		for(boolean i:array)
			System.out.println(i+" ");
		System.out.println();
		
		
	}
	public void  takeFloatArray() {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size");
		int n=sc.nextInt();
		float[] array=new float[n];
		
		for(int i=0;i<n;i++)
			array[i]=sc.nextFloat();
		
		System.out.println("Printig array elements");
		for(float i:array)
			System.out.println(i+" ");
		System.out.println();
		
		
	}
	public static int findSum(int[] arr) {
		int sum=0;
		for(int i=0;i<arr.length;i++)
			sum+=arr[i];
		
		return sum;
	}
	public static void findSum(String[] arr) {
		
		for(int i=0;i<arr.length;i++)
			System.out.print(arr[i]+" ");
		
		System.out.println();
	}
	public static void printArray(int[] arr) {
		
		for(int i=0;i<arr.length;i++)
			System.out.print(arr[i]+" ");
		
		System.out.println();
	}
	public static void main(String[] args) {
		// char,String,boolean,
		
		Array ob=new Array();
		
		
//		ob.takeIntEvenOddArraySum();
//		ob.takeIntArraySum();
//		ob.takeBooleanArray();
//		ob.takeFloatArray();
//		ob.takeIntArray();
//		
//		char[] ch=new char[10];
//		String[] s=new String[10];
//		boolean[] b=new boolean[10];
//		float[] f=new float[10];
//		
//		System.out.println("Enter array size");
//		
//		for(int i=0;i<ch.length;i++)System.out.print(ch[i]+" ");
//		System.out.println();
//		for(int i=0;i<s.length;i++)System.out.print(s[i]+" ");
//		System.out.println();
//		for(int i=0;i<b.length;i++)System.out.print(b[i]+" ");
//		System.out.println();

	}

}

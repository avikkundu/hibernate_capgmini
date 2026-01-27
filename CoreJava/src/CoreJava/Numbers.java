package CoreJava;

import java.util.Arrays;

public class Numbers {
	
	public static int[] evenNumber(int[] arr) {
		int temp[]=new int[arr.length];
		int pos=0;
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]%2==0) {
				temp[pos]=arr[i];
				pos++;
			}
		}
		return temp;
	}
	
	public static int[] rev(int[] arr) {
		
		for(int i=0;i<arr.length/2;i++) {
			int t=arr[i];
			arr[i]=arr[arr.length-i-1];
			arr[arr.length-i-1]=t;
		}
		
		return arr;
	}
	
	public static int digiSum(int num) {
		int sum=0;
		while(num>0) {
			sum+=(num%10);
			num/=10;
		}
		
		return sum;
	}
	public static int[] arrayDigiSum(int[] arr) {
		
		for(int i=0;i<arr.length;i++) {
			arr[i]=digiSum(arr[i]);
		}
		
		return arr;
	}
	public static int[] zigzag(int[] arr,int[] arr2) {
		int i=0,j=0;
		int pos=0;
		int ans[]=new int[arr.length+arr2.length];
		
		while(i<arr.length && j<arr2.length) {
			if(pos%2==0) {
			ans[pos]=arr[i];i++;}
			else {
				ans[pos]=arr2[j];j++;
			}
			pos++;
			
		}
		
		while(i<arr.length) {
			ans[pos]=arr[i];i++;pos++;
		}
		while(j<arr2.length) {
			ans[pos]=arr2[j];j++;pos++;
		}
		
		return ans;
	}
	public static int[] merge(int[] arr,int[] arr2) {
		int i=0,j=0;
		int pos=0;
		int ans[]=new int[arr.length+arr2.length];
		
		while(i<arr.length && j<arr2.length) {
			if(arr[i]<arr2[j]) {
			ans[pos]=arr[i];i++;}
			else {
				ans[pos]=arr2[j];j++;
			}
			pos++;
			
		}
		
		while(i<arr.length) {
			ans[pos]=arr[i];i++;pos++;
		}
		while(j<arr2.length) {
			ans[pos]=arr2[j];j++;pos++;
		}
		
		return ans;
	}
	public static int[] element(int[] arr) {
		
		int maxi=0,mini=arr[0];
		
		for(int i=0;i<arr.length;i++) {
			maxi=Math.max(maxi, arr[i]);
			mini=Math.min(mini, arr[i]);
		}
		
		return new int[]{maxi,mini};
	}
	public static int freq_of_element(int[] arr,int num) {
		
		int f=0;
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]==num)f++;
		}
		return f;
	}
	public static void frequency(int[] arr) {
		
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]!=-1) {
				int f=0;int t=arr[i];
				for(int j=0;j<arr.length;j++) {
					
					if(arr[j]==t) {f++;arr[j]=-1;}
				}
				System.out.println("Frequency of "+t+" "+f);
			}
			
		}
	}
	public static int[] removeDuplicate(int[] arr) {
		
		int[] ans=new int[arr.length];
		int pos=0;
		
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]!=-1) {
				int t=arr[i];
				for(int j=0;j<arr.length;j++) {
					
					if(arr[j]==t) {arr[j]=-1;}
				}
				ans[pos]=t;
				pos++;
				
			}
			
		}
		for(int i=pos;i<ans.length;i++)ans[i]=-1;
		return ans;
	}
	
	public static int[] addElementInIndex(int[] arr,int ele,int index) {
		
		int ans[]=new int[arr.length+1];
		int j=0;
		for(int i=0;i<ans.length;i++) {
			if(i==index) {
				ans[i]=ele;
			}
			else
				ans[i]=arr[j++];
		}
		
		return ans;
		
	}
	public static int[] replaceElementInIndex(int[] arr,int ele,int index) {
		int ans[]=new int[arr.length];
		int j=0;
		for(int i=0;i<ans.length;i++) {
			if(i==index) {
				ans[i]=ele;
			}
			else
				ans[i]=arr[j++];
		}
		
		return ans;
		
	}
	public static int[] removeElementFromIndex(int[] arr,int index) {
		int ans[]=new int[arr.length-1];
		int j=0,pos=-1;
		for(int i=0;i<ans.length;i++) {
			if(i==index) {
				pos=i;
			}
			else
				ans[i]=arr[j++];
		}
		for(int k=pos;k<ans.length;k++) {
			ans[k]=arr[j++];
		}
		
		return ans;
		
	}
	public static void main(String[] args) {
		
		int a[]= {11,22,33,44,55};
		int b[]= {12,13,14};
		
		int a2[]= {1,2,3};
		int b2[]= {4,5,6};
		
		
		//int[] ans=Numbers.evenNumber(a);
		
		
		//int[] r=Numbers.rev(a);
		//int[] r=Numbers.arrayDigiSum(a);
		
		int[] r=Numbers.zigzag(a, b);
	
		for(int i:r) 
			System.out.print(i+" ");
		System.out.println();
		int[] t=Numbers.zigzag(a2, b2);
		for(int i:t) 
			System.out.print(i+" ");
		
		
		System.out.println();
		
		int [] ans=Numbers.element(a);
		
		System.out.println("Max "+ans[0]+" Mini "+ans[1]);
		
		int[] ans2=Numbers.merge(a2, b2);
		System.out.println("Merged array :: ");
		for(int i:ans2)System.out.print(i+" ");
		System.out.println();
		
		int[] t2= {1,1,1,2,3,3,5,5,5,5};
		Numbers.frequency(t2);
		int[] t3= {1,1,1,2,3,3,5,5,5,5};
		ans2=Numbers.removeDuplicate(t3);
		
		System.out.println("Removed Duplicate elements");
		for(int i:ans2)if(i!=-1)System.out.print(i+" ");
		System.out.println();
		
		int[] test= {1,2,3,4,5,6};
		int[] ans3=addElementInIndex(test, 10, 5);
		System.out.println(Arrays.toString(ans3));
		//int[] test= {1,2,3,4,5,6};
		 ans3=replaceElementInIndex(test, 88, 5);
		System.out.println(Arrays.toString(ans3));
		
		 ans3=removeElementFromIndex(test, 3);
		System.out.println(Arrays.toString(ans3));
	}

}

package CoreJava;

import java.util.Arrays;
import java.util.regex.Matcher;

public class StringPrograms {

	public static String removeDigits(String s) {
		String res="";
		for(int i=0;i<s.length();i++) {
			char c=s.charAt(i);
			if(c>='0' && c<='9')continue;
			res+=c;
		}
		return res;
	}
	public static void count(String s){
		int count_alpha=0,count_digit=0,count_char=0;
		for(int i=0;i<s.length();i++) {
			char c=s.charAt(i);
			if(c>='0' && c<='9')count_digit++;
			else if((c>='a' && c<='z' ) || (c>='A' && c<='Z'))count_alpha++;
			else count_char++;
			
		}
	    System.out.println("Count of alphabet : "+count_alpha);
	    System.out.println("Count of digits : "+count_digit);
	    System.out.println("Count of special character : "+count_char);
	}
	public static String convert(String s)
	{
		s+=" ";
		Matcher m=Pattern.compile("[_ ]").matcher(s);
		
		return s.replaceAll("[_ ]",);

//		s+=" ";
//		String ans="";
//		String[] res=s.split(" ");
//		for(int i=0;i<res.length;i++) {
//			res[i]=res[i].substring(0,res[i].length()-1)+(""+res[i].charAt(res[i].length()-1)).toLowerCase();
//			ans+=res[i]+" ";
//			System.out.println("res "+res[i]);
//		}
//		
//		return ans;
	    //s.replaceAll("[A-Z] ",s.charAt(s.).toLowerCase());
		//s.split(" ") ->e.substring(0,e.length()-1)+(""+e.charAt(e.length()-1)).toLowerCase()
	}
	public static String toCamelCase(String s) {
		String res="";
		s=s.trim();
		s=" "+s;
		
		for(int i=1;i<s.length();i++) {
			char c=s.charAt(i);
			if(s.charAt(i-1)==' ') {
				res+=toUpperCase(c);
			}else
				res+=c;
		}
		
		return res.trim();
	}
	
	public static void countOfLength() {
		
		//to find how many alphabets present in the string
				String str="abc454%56^^yrtyr";
				
				int count=0;
				
				for(int i=0;i<str.length();i++) {
					char t=str.charAt(i);
					if((t>=97 && t<=122  ) || (t>=65 && t<='Z'))count++;
				}
				
				System.out.println(count);

		
	}
	public static void change() {
		String str="XYZ";
		String res="";
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			if(c>='A' && c<='Z')
			res+=toLowerCase(str.charAt(i));
			else if(c>='a' && c<='z')
				res+=toUpperCase(str.charAt(i));
			else
				res+=c;
		}
		
		System.out.println(res);
	}
	public static void trimText() {
		String s="XYZ";
		System.out.println(s.substring(1));
	}
	public static char toUpperCase(char c){
		return (char)(c-32);
	}
	public static char toLowerCase(char c) {
		return (char)(c+32);
	}
	public static void toCharArray() {
		String x="TREAT";
		char[] t=x.toCharArray();
		System.out.println(x.replaceAll("T", "V"));
		System.out.println(t);
	}
	public static boolean panagram() {
		String r="The quick brown fox jumps over the lazy dog".toLowerCase();
		
		for(int i=0;i<r.length();i++) {
			if((r.charAt(i)+"").indexOf("abcdefghijklmnopqrstuvwxyz")<-1)return false;
		}
		return true;
	}
	public static void frequency() {
		String r="The quick brown fox jumps over the lazy dog".toLowerCase();
		int[] freq=new int[26];
		
		for(int i=0;i<r.length();i++) {
			freq[r.charAt(i)]++;
					}
	
	}
	public static void main(String[] args) {
		System.out.println(convert("ABV dfg gfg"));
//		System.out.println((panagram()));
//		String s1="XYZ";
//		String s2="xyz";
//		if(s1.equalsIgnoreCase(s2)) {
//			System.out.println("same");
//		}
//		System.out.println(toCamelCase("aBC"));
	}
    
	public static void display2() {
		String s="hello world";
		String[] r=s.split(" ");
	
		for(int i=0;i<r.length;i++)r[i]=new StringBuffer(r[i]).reverse().toString();
		
		System.out.println(r);
		
	}
	static void display() {
		StringBuffer s4=new StringBuffer("xyz abc");
		s4.replace(0, 2, "hii");
		System.out.println(s4);
	}
}

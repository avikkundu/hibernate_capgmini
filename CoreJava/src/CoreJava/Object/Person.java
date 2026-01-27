package CoreJava.Object;

import java.util.Objects;

public class Person {

	private int id;
	private String name;
	
	Person(int id,String name){
		this.name=name;
		this.id=id;
	}
	@Override
	public String toString() {return "id : "+id+" name: "+name;}
	
	@Override
	public int hashCode() { 
		return Objects.hash(id,name);
	}
	
	@Override
	public boolean equals(Object o) {
		if(this==o)return true;
		if(o==null || o.getClass()!=this.getClass()) {
			return false;
		}
		return ((Person)o).id==this.id;
	}
	public static void main(String[] args) {
		
		Person ob=new Person(1,"Arnav");
		System.out.println(ob);
		System.out.println(ob.toString());
		
		Person arr[]=new Person[3];
		
		for(int i=0;i<3;i++)arr[i]=new Person(2,"Rounak");
		for(int i=0;i<3;i++)System.out.println(arr[i]);
		
		for(int i=0;i<3;i++)System.out.println(arr[i].hashCode());
		
		for(int i=0;i<3;i++) {
			for(int j=i+1;j<3;j++) {
			if(arr[i].hashCode()==arr[j].hashCode()) {
				System.out.println("Equals");
				System.out.println(arr[i]);
				System.out.println(arr[j]);
			}}
		}
		
	    

	}

}

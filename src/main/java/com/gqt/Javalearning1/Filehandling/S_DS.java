package com.gqt.Javalearning1.Filehandling;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Cricketer implements Serializable{
	String name;
	String country;
	transient int runs;
	int wickets;
	transient int catches;
	

public Cricketer(String name,String country,int runs,int wickets,int catches) {
	super();
	this.name=name;
	this.country=country;
	this.runs=runs;
	this.wickets=wickets;
	this.catches=catches;
}
void display() {
	System.out.println("Name : "+name);
	System.out.println("Country : "+country);
	System.out.println("Runs : "+runs);
	System.out.println("Wickets: "+wickets);
	System.out.println("Catches: "+catches);
}
}
class S_DS {

	public static void main(String[] args) throws IOException , ClassNotFoundException {
		//Serialization
		/*Cricketer c1=new Cricketer("Virat","India",19000,20,300);
		c1.display();
		String p1="D:\\Advance Java\\File Handling\\Serializable\\Cricketer.txt";
		FileOutputStream fos = new FileOutputStream(p1);
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		oos.writeObject(c1);*/
		
		//De-Serialization
		String p1="D:\\Advance Java\\File Handling\\Serializable\\Cricketer.txt";
		FileInputStream fis=new FileInputStream(p1);
		ObjectInputStream ois =new ObjectInputStream(fis);
		Cricketer c1 =(Cricketer)ois.readObject();
		c1.display();
		
		
		
		
		

	}

}


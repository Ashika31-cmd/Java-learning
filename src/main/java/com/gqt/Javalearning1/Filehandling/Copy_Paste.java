package com.gqt.Javalearning1.Filehandling;
import java.io.*;
public class Copy_Paste {

	public static void main(String[] args) throws IOException {
		String p1="D:\\Advance Java\\File Handling\\Program 1\\Input.txt";
		String p2="D:\\Advance Java\\File Handling\\Program 1\\Output.txt";
		
		FileInputStream fis=new FileInputStream(p1);
		int temp;
		FileOutputStream fos=new FileOutputStream(p2);
		
		while((temp=fis.read())!= -1) {
			fos.write(temp);
		}
		fos.close();
		fis.close();

	}

}

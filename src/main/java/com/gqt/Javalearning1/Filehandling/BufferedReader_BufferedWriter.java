package com.gqt.Javalearning1.Filehandling;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
public class BufferedReader_BufferedWriter {

	public static void main(String[] args) throws IOException {
		

		

						String p1="D:\\Advance Java\\File Handling\\Program 2\\File_reader.txt";
				String p2="D:\\Advance Java\\File Handling\\Program 2\\File_writer.txt";
				
				FileReader fr=new FileReader(p1);
				BufferedReader br =new BufferedReader(fr);
				
				int temp;
				FileWriter fw=new FileWriter(p2);
				BufferedWriter bw=new BufferedWriter(fw);
				
		     while((temp=br.read())!=-1) {
		    	 bw.write(temp);
		    	 
		     }
		     bw.close();
		     br.close();
		     fw.close();
		     fr.close();// TODO Auto-generated method stub

	}

}

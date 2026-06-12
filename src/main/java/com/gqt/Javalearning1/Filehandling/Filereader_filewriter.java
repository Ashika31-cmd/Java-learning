package com.gqt.Javalearning1.Filehandling;


import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Filereader_filewriter {

	public static void main(String[] args) throws IOException {
		String p1="D:\\Advance Java\\File Handling\\Program 2\\File_reader.txt";
		String p2="D:\\Advance Java\\File Handling\\Program 2\\File_writer.txt";
		
		FileReader fr=new FileReader(p1);
		int temp;
		FileWriter fw=new FileWriter(p2);
		
     while((temp=fr.read())!=-1) {
    	 fw.write(temp);
    	 
     }
     fw.close();
     fr.close();
	}

}

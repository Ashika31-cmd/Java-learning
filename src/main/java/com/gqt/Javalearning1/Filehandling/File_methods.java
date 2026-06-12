package com.gqt.Javalearning1.Filehandling;

import java.io.File;
import java.io.IOException;

public class File_methods {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
 String p1="D:\\Advance Java\\File Handling\\Built-in.txt";
 File f1=new File(p1);
 f1.createNewFile();//create the file specified in the path
 System.out.println(f1.exists());//checks if the file in the path is present or not
 System.out.println(f1.canExecute());//checks if the file is have execute rights
 System.out.println(f1.canWrite());//checks if the file is have write access 
 System.out.println(f1.canRead());//check if the file is have read rights
 System.out.println(f1.getAbsolutePath());//display the file path
 System.out.println(f1.getCanonicalPath());//display the file path
 System.out.println(f1.getFreeSpace());//display the space unallocated in bytes
 System.out.println(f1.getName());//display the file name
 System.out.println(f1.getParent());//display the root path
 System.out.println(f1.getPath());//display the file path
 System.out.println(f1.getTotalSpace());//display the total available space in bytes
 System.out.println(f1.getUsableSpace());//display the used space in bytes 
 System.out.println(f1.hashCode());//display unique code for the file
 System.out.println(f1.isAbsolute());//checks if it is an absolute path
 System.out.println(f1.isDirectory());//checks if the path points to Directory
 System.out.println(f1.isFile());//checks if the path points to the file
 System.out.println("Hidden: " + f1.isHidden());//checks if the path points to the hidden file
 File f2=new File("D:\\Advance Java\\File Handling\\Built-in1.txt");
 System.out.println(f2.isHidden());
 System.out.println(f1.lastModified());//last modified value in terms of long 
 System.out.println(f1.length());//prints the total number of char in the file
// File f3=new File("D:\\Advance Java\\File Handling\\Built-in2.txt");
 //System.out.println(f1.renameTo(f3));
// System.out.println(f1.exists());
 
 
	}

}

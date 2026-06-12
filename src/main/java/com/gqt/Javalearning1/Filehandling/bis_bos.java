package com.gqt.Javalearning1.Filehandling;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class bis_bos {
			public static void main(String[] args) throws IOException {
				String p1="D:\\Advance Java\\File Handling\\BufferedReader_BufferWriter\\BufferedReader.txt";
				String p2="D:\\Advance Java\\File Handling\\BufferedReader_BufferWriter\\BufferedWriter.txt";
				
				FileInputStream fis=new FileInputStream(p1);
				BufferedInputStream bis =new BufferedInputStream(fis);
				int temp;
				FileOutputStream fos=new FileOutputStream(p2);
				BufferedOutputStream bos=new BufferedOutputStream(fos);
				while((temp=bis.read())!= -1) {
					bos.write(temp);
				}
				bos.close();
				bis.close();
				fos.close();
				fis.close();

			}

		}


	

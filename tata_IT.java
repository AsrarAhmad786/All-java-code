package com.all_communication.tataproj;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

import com.all_interface.tataproj.tata;
import com.all_interface.tataproj.tata.B;
public interface tata_IT extends tata {
    
    class A{
    	
         public void m1(){
        	 B.m2();
        	 Scanner sc=new Scanner(System.in);
        	 System.out.println("enter company name[tcs=>abc/excel=>bbc/edg=>ccc]");
        	 String filename=sc.next();
        	 BufferedReader br;
			try {
				br = new BufferedReader(new FileReader(filename));
			 
        	 System.out.println("company_details");
        	 String line;
  	         
				while((line=br.readLine())!= null) {
					 System.out.println(line);
				}
			}
			 catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			}
}
   
   
}

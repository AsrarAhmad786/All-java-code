package com.all_communication.tataproj;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
import com.all_interface.tataproj.tata;
public interface machanical extends tata {
	 class A{
         public void m1(){
        	 B.m2();
        	 Scanner sc=new Scanner(System.in);
        	 System.out.println("enter company name[car=>sss/bike=>rrr/agreculturemachine=>nnn]");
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

	void Tata_rod();
   
}

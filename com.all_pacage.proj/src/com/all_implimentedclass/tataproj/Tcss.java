package com.all_implimentedclass.tataproj;

import java.util.Scanner;

import com.all_communication.tataproj.subpac.tcss_IT;
import com.all_communication.tataproj.tata_IT.A;

public   class Tcss implements tcss_IT {
    
	   public void software() {
		   A a=new A();
			 a.m1();
			System.out.println("java s/w====>price=1909");
			System.out.println("python s/w====>price=678462");
			System.out.println("c# s/w====>price=4556554");
			System.out.println("rubby s/w====>price=3433");
			System.out.println("kotlin s/w====>price=908809");
			System.out.println("duker s/w====>price=346778");
			System.out.println("newtech s/w====>price=9990");
			 Scanner sc=new Scanner(System.in);
			 System.out.println("enter programing language name");
			switch(sc.next().toLowerCase()) {
			case"java":System.out.println("send your catlog----------- discount 10%");
				break;
			case"python":System.out.println("send your catlog----------- discount 2%");
				break;
			case"rubby":System.out.println("send your catlog----------- discount 4%");
				break;
			case"c#":System.out.println("send your catlog----------- discount 9%");
				break;
			case"kotlin":System.out.println("send your catlog----------- discount 21%");
				break;
			case"Duker":System.out.println("send your catlog----------- discount 43%");
				break;
			case"newtach":System.out.println("send your catlog----------- discount 23%");
				break;
			 default:
				 System.out.println("no match");
			}
		}
	   
	     public void ecom_website() {
	    	 A a=new A();
			 a.m1();
			System.out.println("htmlcss apps====>price=100909");
			System.out.println("python apps====>price=25678462");
			System.out.println("c# apps====>price=4556554");
			System.out.println("rubby apps====>price=343553");
			System.out.println("kotlin apps====>price=5547576");
			System.out.println("duker apps====>price=34546778");
			System.out.println("newtech apps====>price=999990");
			 Scanner sc=new Scanner(System.in);
			 System.out.println("enter programing language name");
			switch(sc.next().toLowerCase()) {
			case"htmlcss":System.out.println("send your catlog----------- discount 10%");
				break;
			case"python":System.out.println("send your catlog----------- discount 2%");
				break;
			case"rubby":System.out.println("send your catlog----------- discount 4%");
				break;
			case"c#":System.out.println("send your catlog----------- discount 9%");
				break;
			case"kotlin":System.out.println("send your catlog----------- discount 21%");
				break;
			case"Duker":System.out.println("send your catlog----------- discount 43%");
				break;
			case"newtach":System.out.println("send your catlog----------- discount 23%");
				break;
			 default:
				 System.out.println("no match");
			}
		}
	     }
	
	


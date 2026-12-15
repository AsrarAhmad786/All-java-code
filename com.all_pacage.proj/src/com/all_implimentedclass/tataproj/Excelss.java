package com.all_implimentedclass.tataproj;
import java.io.IOException;
import java.util.Scanner;

import com.all_communication.tataproj.subpac.Tata_excel_IT;
public    class Excelss implements Tata_excel_IT {
	public void apps(){
		A a=new A();
		 a.m1();
		System.out.println("java apps====>price=100909");
		System.out.println("python apps====>price=25678462");
		System.out.println("c# apps====>price=4556554");
		System.out.println("rubby apps====>price=343553");
		System.out.println("kotlin apps====>price=5547576");
		System.out.println("duker apps====>price=34546778");
		System.out.println("newtech apps====>price=999990");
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
	   public void iot() {
		   A a=new A();
			 a.m1();
		   System.out.println("homeball iot====>price=109");
			System.out.println("cardoor iot====>price=8462");
			System.out.println("light iot====>price=554");
			System.out.println("fan iot====>price=353");
			System.out.println("camra iot====>price=506");
			System.out.println("alexa iot====>price=778");
			System.out.println("toto iot====>price=990");
			 Scanner sc=new Scanner(System.in);
			 System.out.println("enter iot name");
			switch(sc.next().toLowerCase()) {
			case"homeball":System.out.println("send your catlog----------- discount 10%");
				break;
			case"cardoor":System.out.println("send your catlog----------- discount 2%");
				break;
			case"light":System.out.println("send your catlog----------- discount 4%");
				break;
			case"camra":System.out.println("send your catlog----------- discount 9%");
				break;
			case"alexa":System.out.println("send your catlog----------- discount 21%");
				break;
			case"toto":System.out.println("send your catlog----------- discount 43%");
				break;
			 default:
				 System.out.println("no match");
			}
	   }
	 
	
	
}

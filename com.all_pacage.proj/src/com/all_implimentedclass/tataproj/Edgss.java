package com.all_implimentedclass.tataproj;

import java.util.Scanner;

import com.all_communication.tataproj.subpac.Edg_IT;
import com.all_communication.tataproj.tata_IT.A;
public    class Edgss implements Edg_IT {
	public void dssoftware() 
	{A a=new A();
	 a.m1();
	   System.out.println("homeball Ai====>price=109");
		System.out.println("cardoor Ai====>price=8462");
		System.out.println("light Ai====>price=554");
		System.out.println("fan Ai====>price=353");
		System.out.println("camra Ai====>price=506");
		System.out.println("alexa Ai====>price=778");
		System.out.println("toto Ai====>price=990");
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

	   public void game() {		
		   A a=new A();
		    a.m1();
		System.out.println("java game====>price=100909");
		System.out.println("python game====>price=25678462");
		System.out.println("c# game====>price=4556554");
		System.out.println("rubby game====>price=343553");
		System.out.println("kotlin game====>price=5547576");
		System.out.println("duker vgame====>price=34546778");
		System.out.println("newtech game====>price=999990");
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
		}}  
	 
	
	
}

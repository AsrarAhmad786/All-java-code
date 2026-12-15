package com.all_implimentedclass.tataproj;

import java.util.Scanner;

import com.all_communication.tataproj.subpac.TataSky;
import com.all_communication.tataproj.tata_IT.A;

public class Tata_skytv implements TataSky {

	@Override
	public void Tv() {
		 A a=new A();
		 a.m1();
		System.out.println("SONY tv====>price=1909");
		System.out.println("MICRO tv ====>price=67462");
		System.out.println("warpool tv ====>price=45554");
		System.out.println("lg tv====>price=3433");
		System.out.println(" haier tv====>price=9009");
		System.out.println("dout tv====>price=3408");
		System.out.println("prince tv====>price=9990");
		 Scanner sc=new Scanner(System.in);
		 System.out.println("enter tv name  for discount");
		switch(sc.next().toLowerCase()) {
		case"sony":System.out.println("send your catlog----------- discount 10%");
			break;
		case"micro":System.out.println("send your catlog----------- discount 2%");
			break;
		case"lg":System.out.println("send your catlog----------- discount 4%");
			break;
		case"warpool":System.out.println("send your catlog----------- discount 9%");
			break;
		case"haier":System.out.println("send your catlog----------- discount 21%");
			break;
		case"dout":System.out.println("send your catlog----------- discount 43%");
			break;
		case"prince":System.out.println("send your catlog----------- discount 23%");
			break;
		 default:
			 System.out.println("no match");
		}
	}
   
	

	@Override
	public void RchargeTV() {
		 A a=new A();
		 a.m1();
		System.out.println("SONY tv====>price=1909");
		System.out.println("MICRO tv ====>price=67462");
		System.out.println("warpool tv ====>price=45554");
		System.out.println("lg tv====>price=3433");
		System.out.println(" haier tv====>price=9009");
		System.out.println("dout tv====>price=3408");
		System.out.println("prince tv====>price=9990");
		 Scanner sc=new Scanner(System.in);
		 System.out.println("enter tv name for discount");
		switch(sc.next().toLowerCase()) {
		case"sony":System.out.println("send your catlog----------- discount 10%");
			break;
		case"micro":System.out.println("send your catlog----------- discount 2%");
			break;
		case"lg":System.out.println("send your catlog----------- discount 4%");
			break;
		case"warpool":System.out.println("send your catlog----------- discount 9%");
			break;
		case"haier":System.out.println("send your catlog----------- discount 21%");
			break;
		case"dout":System.out.println("send your catlog----------- discount 43%");
			break;
		case"prince":System.out.println("send your catlog----------- discount 23%");
			break;
		 default:
			 System.out.println("no match");
		}
	}

}

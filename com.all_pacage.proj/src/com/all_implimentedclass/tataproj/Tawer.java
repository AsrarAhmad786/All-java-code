package com.all_implimentedclass.tataproj;

import java.util.Scanner;

import com.all_communication.tataproj.subpac.Tata_tawors;
import com.all_communication.tataproj.tata_Tellicome.A;

public class Tawer implements Tata_tawors {
	@Override
	public void internetApp() {
		 A a=new A();
		 a.m1();
		System.out.println("facebook====>price=free");
		System.out.println("instagram====>price=free");
		System.out.println("teligram ====>price=free");
		System.out.println("twiter====>price=free");
		System.out.println(" youtub====>price=free");
		System.out.println("tik tak====>price=free");
		System.out.println("zoom====>price=free");
		 Scanner sc=new Scanner(System.in);
		 System.out.println("enter paid version name for discount");
		switch(sc.next().toLowerCase()) {
		case"zoom":System.out.println("send your catlog---price=1000/monthly-------- discount 10%");
			break;
		case"tik tak":System.out.println("send your catlog--price=500/monthly-------- discount 2%");
			break;
		case"youtub":System.out.println("send your catlog---price=1200/monthly------- discount 4%");
			break;
		case"teligram":System.out.println("send your catlog--price=210/monthly-------- discount 9%");
			break;
		case"twiter":System.out.println("send your catlog----price=678/monthly------ discount 21%");
			break;
		case"instagram":System.out.println("send your catlog------price=1234/monthly---- discount 43%");
			break;
		case"facebook":System.out.println("send your catlog---price=1234/monthly------- discount 23%");
			break;
		 default:
			 System.out.println("no match");
		}

	}

	@Override
	public void Mobiletawar() {
		 A a=new A();
		 a.m1();
		System.out.println("airtel====>price=188909");
		System.out.println("aircel ====>price=608862");
		System.out.println("jio ====>price=45004");
		System.out.println("idea====>price=8988933");
		System.out.println(" VI====>price=989899");
		System.out.println("docomo====>price=389848");
		System.out.println("bsnl====>price=98900");
		 Scanner sc=new Scanner(System.in);
		 System.out.println("enter tawer name  for discount");
		switch(sc.next().toLowerCase()) {
		case"airtel":System.out.println("send your catlog----------- discount 10%");
			break;
		case"aircel":System.out.println("send your catlog----------- discount 2%");
			break;
		case"jio":System.out.println("send your catlog----------- discount 4%");
			break;
		case"idea":System.out.println("send your catlog----------- discount 9%");
			break;
		case"bsnl":System.out.println("send your catlog----------- discount 21%");
			break;
		case"vi":System.out.println("send your catlog----------- discount 43%");
			break;
		case"docomo":System.out.println("send your catlog----------- discount 23%");
			break;
		 default:
			 System.out.println("no match");
		}

	}

}

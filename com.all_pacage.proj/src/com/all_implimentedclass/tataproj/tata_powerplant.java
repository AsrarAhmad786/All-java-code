package com.all_implimentedclass.tataproj;

import java.util.Scanner;

import com.all_communication.tataproj.subpac.Tata_PowerPlant;
import com.all_communication.tataproj.tata_Tellicome.A;

public class tata_powerplant implements Tata_PowerPlant {

	 
	@Override
	public void Satalight() {
		A a=new A();
		 a.m1();
		System.out.println("br1====>price=188909");
		System.out.println("br2 ====>price=608862");
		System.out.println("br3 ====>price=45004");
		System.out.println("ak1====>price=8988933");
		System.out.println(" ak2====>price=989899");
		System.out.println("ak3====>price=389848");
		System.out.println("bj5====>price=98900");
		 Scanner sc=new Scanner(System.in);
		 System.out.println("enter satlites name  for discount");
		switch(sc.next().toLowerCase()) {
		case"br1":System.out.println("send your catlog----------- discount 10%");
			break;
		case"br2":System.out.println("send your catlog----------- discount 2%");
			break;
		case"br3":System.out.println("send your catlog----------- discount 4%");
			break;
		case"ak1":System.out.println("send your catlog----------- discount 9%");
			break;
		case"ak2":System.out.println("send your catlog----------- discount 21%");
			break;
		case"ak3":System.out.println("send your catlog----------- discount 43%");
			break;
		case"bj5":System.out.println("send your catlog----------- discount 23%");
			break;
		 default:
			 System.out.println("no match");
		}

	}


	

	@Override
	public void solarplate() {
		A a=new A();
		 a.m1();
		System.out.println("solertech====>price=188909");
		System.out.println("solergrid ====>price=608862");
		System.out.println("solernava ====>price=45004");
		System.out.println("soleredge====>price=8988933");
		System.out.println(" solercore====>price=989899");
		System.out.println("solerrise====>price=389848");
		System.out.println("solerfog====>price=98900");
		 Scanner sc=new Scanner(System.in);
		 System.out.println("enter soler name  for discount");
		switch(sc.next().toLowerCase()) {
		case"solertech":System.out.println("send your catlog----------- discount 10%");
			break;
		case"solergrid":System.out.println("send your catlog----------- discount 2%");
			break;
		case"solerfog":System.out.println("send your catlog----------- discount 4%");
			break;
		case"solercore":System.out.println("send your catlog----------- discount 9%");
			break;
		case"solernava":System.out.println("send your catlog----------- discount 21%");
			break;
		case"solerrise":System.out.println("send your catlog----------- discount 43%");
			break;
		case"soleredge":System.out.println("send your catlog----------- discount 23%");
			break;
		 default:
			 System.out.println("no match");
		}

	}


	

	@Override
	public void dame() {
		A a=new A();
		 a.m1();
		 System.out.println("bluevelly dam ====>price=608862");
		System.out.println("iron dam ====>price=45004");
		System.out.println("northshore dam====>price=8988933");
		System.out.println(" setu dam====>price=989899");
		System.out.println("ganga dam====>price=389848");
		System.out.println("yamuna dam====>price=98900");
		System.out.println("ludhiyana dam====>price=98900");
		 Scanner sc=new Scanner(System.in);
		 System.out.println("enter tawer name  for discount");
		switch(sc.next().toLowerCase()) {
		case"ganga":System.out.println("send your catlog----------- discount 10%");
			break;
		case"yamuna":System.out.println("send your catlog----------- discount 2%");
			break;
		case"setu":System.out.println("send your catlog----------- discount 4%");
			break;
		case"iron":System.out.println("send your catlog----------- discount 9%");
			break;
		case"northshore":System.out.println("send your catlog----------- discount 21%");
			break;
		case"bluevelly":System.out.println("send your catlog----------- discount 43%");
			break;
		case"ludhiyana":System.out.println("send your catlog----------- discount 23%");
			break;
		 default:
			 System.out.println("no match");
		}

	}


	}



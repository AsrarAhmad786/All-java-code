package com.all_implimentedclass.tataproj;

import java.util.Scanner;

import com.all_Torism.tataproj.tata_travels.A;
import com.all_communication.tataproj.subpac.foodconsuption;

public class Food_tata implements foodconsuption {

	@Override
	public void tatatea() {
		A a=new A();
		 a.m1();
		System.out.println("tea====>price=189");
		System.out.println("tulshi_tea====>price=602");
		System.out.println("adrak_tea ====>price=404");
		System.out.println("lemone_tea====>price=83");
		System.out.println("golmirich_tea====>price=999");
		System.out.println("cofee_tea====>price=348");
		System.out.println("milk_tea====>price=9900");
		 Scanner sc=new Scanner(System.in);
		 System.out.println("enter tea name  for discount");
		switch(sc.next().toLowerCase()) {
		case"tea":System.out.println("send your catlog----------- discount 10%");
			break;
		case"tulshi_tea":System.out.println("send your catlog----------- discount 2%");
			break;
		case"adrak_tea":System.out.println("send your catlog----------- discount 4%");
			break;
		case"lemone_tea":System.out.println("send your catlog----------- discount 9%");
			break;
		case"golmirich_tea":System.out.println("send your catlog----------- discount 21%");
			break;
		case"cofee_tea":System.out.println("send your catlog----------- discount 43%");
			break;
		case"milk_tea":System.out.println("send your catlog----------- discount 23%");
			break;
		 default:
			 System.out.println("no match");
		}

	}
	

	@Override
	public void tatabesleri() {
		A a=new A();
		 a.m1();
		System.out.println("normalwater====>price=189");
		System.out.println("alkalinewater====>price=602");
		System.out.println("sweetwater ====>price=404");
		 Scanner sc=new Scanner(System.in);
		 System.out.println("enter  water name  for discount");
		switch(sc.next().toLowerCase()) {
		case"normalwater":System.out.println("send your catlog----------- discount 10%");
			break;
		case"alkalinewater":System.out.println("send your catlog----------- discount 2%");
			break;
		case"sweetwater":System.out.println("send your catlog----------- discount 4%");
			break;
		 default:
			 System.out.println("no match");
		}
	}


	 

	@Override
	public void goodearth() {
		A a=new A();
		 a.m1();
		System.out.println("babyt====>price=189");
		System.out.println("chocho====>price=602");
		System.out.println("nimta ====>price=404");
		 Scanner sc=new Scanner(System.in);
		 System.out.println("enter  name  for discount");
		switch(sc.next().toLowerCase()) {
		case"babyt":System.out.println("send your catlog----------- discount 10%");
			break;
		case"chocho":System.out.println("send your catlog----------- discount 2%");
			break;
		case"nimta":System.out.println("send your catlog----------- discount 4%");
			break;
		 default:
			 System.out.println("no match");
		}
	}


	@Override
	public void vitax() {
		A a=new A();
		 a.m1();
		System.out.println("gota====>price=189");
		System.out.println("lota====>price=602");
		System.out.println("nota ====>price=404");
		 Scanner sc=new Scanner(System.in);
		 System.out.println("enter  name  for discount");
		switch(sc.next().toLowerCase()) {
		case"gota":System.out.println("send your catlog----------- discount 10%");
			break;
		case"lota":System.out.println("send your catlog----------- discount 2%");
			break;
		case"nota":System.out.println("send your catlog----------- discount 4%");
			break;
		 default:
			 System.out.println("no match");
		}

	}
	

	 

	@Override
	public void tatasalt() {
		A a=new A();
		 a.m1();
		System.out.println("sea_salt====>price=189");
		System.out.println("manual_salt====>price=602");
		System.out.println("animal_salt ====>price=404");
		System.out.println("tree_salt====>price=83");
		System.out.println("black_salt====>price=999");
		System.out.println("refine_salt====>price=348");
		System.out.println("fish_salt====>price=9900");
		 Scanner sc=new Scanner(System.in);
		 System.out.println("enter salt name  for discount");
		switch(sc.next().toLowerCase()) {
		case"sea_salt":System.out.println("send your catlog----------- discount 10%");
			break;
		case"manual_salt":System.out.println("send your catlog----------- discount 2%");
			break;
		case"animal_salt":System.out.println("send your catlog----------- discount 4%");
			break;
		case"tree_salt":System.out.println("send your catlog----------- discount 9%");
			break;
		case"black_salt":System.out.println("send your catlog----------- discount 21%");
			break;
		case"refine_salt":System.out.println("send your catlog----------- discount 43%");
			break;
		case"fish_salt":System.out.println("send your catlog----------- discount 23%");
			break;
		 default:
			 System.out.println("no match");
		}

	}
	}



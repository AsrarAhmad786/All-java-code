package com.all_implimentedclass.tataproj;

import java.util.Scanner;

import com.all_communication.tataproj.machanical.A;
import com.all_communication.tataproj.subpac.Airline;

public class Airline_ALl implements Airline {

	@Override
	public void tataairindia() {
		A a=new A();
		 a.m1();
		System.out.println("tata_indigo====>price=19889");
		System.out.println("tata_air====>price=69802");
		System.out.println("tata_bulk====>price=498904");
		 Scanner sc=new Scanner(System.in);
		 System.out.println("enter  name  for discount");
		switch(sc.next().toLowerCase()) {
		case"tata_indigo":System.out.println("send your catlog----------- discount 10%");
			break;
		case"tata_bulk":System.out.println("send your catlog----------- discount 2%");
			break;
		case"tata_air":System.out.println("send your catlog----------- discount 4%");
			break;
		 default:
			 System.out.println("no match");
		}
	}
}

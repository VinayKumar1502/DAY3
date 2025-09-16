package com.codegnan.javafundamentals;

import java.util.Scanner;

public class SimpleInterest {

	public static void main(String[] args) {
		Scanner scanner= new Scanner(System.in);
		System.out.println("Enter Principle");
		double Principle=scanner.nextDouble();
		System.out.println("Enter Time");
		int time = scanner.nextInt();
		System.out.println("Enter rate");
		double rate=scanner.nextDouble();
		double SimpleInterest=(Principle*time*rate)/100;
		double totalAmount=Principle + SimpleInterest;
		System.out.println("Simple interest:"+SimpleInterest);
		System.out.println("Total Amount:"+totalAmount);
		scanner.close();
		
	}

}

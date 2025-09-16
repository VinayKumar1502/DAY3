package com.codegnan.javafundamentals;

import java.util.Scanner;
import java.lang.Math;


public class InterestCalculator {

	public static void main(String[] args) {
		Scanner scanner= new Scanner(System.in);
		System.out.println("Enter Principle");
		double Principle=scanner.nextDouble();
		System.out.println("Enter Time");
		int time = scanner.nextInt();
		System.out.println("Enter rate");
		double rate=scanner.nextDouble();
		int n =scanner.nextInt();
		System.out.println("Enter Number");
		double SimpleInterest=(Principle*time*rate)/100;
		double CompoundInterest=Principle*Math.pow((1+rate/n),(n*time));
		System.out.println("Simple interest:"+SimpleInterest);
		System.out.println("CompoundInterest:"+CompoundInterest);
		scanner.close();

	}

}

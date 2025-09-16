package com.codegnan.javafundamentals;

import java.util.Scanner;

public class AreaOfTriangle {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Base");
		int bass=scanner.nextInt();
		System.out.println("Enter Height");
		int height=scanner.nextInt();
		double area=0.5*bass*height;
		System.out.println("Area of Triangle:" +area);
		scanner.close();
	}

}

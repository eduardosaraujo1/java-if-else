package com.eduardosaraujo1.intmath;

import java.util.Scanner;

public class SubtractTwoNumbers implements Equation {
	private double A;
	private double B;
	
	public SubtractTwoNumbers(Scanner scan) {
		System.out.print("Digite o primeiro número: ");
		this.A = scan.nextDouble();
		System.out.print("Digite o segundo número: ");
		this.B = scan.nextDouble();
	}
	
	@Override
	public double resolve() {
		return A - B;
	}
}

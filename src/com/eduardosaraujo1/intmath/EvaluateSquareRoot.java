package com.eduardosaraujo1.intmath;

import java.util.Scanner;
import java.lang.Math;

public class EvaluateSquareRoot implements Equation {
	private double A;
	
	public EvaluateSquareRoot(Scanner scan) {
		System.out.print("Digite o número: ");
		A = scan.nextDouble();
	}
	
	@Override
	public double resolve() {
		return (double) Math.sqrt(A);
	}
}

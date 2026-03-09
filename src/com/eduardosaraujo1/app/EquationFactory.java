package com.eduardosaraujo1.app;

import java.util.Scanner;

import com.eduardosaraujo1.intmath.AddTwoNumbers;
import com.eduardosaraujo1.intmath.DivideTwoNumbers;
import com.eduardosaraujo1.intmath.Equation;
import com.eduardosaraujo1.intmath.EvaluateSquareRoot;
import com.eduardosaraujo1.intmath.MultiplyTwoNumbers;
import com.eduardosaraujo1.intmath.SubtractTwoNumbers;

public class EquationFactory {
	private Scanner scan;
	
	public EquationFactory(Scanner scan) {
		this.scan = scan;
	}
	
	public Equation fromId(int num) {
		Equation e;
		
		switch (num) {
			case 1:
				e = new AddTwoNumbers(scan);
				break;
			case 2:
				e = new SubtractTwoNumbers(scan);
				break;
			case 3:
				e = new MultiplyTwoNumbers(scan);
				break;
			case 4:
				e = new DivideTwoNumbers(scan);
				break;
			case 5:
				e = new EvaluateSquareRoot(scan);
				break;
			default:
				throw new RuntimeException("Invalid number");
		}
		
		return e;
	}
}

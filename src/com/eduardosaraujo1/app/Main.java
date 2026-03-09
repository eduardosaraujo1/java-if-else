package com.eduardosaraujo1.app;

import java.util.Scanner;

import com.eduardosaraujo1.intmath.Equation;

public class Main {
	/**
	* <p>Faça um programa que mostre o menu de opções a seguir, receba a opção do
	* usuário e os dados necessários para executar cada operação. Obrigatório o uso
	* do switch/case.</p>
	* Menu de opções:
	* <ol>
	* <li>1. Somar dois números.</li>
	* <li>2. Subtrair dois números</li>
	* <li>3. Multiplicar dois números</li>
	* <li>4. Dividir dois números</li>
	* <li>5. Raiz quadrada de um número</li>
	* </ol>
	* Digite a opção desejada. 
	*/
	public static void main(String[] args) {
		final Scanner scan = new Scanner(System.in);
		final EquationFactory equationFactory = new EquationFactory(scan);
		
		Equation selectedEquation;
		
		System.out.print("""
		Menu de opções:
		1. Somar dois números.
		2. Subtrair dois números
		3. Multiplicar dois números
		4. Dividir dois números
		5. Raiz quadrada de um número
		Digite a opção desejada:
		> """);
		
		selectedEquation = equationFactory.fromId(scan.nextInt());
		
		System.out.println("Resultado: " + selectedEquation.resolve());
		
		scan.close();
	}
}
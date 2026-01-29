/*
 *	Author:
 *  Date:
 * 	Collaborator(s):
*/
import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Employee michael = new Employee();
		Employee Dwight = new Employee(1987, "Dwight", "Schrute", 4416.66);
		Employee Jim = new Employee(2474, "Jim", "Halpert", 4416.66);
		Employee Pam = new Employee(2011, "Pam", "Beesly", 2250);
		Employee Bob = new Employee(1, "Bob", "Joe", 1);
		michael.raiseSalary(1);
		Dwight.raiseSalary(1);
		Jim.raiseSalary(2);
		Pam.raiseSalary(3);
		Bob.raiseSalary(10000);
		michael.employeeToString();
		System.out.println(michael.getAnnualSalary());
		Dwight.employeeToString();
		System.out.println(Dwight.getAnnualSalary());
		Jim.employeeToString();
		System.out.println(Jim.getAnnualSalary());
		Pam.employeeToString();
		System.out.println(Pam.getAnnualSalary());
		Bob.employeeToString();
		System.out.println(Bob.getAnnualSalary());
	}
}

package Program;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import entities.employee;

public class Program {

	public static void main(String[] args) {
		
		List<employee> list = new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		
		System.out.print("How many employees will be registered?");
		int n = sc.nextInt();
		System.out.println();
		
		int id;
		String name;
		double salary;
		
		for(int i = 0; i < n; i++) {
			System.out.println("Employee #" + i+1);
			System.out.print("Id: ");
			id = sc.nextInt();
			System.out.print("Name: ");
			sc.nextLine();
			name = sc.nextLine();
			System.out.print("Salary: ");
			salary = sc.nextDouble();
			
			list.add(new employee(id, name, salary));
			System.out.println();
		}
		
		System.out.print("Enter the employee id that will have salary increese: ");
		int response = sc.nextInt();
		System.out.print("Enter the percentage: ");
		double percentage = sc.nextInt();
		System.out.println();
		
		for(employee x : list) {
			if(x.getId() == response) {
				double newSalary = x.getSalary() + ((x.getSalary()*percentage)/100);
				x.setSalary(newSalary);
			}
		}
		
		System.out.println("List of employees:");
		for(employee x : list) {
			System.out.println(x);
		}
	}

}

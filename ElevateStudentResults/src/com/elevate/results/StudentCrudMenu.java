package com.elevate.results;

import java.util.Scanner;

public class StudentCrudMenu {

	public static void main(String[] args) {
		StudentCrud operations = new StudentCrud();
		Scanner in = new Scanner(System.in);
		operations.createStudent();
		boolean nextOption = true;
		do {
			System.out.println("**** CRUD Operation Menu ****");
			System.out.println("1. Add Student");
			System.out.println("2. Update Student");
			System.out.println("3. Get Student");
			System.out.println("4. Get all Students");
			System.out.println("5. Delete Student");
			System.out.print("Choose an option (e.g., 1, 2, 3, 4, 5): ");
			String option = in.next();
			switch (option) {
			case "1":
				operations.createStudent();
				break;
			case "2":
				operations.updateStudent();
				break;
			case "3":
				operations.getById();
				break;
			case "4":
				operations.getAll();
				break;
			case "5":
				operations.deleteStudent();
				break;
			default:
				nextOption = false;
				System.out.println("CRUD operations completed. Exiting...");
			}
		} while (nextOption);
		in.close();

	}
}

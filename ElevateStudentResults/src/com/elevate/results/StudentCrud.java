package com.elevate.results;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentCrud {
	private Map<String, Student> students = new HashMap<>();
	private Scanner in = new Scanner(System.in);

	public void createStudent() {
		System.out.print("Enter student Id:");
		String id = in.next();
		in.nextLine();
		System.out.print("Enter Student name:");
		String name = in.nextLine();
		Map<String, Integer> marks = new HashMap<String, Integer>();
		Integer totalMarks = 0;
		Integer mark;
		System.out.print("Enter  First language marks:");
		mark = in.nextInt();
		totalMarks += mark;
		marks.put("First Language", mark);
		System.out.print("Enter  Second language marks:");
		mark = in.nextInt();
		totalMarks += mark;
		marks.put("Second Language", mark);
		System.out.print("Enter  Third language marks:");
		mark = in.nextInt();
		totalMarks += mark;
		marks.put("Third Language", mark);
		System.out.print("Enter  Maths marks:");
		mark = in.nextInt();
		totalMarks += mark;
		marks.put("Maths", mark);
		System.out.print("Enter Science marks:");
		mark = in.nextInt();
		totalMarks += mark;
		marks.put("Science", mark);
		System.out.print("Enter Social marks:");
		mark = in.nextInt();
		totalMarks += mark;
		marks.put("Social", mark);
		Student student = new Student(id, name, marks, totalMarks);
		students.put(id, student);
		System.out.println("Student is created.");
	}

	public void updateStudent() {
		System.out.print("Enter student Id to update student:");
		String id = in.next();
		in.nextLine();
		Student update = students.get(id);
		if (update != null) {
			System.out.print("Enter Student name:");
			String name = in.nextLine();
			Map<String, Integer> marks = new HashMap<String, Integer>();
			Integer totalMarks = 0;
			Integer mark;
			System.out.print("Enter  First language marks:");
			mark = in.nextInt();
			totalMarks += mark;
			marks.put("First Language", mark);
			System.out.print("Enter  Second language marks:");
			mark = in.nextInt();
			totalMarks += mark;
			marks.put("Second Language", mark);
			System.out.print("Enter  Third language marks:");
			mark = in.nextInt();
			totalMarks += mark;
			marks.put("Third Language", mark);
			System.out.print("Enter  Maths marks:");
			mark = in.nextInt();
			totalMarks += mark;
			marks.put("Maths", mark);
			System.out.print("Enter Science marks:");
			mark = in.nextInt();
			totalMarks += mark;
			marks.put("Science", mark);
			System.out.print("Enter Social marks:");
			mark = in.nextInt();
			totalMarks += mark;
			marks.put("Social", mark);
			update.setStudentName(name);
			update.setMarks(marks);
			update.setTotalMarks(totalMarks);
			System.out.println("Student is updated.");
		} else {
			System.out.println("Student is not found.");
		}
	}

	public void getById() {
		System.out.print("Enter student Id to get student:");
		String id = in.next();
		in.nextLine();
		Student student = students.get(id);
		if (student != null) {
			System.out.println(student.toString());
			student.printMarks();
		} else {
			System.out.println("Student is not found.");
		}
	}

	public void getAll() {
		if (students.isEmpty()) {
			System.out.println("No students available.");
		} else {
			for (String id : students.keySet()) {
				Student student = students.get(id);
				System.out.println(student.toString());
				student.printMarks();
			}
		}
	}

	public void deleteStudent() {
		System.out.print("Enter student Id to delete student:");
		String id = in.next();
		in.nextLine();
		if (students.containsKey(id)) {
			students.remove(id);
			System.out.println("Student is deleted.");
		} else {
			System.out.println("Student is not found.");
		}
	}
}

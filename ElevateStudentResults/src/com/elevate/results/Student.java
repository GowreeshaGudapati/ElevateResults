package com.elevate.results;

import java.util.HashMap;
import java.util.Map;

public class Student {
	private String studentId;
	private String studentName;
	private Map<String, Integer> marks = new HashMap<String, Integer>();
	private Integer totalMarks;

	public Student(String studentId, String studentName, Map<String, Integer> marks, Integer totalMarks) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		this.marks = marks;
		this.totalMarks = totalMarks;
	}

	public String getStudentId() {
		return studentId;
	}

	public void setStudentId(String studentId) {
		this.studentId = studentId;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public Map<String, Integer> getMarks() {
		return marks;
	}

	public void setMarks(Map<String, Integer> marks) {
		this.marks = marks;
	}

	public Integer getTotalMarks() {
		return totalMarks;
	}

	public void setTotalMarks(Integer totalMarks) {
		this.totalMarks = totalMarks;
	}

	@Override
	public String toString() {
		return "Student Id : " + studentId + ", Student Name : " + studentName + ", Total Marks : " + totalMarks;

	}

	public void printMarks() {
		for (String name : marks.keySet()) {
			System.out.println(name + " : " + marks.get(name));
		}
	}

}
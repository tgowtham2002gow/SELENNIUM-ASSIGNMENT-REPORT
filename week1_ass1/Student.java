package week1_ass1;

public class Student {

	public static void main(String[] args) {
		Student obj= new Student();
		obj.StudentDetails();

	}
	String studentName="Gowtham";
	int rollNo=123456;
	String collegeName="excel";
	int markScored=77;
	float cgpa=7.4f;
	public void StudentDetails() {
		System.out.println(studentName);
		System.out.println(rollNo);
		System.out.println(collegeName);
		System.out.println(markScored);
		System.out.println(cgpa);
		
		
	}
	

}

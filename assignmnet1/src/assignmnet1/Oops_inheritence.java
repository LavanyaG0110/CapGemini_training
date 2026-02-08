package assignmnet1;
import java.util.*;


class user{
	String name;
	int id;
	
	user(String name, int id){
		this.name=name;
		this.id=id;
	}
	void login(){
		System.out.println(id + " logged in");	
	}
	void logout() {
		System.out.println(id + " logged out");		
	}
	void updateprofile() {
		System.out.println(id + " profile updates");	
	}
}

class Student extends user{
	Student(String name, int id){
		super(name,id);
	}
	void registerCourse(int courses) {
        System.out.println("Student registers for  " + courses + " courses");
    }
	void viewGrades() {
        System.out.println("Grades displayed");
    }
    void payFees() {
        System.out.println("Fees paid successfully");
    }
}
class TeachingStaff extends user {

    TeachingStaff(String name, int userId) {
        super(name, userId);
    }
    void uploadmarks() {
    	System.out.println("Marks uploaded successfully");
    }
    void createAssignment(){
    	System.out.println("Created Assignment successfully");
    }
    void takeAttendance() {
        System.out.println("Marked Attendance successfully");
    }
}

class NonTeachingStaff extends user {

    NonTeachingStaff(String name, int userId) {
        super(name, userId);
    }
    void managePayroll() {
        System.out.println("Payroll managed");
    }

    void approveLeave() {
        System.out.println("Leave approved successfully");
    }

    void maintainRecords() {
        System.out.println("Records maintained");
    }}
public class Oops_inheritence {
	public static void main (String args[]) {
		Student s1 = new Student("PQR", 101);
        TeachingStaff t1 = new TeachingStaff("Dr.XYZ", 201);
        NonTeachingStaff ts1 = new NonTeachingStaff("ABC", 301);
        s1.registerCourse(3);
        t1.uploadmarks();
        ts1.approveLeave();

	}

}

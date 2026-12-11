package week2;

public class Task2 {

	public static void main(String[] args) {
		Manager manager1 = new Manager("Muzammil");
		
		manager1.displayInfo();
		manager1.displayRole();
		manager1.displayDepartment();
	}
}

class Person{
	
	String name;
	
	
	Person(String name){
		this.name = name;
	}
	
	void displayInfo() {
		System.out.println("This is a person named: "+ name);
	}
}


class Employee extends Person{
	Employee(String name) {
		super(name);
	}

	void displayRole() {
		System.out.println("He is an Employee of BIC");
	}
}

class Manager extends Employee{
	Manager(String name) {
		super(name);
	}
	
	void displayDepartment() {
		System.out.println(name+ " manages the IT Department at BIC");
	}
}




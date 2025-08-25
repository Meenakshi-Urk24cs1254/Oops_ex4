import java.util.Scanner;

class Employee{
	private int employee_id;
	private String name;
	private String designation;
	private double salary;
	private int workingdays;
	
	public Employee(int employee_id,String name,String designation,double salary,int workingdays){
		this.employee_id = employee_id;
		this.name = name;
		this.designation = designation;
		this.salary = salary;
		this.workingdays = workingdays;
	}

	public double calsalary() {
		this.salary = (salary * workingdays)*0.1;
		return this.salary;
	}
	
	public void display() {
		System.out.println("\n------------------------------------");
		System.out.println("Employee Information");
		System.out.println("Employee Name:"+name);
		System.out.println("Employee ID:"+employee_id);
		System.out.println("Employee Designation:"+designation);
		System.out.println("Employee Basic salary:"+salary);
		System.out.println("Number of days the Employee worked:"+workingdays);
	}

}

public class Management {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int choice;
		do {
			System.out.println("\n--------------------------------------");
			System.out.print("Employee ID:");
			int employee_id = sc.nextInt();
			sc.nextLine();
			System.out.print("Employee Name:");
			String name = sc.nextLine();
			System.out.print("Employee designation:");
			String designation = sc.nextLine();
			System.out.print("Basic Salary:");
			double salary = sc.nextDouble();
			System.out.print("Working days:");
			int workingdays = sc.nextInt();
			Employee employee = new Employee(employee_id , name , designation , salary , workingdays);
			System.out.println("-----Employee Management------");
			System.out.println("1.Calculate Salary");
			System.out.println("2.Display Details");
			System.out.println("3.Exit Application");
			System.out.print("Enter your choice:");

			choice = sc.nextInt();
			switch (choice){
			case 1:
				double Salary_new = employee.calsalary();
				System.out.println("The Salary Calculated for " + workingdays+" Working Days = "+Salary_new );
				break;

			case 2:
				employee.display();
				break;

			case 3:
				System.out.println("Exiting the Application!!!!!!!!");
				break;

			default:
				System.out.println("Invalid choice!\nPLEASE TRY AGAIN!");
				break;
			}
		}while(choice !=3);
	}
}


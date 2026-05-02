
// Shahd Dar Assi
// 1230652
import javafx.scene.image.Image;

public class SalariedEmployee extends Employee {

	// Attributes
	private double annualSalary;

	// Constructor without arguments
	public SalariedEmployee() {
		super();
		this.annualSalary = 4075;
	}

	// Constructor with arguments
	public SalariedEmployee(String firstName, String lastName, String dateOfBirth, Address address, String phoneNumber,
			String email, String nationality, String designation, String education, Image employeePhoto,
			double annualSalary) {

		super(firstName, lastName, dateOfBirth, address, phoneNumber, email, nationality, designation, education,
				employeePhoto);
		setAnnualSalary(annualSalary);
	}

	// Getter and Setter methods
	public double getAnnualSalary() {
		return annualSalary;
	}

	public void setAnnualSalary(double annualSalary) {
		if (annualSalaryIsValid(annualSalary)) {
			this.annualSalary = annualSalary;
		} else {
			AlertManager.showErrorinValid("Invalid annual salary.Salary must be between 4,075 JD and 25,000 JD");
		}
	}

	// Method to test if the annual salary is valid
	public static boolean annualSalaryIsValid(double annualSalary) {
		return (annualSalary >= 4075 && annualSalary <= 25000);
	}

	// Method to calculate the monthly salary
	@Override
	public double Payment() {
		// return the monthly salary (annual salary/12)
		return (annualSalary / 12);
	}

	// toString method
	@Override
	public String toString() {
		return super.toString() + " , an nual Salary = " + annualSalary;
	}

}

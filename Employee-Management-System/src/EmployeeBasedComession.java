
// Shahd Dar Assi 
// 1230652
import javafx.scene.image.Image;

public class EmployeeBasedComession extends CommessionEmployee {

	// Attributes
	private double basedOnSalary;

	// Constructor without arguments
	public EmployeeBasedComession() {
		super();
		this.basedOnSalary = 0.0;
	}

	// Constructor with arguments
	public EmployeeBasedComession(String firstName, String lastName, String dateOfBirth, Address address,
			String phoneNumber, String email, String nationality, String designation, String education,
			Image employeePhoto, double soldItemsPerMonth, double basedOnSalary) {

		super(firstName, lastName, dateOfBirth, address, phoneNumber, email, nationality, designation, education,
				employeePhoto, soldItemsPerMonth);
		setBasedOnSalary(basedOnSalary);
	}

	// Getter and Setter for baseSalary
	public double getBasedOnSalary() {
		return basedOnSalary;
	}

	public void setBasedOnSalary(double basedOnSalary) {
		if (basedOnSalary < 0) {
			AlertManager.showErrorinValid("Based On Salary cannot be negative");
		}
		this.basedOnSalary = basedOnSalary;

	}

	// Override the Payment method to calculate the total payment for the employee
	@Override
	public double Payment() {
		return basedOnSalary + super.Payment();
	}

	// toString method
	@Override
	public String toString() {
		return super.toString() + " ,  Base Salary = " + basedOnSalary;
	}

}

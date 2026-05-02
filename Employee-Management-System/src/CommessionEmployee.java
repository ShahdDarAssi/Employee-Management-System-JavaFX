
// Shahd Dar Assi 
// ID : 1230652
import javafx.scene.image.Image;

public class CommessionEmployee extends Employee {

	// Attributes
	private double soldItemsPerMonth;

	// Constructor without arguments
	public CommessionEmployee() {
		super();
		this.soldItemsPerMonth = 0;
	}

	// Constructor with arguments
	public CommessionEmployee(String firstName, String lastName, String dateOfBirth, Address address,
			String phoneNumber, String email, String nationality, String designation, String education,
			Image employeePhoto, double soldItemsPerMonth) {

		super(firstName, lastName, dateOfBirth, address, phoneNumber, email, nationality, designation, education,
				employeePhoto);
		setSoldItemsPerMonth(soldItemsPerMonth);
	}

	// Getter for getSoldItemsPerMonth
	public double getSoldItemsPerMonth() {
		return soldItemsPerMonth;
	}

	// Setter for getSoldItemsPerMonth
	public void setSoldItemsPerMonth(double soldItemsPerMonth) {
		if (soldItemsPerMonth < 0) {
			AlertManager.showErrorinValid("Sold items cannot be negative");
		}
		this.soldItemsPerMonth = soldItemsPerMonth;
	}

	// Override the Payment method to calculate the total payment for the employee
	@Override
	public double Payment() {
		// If the income is between 2800 and 3775
		if (soldItemsPerMonth >= 2800 && soldItemsPerMonth <= 3775) {
			// Apply the percentage is 3%
			return soldItemsPerMonth * 0.03;
			// If the income is greater than 3775
		} else if (soldItemsPerMonth > 3775) {
			// Apply the percentage is 5%
			return soldItemsPerMonth * 0.05;
			// If the income is less than 2800
		} else {
			// Apply the percentage is 1.5%
			return soldItemsPerMonth * 0.015;
		}
	}

	@Override
	public String toString() {
		return super.toString() + " ,sold Items Per Month = " + soldItemsPerMonth;
	}

}

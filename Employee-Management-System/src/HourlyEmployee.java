
// Shahd Dar Assi 
// ID : 1230652
import javafx.scene.image.Image;

public class HourlyEmployee extends Employee {

	// The number of hours worked by the employee
	private short hours;
	// The hourly rate of the employee
	private float rate;

	// Constructor for all attributes
	public HourlyEmployee(String firstName, String lastName, String dateOfBirth, Address address, String phoneNumber,
			String email, String nationality, String designation, String education, Image employeePhoto, short hours,
			float rate) {

		super(firstName, lastName, dateOfBirth, address, phoneNumber, email, nationality, designation, education,
				employeePhoto);
		setHours(hours);
		setRate(rate);
	}

	// Getter for hours
	public short getHours() {
		return hours;
	}

	// Setter for hours, with validation to ensure valid number of hours
	public void setHours(short hours) {
		if (hoursIsValid(hours)) {
			this.hours = hours;
		} else {
			AlertManager.showErrorinValid("Invalid hours. Please enter a value between 1 and 288");
		}
	}

	// Getter for rate
	public float getRate() {
		return rate;
	}

	// Setter for rate, with validation to ensure valid rate
	public void setRate(float rate) {
		if (rateIsValid(rate)) {
			this.rate = rate;
		} else {
			AlertManager.showErrorinValid("Invalid rate. Rate must be between 2.5 and 6.0 JD");
		}
	}

	// Method to validate hours
	public static boolean hoursIsValid(short hours) {
		return hours >= 1 && hours <= 288;
	}

	// Method to validate rate
	public static boolean rateIsValid(float rate) {
		return rate >= 2.5 && rate <= 6.0;
	}

	// Override the Payment method to calculate the total payment for the employee
	@Override
	public double Payment() {
		// Check if the employee has worked more than 140 hours
		if (hours > 140) {
			// Calculate salary for the first 140 hours at regular rate
			double Salary140hours = rate * 140;
			// Calculate the number of extra hours
			double extraHours = hours - 140;
			// Calculate extra payment for the additional hours (70% of the regular rate)
			double extraPayment = rate * extraHours * 1.7;
			// Return the total salary, which includes the regular salary for 140 hours and
			// the extra payment for the additional hours
			return (Salary140hours + extraPayment);
		} else {
			// If the employee worked 140 hours or less, return the regular payment (rate *
			// hours)
			return (rate * hours);
		}
	}

	// toString method
	@Override
	public String toString() {
		return super.toString() + " , hours = " + hours + ", rate = " + rate;
	}

}

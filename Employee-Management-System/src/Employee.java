
// Shahd Dar Assi 
// ID : 1230652
import java.util.Calendar;
import java.util.GregorianCalendar;
import javafx.scene.image.Image;

public abstract class Employee implements Comparable<Employee> {

	// Unique employee number
	private String empno;
	// Counter for generating employee numbers
	private static int counter = 1;
	// first name and last name for employee
	private String firstName;
	private String lastName;
	// date of birth for employee
	private String dateOfBirth;
	// Employee's address
	private Address address;
	// Employee's phone number
	private String phoneNumber;
	// Employee's email
	private String email;
	// Employee's nationality
	private String nationality;
	// Employee's job title
	private String designation;
	// Employee's educational qualification
	private String education;
	// Employee's photo
	private Image employeePhoto;
	// employee Photo Path
	private String employeePhotoPath;

	// No argument constructor
	public Employee() {
		this.empno = "" + (counter++);
	}

	// Constructor with all attributes
	public Employee(String firstName, String lastName, String dateOfBirth, Address address, String phoneNumber,
			String email, String nationality, String designation, String education, Image employeePhoto) {
		this.empno = "" + (counter++);
		try {
			setFirstName(firstName);
			setLastName(lastName);
			setDateOfBirth(dateOfBirth);
			setAddress(address);
			setPhoneNumber(phoneNumber);
			setEmail(email);
			setNationality(nationality);
			setDesignation(designation);
			setEducation(education);
			setEmployeePhoto(employeePhoto);
		} catch (ValidationException e) {
			AlertManager.showErrorinValid("Error while creating employee : " + e.getMessage());
		}
	}

	// Getter and setter for employee number
	public String getEmpno() {
		return empno;
	}

	public void setEmpno(String empno) {
		this.empno = empno;
		counter--;
	}

	// Getter and Setter for first name
	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) throws ValidationException {
		// Check if name is valid
		if (isValidName(firstName)) {
			this.firstName = firstName;
		} else {
			throw new ValidationException("Invalid first name It must contain only letters");
		}
	}

	// Getter and Setter for last name
	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) throws ValidationException {
		// Check if name is valid
		if (isValidName(lastName)) {
			this.lastName = lastName;
		} else {
			throw new ValidationException("Invalid last name It must contain only letters");
		}
	}

	// Getter and Setter for date of Birth
	public String getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth) throws ValidationException {
		// Validate that the date of birth indicates an age of at least 16
		if (isOverSixteen(dateOfBirth)) {
			this.dateOfBirth = dateOfBirth;
		} else {
			throw new ValidationException("Age must be over 16 years");
		}
	}

	// Getter and Setter for address
	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) throws ValidationException {// *******************
		// Check the address is not null
		if (address != null) {
			this.address = address;
		}
	}

	// Getter and Setter for phone number
	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) throws ValidationException {
		// Validate that the phone number follows the required format
		if (isValidPhoneNumber(phoneNumber)) {
			this.phoneNumber = phoneNumber;
		} else {
			throw new ValidationException("Invalid phone number It must be 9 digits and start with 056 or 059");
		}
	}

	// Getter and Setter for email
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) throws ValidationException {
		// Validate that the email follows the required format
		if (isValidEmail(email)) {
			this.email = email;
		} else {
			throw new ValidationException("Invalid email address");
		}
	}

	// Getter and Setter for nationality
	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	// Getter and Setter for designation
	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	// Getter and Setter for education
	public String getEducation() {
		return education;
	}

	public void setEducation(String education) {
		this.education = education;
	}

	// Getter and Setter for employee photo
	public Image getEmployeePhoto() {
		return employeePhoto;
	}

	public void setEmployeePhoto(Image employeePhoto) {
		if (employeePhoto != null) {
			this.employeePhoto = employeePhoto;
		}
	}

	// Getter and Setter for employee Photo Path
	public String getEmployeePhotoPath() {
		return employeePhotoPath;
	}

	public void setEmployeePhotoPath(String employeePhotoPath) {
		this.employeePhotoPath = employeePhotoPath;
	}

	// Abstract payment method
	public abstract double Payment();

	// Method to validate if the given name contains only letters
	public static boolean isValidName(String name) {
		Boolean isValid = true;
		// check every letter in the name
		for (int i = 0; i < name.length(); i++) {
			// If the character is not a letter, the name is invalid.
			if (!Character.isLetter(name.charAt(i))) {
				isValid = false;
				break;
			}
		}
		// Return whether the name is valid or not
		return isValid;
	}

	public static boolean isOverSixteen(String date) {
		// Input date format: MM/dd/yyyy (month/day/year)
		// Split the input date into parts using "/"
		String[] parts = date.split("/");
		int month = Integer.parseInt(parts[0]);
		int day = Integer.parseInt(parts[1]);
		int year = Integer.parseInt(parts[2]);
		// Create a Calendar object for the birth date using year, month, and day
		Calendar birthDate = new GregorianCalendar(year, (month - 1), day);
		// Create a Calendar object for the current date
		Calendar today = Calendar.getInstance();
		// Calculate age based on the difference between current year and year of birth
		int age = today.get(Calendar.YEAR) - birthDate.get(Calendar.YEAR);
		if (today.get(Calendar.MONTH) < birthDate.get(Calendar.MONTH)
				|| (today.get(Calendar.MONTH) == birthDate.get(Calendar.MONTH)
						&& today.get(Calendar.DAY_OF_MONTH) < birthDate.get(Calendar.DAY_OF_MONTH))) {
			age--;
		}
		// If the age is greater than 16, return true (over 16)
		if (age > 16) {
			return true;
		}
		// Otherwise, return false (not over 16)
		else {
			return false;
		}
	}

	// Method to check if a phone number is valid
	// The valid phone number format is a 9-digit number starting with '05' and
	// followed by either '6' or '9' in the third digit
	public static boolean isValidPhoneNumber(String phoneNumber) {
		// Check if the phone number length is exactly 9 digits
		if (phoneNumber.length() == 9) {
			// Check if the phone number starts with '05' and the third digit is either '6'
			// or '9'
			if (phoneNumber.charAt(0) == '0' && phoneNumber.charAt(1) == '5'
					&& (phoneNumber.charAt(2) == '6' || phoneNumber.charAt(2) == '9')) {
				// If all conditions are met, the phone number is valid
				return true;
			} else {
				// If the conditions are not met, the phone number is invalid
				return false;
			}
		} else {
			// If the phone number length is not 9, it is invalid
			return false;
		}

	}

	public static boolean isValidEmail(String email) {
		// Find the index of '@' in the email
		int index = email.indexOf('@');
		// If '@' is missing or at the beginning or end then the email is invalid
		if (index == -1 || index < 1 || index > email.length() - 1) {
			return false;
		}
		// Split the email into two parts: username and server+domain
		String[] parts = email.split("@");
		String username = parts[0];
		String serverAndDomain = parts[1];
		// Check if the username starts with a letter
		if (!Character.isLetter(username.charAt(0))) {
			return false;
		}
		// Validate that the username contains only letters and digits
		for (int i = 0; i < username.length(); i++) {
			if (!Character.isLetter(username.charAt(i)) && !Character.isDigit(username.charAt(i))) {
				return false;
			}
		}
		// Find the last index of '.' in the server and domain part
		int dotIndex = serverAndDomain.lastIndexOf('.');
		// Ensure that '.' exists is not at the start or end and is not the first
		// character after '@'
		if (dotIndex == -1 || dotIndex < 1 || dotIndex >= serverAndDomain.length() - 1) {
			return false;
		}
		// Split the server and domain parts
		String serverName = serverAndDomain.substring(0, dotIndex);
		String domain = serverAndDomain.substring(dotIndex + 1);
		// Validate that the server name contains only letters and digits
		for (int i = 0; i < serverName.length(); i++) {
			if (!Character.isLetter(serverName.charAt(i)) && !Character.isDigit(serverName.charAt(i))) {
				return false;
			}
		}
		// Validate that the domain contains only letters
		for (int i = 0; i < domain.length(); i++) {
			if (!Character.isLetter(domain.charAt(i))) {
				return false;
			}
		}
		// If all checks pass the email is valid
		return true;
	}

	// Convert the constant counter to a string and return it
	public static String nextEmployee() {
		return String.valueOf(counter);
	}

	// toString method
	@Override
	public String toString() {
		return " empno = " + empno + ", firstName = " + firstName + ", lastName = " + lastName + ", dateOfBirth = "
				+ dateOfBirth + ", address = " + address + ", phoneNumber = " + phoneNumber + ", email = " + email
				+ ", nationality = " + nationality + ", designation = " + designation + ", education = " + education
				+ ", employeePhoto = " + employeePhoto;
	}

	@Override
	public int compareTo(Employee o) {
		return Double.compare(o.Payment(), this.Payment());
	}

}

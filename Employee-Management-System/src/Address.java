// Shahd Dar Assi 
// ID : 1230652
public class Address {

	private String country;
	private String city;
	private String street;

	// No argument constructor
	// Initializes an Address object with empty string values for country, city, and
	// street
	public Address() {
		this.country = "";
		this.city = "";
		this.street = "";
	}

	// Constructor with all attributes
	public Address(String street, String city, String country) {
		try {
			setCountry(country);
			setCity(city);
			setStreet(street);
		} catch (ValidationException e) {
			AlertManager.showErrorinValid("Error while creating Address : " + e.getMessage());
		}
	}

	// Getter for country
	public String getCountry() {
		return country;
	}

	// Setter for country with validation
	public void setCountry(String country) throws ValidationException {
		if (isValidString(country)) {
			this.country = country;
		} else {
			throw new ValidationException("Invalid country");
		}
	}

	// Getter for city
	public String getCity() {
		return city;
	}

	// Setter for city with validation
	public void setCity(String city) throws ValidationException {
		if (isValidString(city)) {
			this.city = city;
		} else {
			throw new ValidationException("Invalid city");
		}
	}

	// Getter for street
	public String getStreet() {
		return street;
	}

	// Setter for street with validation
	public void setStreet(String street) throws ValidationException {
		if (isValidString(street)) {
			this.street = street;
		} else {
			throw new ValidationException("Invalid street address");
		}
	}

	// Method to validate strings (no special characters, no empty strings)
	public static boolean isValidString(String string) {
		// Returns true if the string is not null, not empty, and contains only
		// alphanumeric characters and spaces
		return string != null && !string.trim().isEmpty() && string.matches("^[a-zA-Z0-9 ]+$");
	}

	// toString method
	@Override
	public String toString() {
		return "country = " + country + ", city = " + city + ", street = " + street;
	}

}

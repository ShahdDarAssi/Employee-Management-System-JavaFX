
// Shahd Dar Assi
// 1230652
import java.util.Comparator;

public class Sort implements Comparator<Employee> {

	String sortBy;

	public Sort(String sortBy) {
		this.sortBy = sortBy;
	}

	@Override
	public int compare(Employee o1, Employee o2) {

		// Compare employees based on the chosen sorting criteria (First Name, Last
		// Name, Education)

		if (sortBy.equalsIgnoreCase("First Name")) {
			// Compare based on First Name
			return o1.getFirstName().compareTo(o2.getFirstName());

		} else if (sortBy.equalsIgnoreCase("Last Name")) {
			// Compare based on Last Name
			return o1.getLastName().compareTo(o2.getLastName());

		} else if (sortBy.equalsIgnoreCase("Education")) {
			// Compare based on Education level
			return o1.getEducation().compareTo(o2.getEducation());
		}

		return 0;
	}

}


// Shahd Dar Assi 
// 1230652
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;

public class ChangeEmployeeTypeInformation implements EventHandler<ActionEvent> {

	// Declare variables for various UI elements
	private HBox hBoxemployeeType;
	private TextField textFieldHours, textFieldRate, annualSalaryTextField, soldItemsPerMonthTextField,
			basedOnSalaryTextField, textFieldsalary;
	private Text textHours, textRate, textSalary, annualSalaryText, soldItemsPerMonthText, basedOnSalaryText;

	// Constructor to initialize the instance variables
	public ChangeEmployeeTypeInformation(HBox hBoxemployeeType, TextField textFieldHours, TextField textFieldRate,
			TextField annualSalaryTextField, TextField soldItemsPerMonthTextField, TextField basedOnSalaryTextField,
			TextField textFieldsalary, Text textHours, Text textRate, Text textSalary, Text annualSalaryText,
			Text soldItemsPerMonthText, Text basedOnSalaryText) {
		this.hBoxemployeeType = hBoxemployeeType;
		this.textFieldHours = textFieldHours;
		this.textFieldRate = textFieldRate;
		this.annualSalaryTextField = annualSalaryTextField;
		this.soldItemsPerMonthTextField = soldItemsPerMonthTextField;
		this.basedOnSalaryTextField = basedOnSalaryTextField;
		this.textHours = textHours;
		this.textRate = textRate;
		this.textSalary = textSalary;
		this.textFieldsalary = textFieldsalary;
		this.annualSalaryText = annualSalaryText;
		this.soldItemsPerMonthText = soldItemsPerMonthText;
		this.basedOnSalaryText = basedOnSalaryText;
	}

	@Override
	public void handle(ActionEvent event) {

		// Clear the current children in the HBox
		hBoxemployeeType.getChildren().clear();

		// Get the selected value from the ComboBox
		String newValue = ((ComboBox<String>) event.getSource()).getValue();

		// Add relevant fields based on the selected employee type
		if ("HourlyEmployee".equals(newValue)) {
			hBoxemployeeType.getChildren().addAll(textHours, textFieldHours, textRate, textFieldRate, textSalary,
					textFieldsalary);
		} else if ("SalariedEmployee".equals(newValue)) {
			hBoxemployeeType.getChildren().addAll(annualSalaryText, annualSalaryTextField, textSalary, textFieldsalary);
		} else if ("EmployeeBasedComession".equals(newValue)) {
			hBoxemployeeType.getChildren().addAll(soldItemsPerMonthText, soldItemsPerMonthTextField, basedOnSalaryText,
					basedOnSalaryTextField, textSalary, textFieldsalary);
		} else if ("CommessionEmployee".equals(newValue)) {
			hBoxemployeeType.getChildren().addAll(soldItemsPerMonthText, soldItemsPerMonthTextField, textSalary,
					textFieldsalary);
		}

	}

}

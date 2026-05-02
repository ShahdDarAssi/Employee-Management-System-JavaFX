
// shahd Dar Assi
// ID: 1230652

import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class ButtonEventHandler implements EventHandler<ActionEvent> {

	// Declare ViewEmployee object to access the UI elements
	ViewEmployee viewEmployee = new ViewEmployee();

	// Constructor that accepts a ViewEmployee object to initialize the handler
	public ButtonEventHandler(ViewEmployee viewEmployee) {
		this.viewEmployee = viewEmployee;
	}

	@Override
	public void handle(ActionEvent e) {
		// Check which button was pressed and call the appropriate method
		if (e.getSource() == viewEmployee.buttonUpdate) {
			handleUpdate();
		} else if (e.getSource() == viewEmployee.buttonDeleteEmployee) {
			handleDeleteEmployee();
		} else if (e.getSource() == viewEmployee.buttonBack) {
			handleBack();
		}

	}

	// Handle the update action
	private void handleUpdate() {
		// Get the employee number from the text field
		String empno = viewEmployee.textFieldempno.getText();
		// If empno is valid and employee exists show the update window
		if (empno != null && EmployeeList.findEmployeeByEmpno(empno) != null) {
			UpdateEmployee updateWindow = new UpdateEmployee(EmployeeList.findEmployeeByEmpno(empno),
					viewEmployee.currentStage);
			updateWindow.show();
		} else {
			// Show an error if no employee is selected
			AlertManager.showError("Please select an employee to update ", viewEmployee.currentStage);
		}

	}

	// Handle the delete employee action
	private void handleDeleteEmployee() {
		// Get the employee number from the text field
		String empno = viewEmployee.textFieldempno.getText();
		// If empno is valid and employee exists show the delete window
		if (empno != null && EmployeeList.findEmployeeByEmpno(empno) != null) {
			RemoveEmployee removeEmployee = new RemoveEmployee(EmployeeList.findEmployeeByEmpno(empno),
					viewEmployee.currentStage);
			removeEmployee.show();
		} else {
			// Show an error if no employee is selected
			AlertManager.showError("Please select an employee to update ", viewEmployee.currentStage);
		}
	}

	// Handle the back action opening the main menu window
	private void handleBack() {
		try {
			new MainApp().start(viewEmployee.currentStage);
		} catch (Exception e1) {
			e1.printStackTrace();
		}

	}

}

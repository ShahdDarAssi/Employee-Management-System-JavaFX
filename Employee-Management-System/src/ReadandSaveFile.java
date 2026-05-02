
// Shahd Dar Assi
// ID : 1230652

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ReadandSaveFile {

	private Stage currentStage;
	private String actionType;

	public ReadandSaveFile(Stage previousStage, String actionType) {
		previousStage.close();
		this.currentStage = new Stage();
		this.actionType = actionType;
	}

	public void show() {
		Text actionText = new Text();
		TextField fileTextField = new TextField();

		// Set action text based on action type
		if ("read".equalsIgnoreCase(actionType)) {
			actionText.setText("Enter the name of the file you want to read from:");
		} else if ("save".equalsIgnoreCase(actionType)) {
			actionText.setText("Enter the name of the file you want to save to:");
		}

		actionText.setFont(Font.font("Times New Roman", 40));
		actionText.setFill(Color.WHITE);

		// Set prompt for the file text field
		fileTextField.setPromptText("File Name");
		fileTextField.setAlignment(Pos.CENTER);
		fileTextField.setMaxWidth(200);
		fileTextField.setMinWidth(100);
		fileTextField.setPrefWidth(50);
		fileTextField.setPrefHeight(30);

		// Image for read action
		Image fileImage = new Image("file:iconsTxtFile.png");
		ImageView txtFileImageView = new ImageView(fileImage);
		txtFileImageView.setFitWidth(100);
		txtFileImageView.setFitHeight(100);
		txtFileImageView.setPreserveRatio(true);

		// Image for save action
		Image saveFileImage = new Image("file:iconsFile.png");
		ImageView saveFileImageView = new ImageView(saveFileImage);
		saveFileImageView.setFitWidth(100);
		saveFileImageView.setFitHeight(100);
		saveFileImageView.setPreserveRatio(true);

		// Button action based on the action type
		Button buttonAction = new Button();
		if ("read".equalsIgnoreCase(actionType)) {
			buttonAction.setGraphic(txtFileImageView);
		} else if ("save".equalsIgnoreCase(actionType)) {
			buttonAction.setGraphic(saveFileImageView);
		}

		buttonAction.setStyle("-fx-background-color: #4F709C; -fx-text-fill: white; -fx-font-size: 14px;");
		buttonAction.setOnAction(e -> {
			String fileName = fileTextField.getText();
			if ("read".equalsIgnoreCase(actionType)) {
				EmployeeList.readFromFile(fileName, currentStage);
				fileTextField.clear();
			} else if ("save".equalsIgnoreCase(actionType)) {
				EmployeeList.SaveItemToFile(fileName, currentStage);
				fileTextField.clear();
			}
		});

		// Back button
		Image iconBack = new Image("file:Back.png");
		ImageView viewiconBack = new ImageView(iconBack);
		viewiconBack.setFitWidth(100);
		viewiconBack.setFitHeight(100);
		viewiconBack.setPreserveRatio(true);
		// Button to navigate back to the main screen
		Button buttonBack = new Button();
		buttonBack.setGraphic(viewiconBack);
		buttonBack.setStyle("-fx-background-color: #4F709C;");
		// Event handler for the back button
		buttonBack.setOnAction(e -> {
			try {
				new MainApp().start(currentStage);
			} catch (Exception e1) {
				e1.printStackTrace();
			}
		});

		// Layout setup
		VBox vbox = new VBox(actionText, fileTextField, buttonAction, buttonBack);
		vbox.setAlignment(Pos.CENTER);
		vbox.setStyle("-fx-background-color: #4F709C;");
		vbox.setPadding(new Insets(50));

		// Set scene and stage
		Scene scene = new Scene(vbox, 400, 400);
		currentStage.setScene(scene);
		currentStage.setFullScreen(true);
		currentStage.show();
	}
}

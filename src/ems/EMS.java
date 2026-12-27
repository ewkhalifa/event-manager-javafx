package ems;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class EMS extends Application {
    static EMSCore data=new EMSCore(); 
    @Override
    public void start(Stage primaryStage) {
        // Create two buttons with some styling
        Button button1 = new Button("Admin");
        button1.setStyle("-fx-background-color: #3F51B5; -fx-text-fill: white; -fx-font-weight: bold;");

        Button button2 = new Button("User!");
        button2.setStyle("-fx-background-color: #FFEB3B; -fx-text-fill: black; -fx-font-weight: bold;");

        // Create a horizontal box (HBox) to hold the buttons centered
        HBox buttonBox = new HBox(10); // Spacing between buttons
        buttonBox.getChildren().addAll(button1, button2);
        buttonBox.setAlignment(Pos.CENTER); // Center alignment

        // Create the scene and set the root node to the HBox
        Scene scene = new Scene(buttonBox, 400, 200);

        // Set the stage title and scene
        primaryStage.setTitle("Main!");
        primaryStage.setScene(scene);

        // Event handler for button1
        button1.setOnAction(e -> openLoginWindow("Admin Login", primaryStage));
        button2.setOnAction(e -> {
            openEventListForUserWindow();
        });
        // Show the stage
        primaryStage.show();
    }
    private void openLoginWindow(String title, Stage primaryStage) {
        primaryStage.hide();
        // Create a new stage for the login window
        Stage loginStage = new Stage();
        loginStage.setTitle(title);

        // Create a GridPane for login window layout
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(10);

        // Adding username label and text field
        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        grid.add(usernameField, 1, 1);

        // Adding password label and password field
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        grid.add(passwordField, 1, 2);

        // Adding login button
        Button loginButton = new Button("Login");
        grid.add(loginButton, 1, 3);

        // Set the action for the login button
        loginButton.setOnAction(e -> {
            // Here you can implement your login logic
            // For demonstration, let's just close the login window and open the control panel window
            openControlPanelWindow(usernameField.getText(),passwordField.getText(), loginStage);
        });

        // Create the scene and set it to the login stage
        Scene scene = new Scene(grid, 300, 200);
        loginStage.setScene(scene);

        // Show the login stage
        loginStage.show();
    }
    private void openControlPanelWindow(String username,String password, Stage loginStage) {
        // Create a new stage for the control panel window
        String expected = System.getenv("EMS_ADMIN_PASSWORD");
        if (!"admin".equals(username) || expected == null || expected.isBlank() || !expected.equals(password)) {
            showError("Wrong Auth","Invalid Username Or Password!");
            return;
        }
        loginStage.close();
        Stage controlPanelStage = new Stage();
        controlPanelStage.setTitle("Contol Panel");

        // Create a VBox for control panel layout
        VBox vbox = new VBox(20); // Spacing between buttons
        vbox.setAlignment(Pos.CENTER);

        // Create 4 buttons for control panel options
        Button addButton = new Button("Add New Event");
        Button editButton = new Button("Edit Event");
        Button deleteButton = new Button("Delete Event");
        Button showButton = new Button("Show Events");  
        Button SaveEvent = new Button("Save Events");


        // Set the action for each button
        addButton.setOnAction(e -> {
            openEventCreationWindow();
        });

        editButton.setOnAction(e -> {
            openEventEditWindow();
        });

        deleteButton.setOnAction(e -> {
            openEventDeleteWindow();
        });

        showButton.setOnAction(e -> {
           openEventListWindow();
        });
SaveEvent.setOnAction(e -> {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("./src/ems/events.txt"))) {
            for (int i=0;i<data.eventCount;i++) {
                        String formattedDate = data.events[i].getDateTime().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

                writer.write(data.events[i].getTitle()+","+data.events[i].getCategory()+","+
                        data.events[i].getDescription()+","+formattedDate+","+
                        data.events[i].getLocation()+","+data.events[i].getCapacity());
                writer.newLine(); // Add a new line separator
            }
            showMessage("Done","Data saved to file successfully.");
        } catch (Exception ex) {
            showError("An error occurred while saving data to file: " , ex.getMessage());
        }
        });
        // Add buttons to the VBox
        vbox.getChildren().addAll(addButton, editButton, deleteButton, showButton,SaveEvent);

        // Create a StackPane to center the VBox in the middle of the window
        StackPane stackPane = new StackPane(vbox);

        // Create the scene and set it to the control panel stage
        Scene scene = new Scene(stackPane, 400, 300);
        controlPanelStage.setScene(scene);

        // Show the control panel stage
        controlPanelStage.show();
    }
    private void openEventEditWindow() {
        Stage eventCreationStage = new Stage();
        eventCreationStage.setTitle("Edit Event");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));
        
        // Event Title
        Label titleLabel = new Label("Title:");
        TextField titleField = new TextField();
        grid.add(titleLabel, 0, 0);
        grid.add(titleField, 1, 0);
        Button Discover = new Button("Bring Data");
        grid.add(Discover, 2, 0);
        // Event Category
        Label categoryLabel = new Label("Category:");
        TextField categoryField = new TextField();
        grid.add(categoryLabel, 0, 1);
        grid.add(categoryField, 1, 1);

        // Event Description
        Label descriptionLabel = new Label("Description:");
        TextField descriptionField = new TextField();
        grid.add(descriptionLabel, 0, 2);
        grid.add(descriptionField, 1, 2);

        // Event Date Time
        Label dateTimeLabel = new Label("Date Time:");
        TextField dateTimeField = new TextField();
        grid.add(dateTimeLabel, 0, 3);
        grid.add(dateTimeField, 1, 3);

        // Event Location
        Label locationLabel = new Label("Location:");
        TextField locationField = new TextField();
        grid.add(locationLabel, 0, 4);
        grid.add(locationField, 1, 4);

        // Event Capacity
        Label capacityLabel = new Label("Capacity:");
        TextField capacityField = new TextField();
        grid.add(capacityLabel, 0, 5);
        grid.add(capacityField, 1, 5);
        int[] EventIndex = {-1}; 
        Discover.setOnAction(e -> {
            
            for(int i=0;i<data.eventCount;i++){
               if(data.events[i].getTitle().equals(titleField.getText()))
               {
                   EventIndex[0] = i;
                   categoryField.setText(data.events[i].getCategory());
                   descriptionField.setText(data.events[i].getDescription());
                   DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

                   dateTimeField.setText(data.events[i].getDateTime().format(formatter));
                   locationField.setText(data.events[i].getLocation());
                   capacityField.setText(String.valueOf(data.events[i].getCapacity()));
                   break;
               }
               if(i==data.eventCount-1){
                   showError("Event!","Event not found!");
               }
               
           }
            if(0==data.eventCount){
                   showError("Event!","Event not found!");
               }
        });
        Button createButton = new Button("Edit Event");
        createButton.setOnAction(e -> {
            // Retrieve values from text fields
            String title = titleField.getText();
            String category = categoryField.getText();
            String description = descriptionField.getText();
            LocalDateTime dateTime = LocalDateTime.of(Integer.parseInt(dateTimeField.getText().split("/")[2]), Integer.parseInt(dateTimeField.getText().split("/")[1]), Integer.parseInt(dateTimeField.getText().split("/")[1]), 0, 0);
                        
            
            String location = locationField.getText();
            int capacity = Integer.parseInt(capacityField.getText());

            // Create the event with the retrieved values
            Event event = new Event(title, category, description, dateTime, location, capacity);
            data.updateEvent(EventIndex[0],event);
            // Here you can do something with the created event, such as add it to a list or database
            // For now, let's just display a message
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Event Created");
            alert.setHeaderText(null);
            alert.setContentText("Event created successfully");
            alert.showAndWait();

            // Close the event creation window
            eventCreationStage.close();
        });

        grid.add(createButton, 0, 6, 2, 1);

        Scene scene = new Scene(grid, 400, 300);
        eventCreationStage.setScene(scene);
        eventCreationStage.show();
    }
    private void openEventCreationWindow() {
        Stage eventCreationStage = new Stage();
        eventCreationStage.setTitle("Create New Event");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));

        // Event Title
        Label titleLabel = new Label("Title:");
        TextField titleField = new TextField();
        grid.add(titleLabel, 0, 0);
        grid.add(titleField, 1, 0);

        // Event Category
        Label categoryLabel = new Label("Category:");
        TextField categoryField = new TextField();
        grid.add(categoryLabel, 0, 1);
        grid.add(categoryField, 1, 1);

        // Event Description
        Label descriptionLabel = new Label("Description:");
        TextField descriptionField = new TextField();
        grid.add(descriptionLabel, 0, 2);
        grid.add(descriptionField, 1, 2);

        // Event Date Time
        Label dateTimeLabel = new Label("Date Time:");
        TextField dateTimeField = new TextField();
        grid.add(dateTimeLabel, 0, 3);
        grid.add(dateTimeField, 1, 3);

        // Event Location
        Label locationLabel = new Label("Location:");
        TextField locationField = new TextField();
        grid.add(locationLabel, 0, 4);
        grid.add(locationField, 1, 4);

        // Event Capacity
        Label capacityLabel = new Label("Capacity:");
        TextField capacityField = new TextField();
        grid.add(capacityLabel, 0, 5);
        grid.add(capacityField, 1, 5);

        Button createButton = new Button("Create Event");
        createButton.setOnAction(e -> {
            // Retrieve values from text fields
            String title = titleField.getText();
            String category = categoryField.getText();
            String description = descriptionField.getText();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDateTime dateTime = LocalDateTime.of(Integer.parseInt(dateTimeField.getText().split("/")[2]), Integer.parseInt(dateTimeField.getText().split("/")[1]), Integer.parseInt(dateTimeField.getText().split("/")[1]), 0, 0);
                        
            
            String location = locationField.getText();
            int capacity = Integer.parseInt(capacityField.getText());

            // Create the event with the retrieved values
            Event event = new Event(title, category, description, dateTime, location, capacity);
            data.addEvent(event);
            // Here you can do something with the created event, such as add it to a list or database
            // For now, let's just display a message
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Event Created");
            alert.setHeaderText(null);
            alert.setContentText("Event created successfully");
            alert.showAndWait();

            // Close the event creation window
            eventCreationStage.close();
        });

        grid.add(createButton, 0, 6, 2, 1);

        Scene scene = new Scene(grid, 400, 300);
        eventCreationStage.setScene(scene);
        eventCreationStage.show();
    }
    private void openEventDeleteWindow() {
        Stage eventCreationStage = new Stage();
        eventCreationStage.setTitle("Delete Event");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));
        
        // Event Title
        Label titleLabel = new Label("Title:");
        TextField titleField = new TextField();
        grid.add(titleLabel, 0, 0);
        grid.add(titleField, 1, 0);
        Button Discover = new Button("Check");
        grid.add(Discover, 2, 0);
        
        int[] EventIndex = {-1}; 
        Discover.setOnAction(e -> {
            
            for(int i=0;i<data.eventCount;i++){
               if(data.events[i].getTitle().equals(titleField.getText()))
               {
                   EventIndex[0] = i;
                   showMessage("Event", "Event Found!");
                   break;
               }
               if(i==data.eventCount-1){
                   showError("Event!","Event not found!");
               }
               
           }
            if(0==data.eventCount){
                   showError("Event!","Event not found!");
               }
        });
        Button createButton = new Button("Edit Event");
        createButton.setOnAction(e -> {
            // Retrieve values from text fields
            String title = titleField.getText();
           
            // Create the event with the retrieved values
            data.deleteEvent(EventIndex[0]);
            // Here you can do something with the created event, such as add it to a list or database
            // For now, let's just display a message
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Event Delete");
            alert.setHeaderText(null);
            alert.setContentText("Event Deleted successfully");
            alert.showAndWait();

            // Close the event creation window
            eventCreationStage.close();
        });

        grid.add(createButton, 0, 6, 2, 1);

        Scene scene = new Scene(grid, 400, 300);
        eventCreationStage.setScene(scene);
        eventCreationStage.show();
    }
    private void openEventListWindow() {
        if(data.eventCount==0){
            showError("Error", "No Events found");
            return;
        }
        int[] EventIndex ={0}; 
        Stage eventCreationStage = new Stage();
        eventCreationStage.setTitle("Show Events");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));
        
        // Event Title
        Label titleLabel = new Label("Title:");
        TextField titleField = new TextField();
        grid.add(titleLabel, 0, 0);
        grid.add(titleField, 1, 0);
        Label categoryLabel = new Label("Category:");
        TextField categoryField = new TextField();
        grid.add(categoryLabel, 0, 1);
        grid.add(categoryField, 1, 1);

        // Event Description
        Label descriptionLabel = new Label("Description:");
        TextField descriptionField = new TextField();
        grid.add(descriptionLabel, 0, 2);
        grid.add(descriptionField, 1, 2);

        // Event Date Time
        Label dateTimeLabel = new Label("Date Time:");
        TextField dateTimeField = new TextField();
        grid.add(dateTimeLabel, 0, 3);
        grid.add(dateTimeField, 1, 3);

        // Event Location
        Label locationLabel = new Label("Location:");
        TextField locationField = new TextField();
        grid.add(locationLabel, 0, 4);
        grid.add(locationField, 1, 4);

        // Event Capacity
        Label capacityLabel = new Label("Capacity:");
        TextField capacityField = new TextField();
        grid.add(capacityLabel, 0, 5);
        grid.add(capacityField, 1, 5);
        
        titleField.setText(data.events[EventIndex[0]].getTitle());
        categoryField.setText(data.events[EventIndex[0]].getCategory());

        descriptionField.setText(data.events[EventIndex[0]].getDescription());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        dateTimeField.setText(data.events[EventIndex[0]].getDateTime().format(formatter));
        locationField.setText(data.events[EventIndex[0]].getLocation());
        capacityField.setText(String.valueOf(data.events[EventIndex[0]].getCapacity()));
        Button nextbtn = new Button("Next");
        nextbtn.setOnAction(e -> {
            if(data.eventCount-1==EventIndex[0]){
                EventIndex[0] =0;
            }
            else{
                EventIndex[0]++;
            }
            titleField.setText(data.events[EventIndex[0]].getTitle());
            categoryField.setText(data.events[EventIndex[0]].getCategory());
            descriptionField.setText(data.events[EventIndex[0]].getDescription());
            dateTimeField.setText(data.events[EventIndex[0]].getDateTime().format(formatter));
            locationField.setText(data.events[EventIndex[0]].getLocation());
            capacityField.setText(String.valueOf(data.events[EventIndex[0]].getCapacity()));
        });
        
        Button prebtn = new Button("Previous");
        prebtn.setOnAction(e -> {
            if(0==EventIndex[0]){
                EventIndex[0] =data.eventCount-1;
            }
            else{
                EventIndex[0]--;
            }
            titleField.setText(data.events[EventIndex[0]].getTitle());
            categoryField.setText(data.events[EventIndex[0]].getCategory());
            descriptionField.setText(data.events[EventIndex[0]].getDescription());
            dateTimeField.setText(data.events[EventIndex[0]].getDateTime().format(formatter));
            locationField.setText(data.events[EventIndex[0]].getLocation());
            capacityField.setText(String.valueOf(data.events[EventIndex[0]].getCapacity()));
        });
        grid.add(nextbtn, 1, 6); 
        grid.add(prebtn, 0, 6);


        Scene scene = new Scene(grid, 400, 300);
        eventCreationStage.setScene(scene);
        eventCreationStage.show();
    }   
    private void openEventListForUserWindow() {
        if(data.eventCount==0){
            showError("Error", "No Events found");
            return;
        }
        int[] EventIndex ={0}; 
        Stage eventCreationStage = new Stage();
        eventCreationStage.setTitle("Show Events");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));
        
        // Event Title
        Label titleLabel = new Label("Title:");
        TextField titleField = new TextField();
        grid.add(titleLabel, 0, 0);
        grid.add(titleField, 1, 0);
        Label categoryLabel = new Label("Category:");
        TextField categoryField = new TextField();
        grid.add(categoryLabel, 0, 1);
        grid.add(categoryField, 1, 1);

        // Event Description
        Label descriptionLabel = new Label("Description:");
        TextField descriptionField = new TextField();
        grid.add(descriptionLabel, 0, 2);
        grid.add(descriptionField, 1, 2);

        // Event Date Time
        Label dateTimeLabel = new Label("Date Time:");
        TextField dateTimeField = new TextField();
        grid.add(dateTimeLabel, 0, 3);
        grid.add(dateTimeField, 1, 3);

        // Event Location
        Label locationLabel = new Label("Location:");
        TextField locationField = new TextField();
        grid.add(locationLabel, 0, 4);
        grid.add(locationField, 1, 4);

        // Event Capacity
        Label capacityLabel = new Label("Capacity:");
        TextField capacityField = new TextField();
        grid.add(capacityLabel, 0, 5);
        grid.add(capacityField, 1, 5);
        
        titleField.setText(data.events[EventIndex[0]].getTitle());
        categoryField.setText(data.events[EventIndex[0]].getCategory());

        descriptionField.setText(data.events[EventIndex[0]].getDescription());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        dateTimeField.setText(data.events[EventIndex[0]].getDateTime().format(formatter));
        locationField.setText(data.events[EventIndex[0]].getLocation());
        capacityField.setText(String.valueOf(data.events[EventIndex[0]].getCapacity()));
        Button nextbtn = new Button("Next");
        nextbtn.setOnAction(e -> {
            if(data.eventCount-1==EventIndex[0]){
                EventIndex[0] =0;
            }
            else{
                EventIndex[0]++;
            }
            titleField.setText(data.events[EventIndex[0]].getTitle());
            categoryField.setText(data.events[EventIndex[0]].getCategory());
            descriptionField.setText(data.events[EventIndex[0]].getDescription());
            dateTimeField.setText(data.events[EventIndex[0]].getDateTime().format(formatter));
            locationField.setText(data.events[EventIndex[0]].getLocation());
            capacityField.setText(String.valueOf(data.events[EventIndex[0]].getCapacity()));
        });
        
        Button prebtn = new Button("Previous");
        prebtn.setOnAction(e -> {
            if(0==EventIndex[0]){
                EventIndex[0] =data.eventCount-1;
            }
            else{
                EventIndex[0]--;
            }
            titleField.setText(data.events[EventIndex[0]].getTitle());
            categoryField.setText(data.events[EventIndex[0]].getCategory());
            descriptionField.setText(data.events[EventIndex[0]].getDescription());
            dateTimeField.setText(data.events[EventIndex[0]].getDateTime().format(formatter));
            locationField.setText(data.events[EventIndex[0]].getLocation());
            capacityField.setText(String.valueOf(data.events[EventIndex[0]].getCapacity()));
        });
        Button bookbtn = new Button("Book");
        grid.add(nextbtn, 1, 6); 
        grid.add(prebtn, 0, 6);
        grid.add(bookbtn, 4, 6);
        bookbtn.setOnAction(ej -> {
            BookEventWindow(EventIndex[0]);
        });


        Scene scene = new Scene(grid, 400, 300);
        eventCreationStage.setScene(scene);
        eventCreationStage.show();
    }
    private void BookEventWindow(int EventIndex){
        Stage sboo = new Stage();
        sboo.setTitle("Show Events");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));
        
        // Event Title
        Label userLabel = new Label("Username:");
        TextField userField = new TextField();
        grid.add(userLabel, 0, 0);
        grid.add(userField, 1, 0);
         Label emailLabel = new Label("Email:");
        TextField emailFeild = new TextField();
        grid.add(emailLabel, 0, 1);
        grid.add(emailFeild, 1, 1);
        Label nLabel = new Label("Number of Tickets:");
        TextField nFeild = new TextField();
        grid.add(nLabel, 0, 2);
        grid.add(nFeild, 1, 2);
        Button v = new Button("Book");
        grid.add(v, 1, 6); 
        v.setOnAction(e -> {
            Event ev =data.events[EventIndex];
            User u = new User(userField.getText(),emailFeild.getText());
            Ticket t = new Ticket(ev, u, Integer.parseInt(nFeild.getText()));
            BookEvent(t);
        });
        Scene scene = new Scene(grid, 400, 300);
        sboo.setScene(scene);
        sboo.show();
    }
    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    private void showMessage(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    private void BookEvent(Ticket ticket){
        for(int i=0;i<data.eventCount;i++){
            if(data.events[i].getTitle().equals(ticket.getEvent().getTitle()))
            {
                if(ticket.CountOfTickets>data.events[i].getCapacity()){
                    showError("Not enough tickets!", "Not enough tickets!");
                    return;
                }
                else if(LocalDateTime.now().compareTo(ticket.getEvent().getDateTime())==1)
                {
                    showError("You can not!", "This event finished!");
                    return;
                }
                data.addUser(ticket.getUser());
                data.addTicket(ticket);
                data.events[i].setCapacity(data.events[i].getCapacity()-ticket.CountOfTickets);
            }
        }
    }
    
    public static void main(String[] args) {
        try {
            // Specify the path to the text file
            String filePath = "./src/ems/events.txt";

            // Read all lines from the text file into a List of Strings
            List<String> lines = Files.readAllLines(Paths.get(filePath));

            // Print each line read from the file
            for (String line : lines) {
                String[] eventtxt = line.split(",");
                LocalDateTime fg= LocalDateTime.of(Integer.parseInt(eventtxt[3].split("/")[2]),
                         Integer.parseInt(eventtxt[3].split("/")[1]), Integer.parseInt(eventtxt[3].split("/")[1]), 0, 0);
                Event event=new Event(eventtxt[0],eventtxt[1],eventtxt[2],fg,eventtxt[4],Integer.parseInt(eventtxt[5]));
                data.addEvent(event);
            }
        } catch (Exception e) {
            // Handle any exceptions that may occur during file reading
            e.printStackTrace();
        }
        launch(args);
    }
    
}

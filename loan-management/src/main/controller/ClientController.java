package com.loanmanagement.controller;
import com.loanmanagement.model.Client; import com.loanmanagement.service.ClientService; import java.util.List; import java.util.function.Consumer; import java.util.logging.Level; import java.util.logging.Logger;
import javafx.beans.property.ReadOnlyObjectWrapper; import javafx.beans.property.ReadOnlyStringWrapper; import javafx.collections.FXCollections; import javafx.concurrent.Task; import javafx.fxml.FXML; import javafx.scene.control.*;
public class ClientController {
 private static final Logger LOG=Logger.getLogger(ClientController.class.getName()); private final ClientService clientService;
 @FXML private TextField firstNameField,lastNameField,emailField,phoneField; @FXML private Button saveButton; @FXML private ProgressIndicator progress; @FXML private Label messageLabel; @FXML private TableView<Client> clientTable;
 @FXML private TableColumn<Client,Long> idColumn; @FXML private TableColumn<Client,String> firstNameColumn,lastNameColumn,emailColumn,phoneColumn;
 public ClientController(ClientService service){clientService=service;}
 @FXML private void initialize(){idColumn.setCellValueFactory(c->new ReadOnlyObjectWrapper<>(c.getValue().getId()));firstNameColumn.setCellValueFactory(c->new ReadOnlyStringWrapper(c.getValue().getFirstName()));lastNameColumn.setCellValueFactory(c->new ReadOnlyStringWrapper(c.getValue().getLastName()));emailColumn.setCellValueFactory(c->new ReadOnlyStringWrapper(c.getValue().getEmail()));phoneColumn.setCellValueFactory(c->new ReadOnlyStringWrapper(c.getValue().getPhone()==null?"":c.getValue().getPhone()));refreshClients();}
 @FXML private void saveClient(){Client client=new Client(firstNameField.getText(),lastNameField.getText(),emailField.getText(),phoneField.getText());Task<Client> task=new Task<>(){@Override protected Client call(){return clientService.registerClient(client);}};runInBackground(task,"Saving...",saved->{clearForm();showMessage("Client saved.",false);refreshClients();});}
 private void refreshClients(){Task<List<Client>> task=new Task<>(){@Override protected List<Client> call(){return clientService.findAll();}};runInBackground(task,null,clients->clientTable.setItems(FXCollections.observableArrayList(clients)));}
 private <T>void runInBackground(Task<T> task,String busyText,Consumer<T> onSuccess){setBusy(true);if(busyText!=null)showMessage(busyText,false);task.setOnSucceeded(event->{setBusy(false);onSuccess.accept(task.getValue());});task.setOnFailed(event->{setBusy(false);showError(task.getException());});Thread worker=new Thread(task,"db-worker");worker.setDaemon(true);worker.start();}
 private void showError(Throwable ex){if(ex instanceof IllegalArgumentException)showMessage(ex.getMessage(),true);else{showMessage("Database operation failed.",true);LOG.log(Level.SEVERE,"Database operation failed",ex);}}
 private void showMessage(String text,boolean error){messageLabel.setStyle(error?"-fx-text-fill: #b00020;":"-fx-text-fill: #1b5e20;");messageLabel.setText(text);}
 private void setBusy(boolean busy){saveButton.setDisable(busy);progress.setVisible(busy);}
 private void clearForm(){firstNameField.clear();lastNameField.clear();emailField.clear();phoneField.clear();}
}

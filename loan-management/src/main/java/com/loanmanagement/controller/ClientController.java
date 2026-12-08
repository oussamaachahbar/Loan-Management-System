
package com.loanmanagement.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class ClientController {

    @FXML
    private TextField firstNameField;

    @FXML
    private TextField lastNameField;

    @FXML
    private TextField emailField;

    @FXML
    private TextField phoneField;

    @FXML
    private TableView<Client> clientTable;

    @FXML
    private TableColumn<Client, Integer> idColumn;

    @FXML
    private TableColumn<Client, String> firstNameColumn;

    @FXML
    private TableColumn<Client, String> lastNameColumn;

    @FXML
    private TableColumn<Client, String> emailColumn;

    @FXML
    private TableColumn<Client, String> phoneColumn;

    private final ObservableList<Client> clients =
            FXCollections.observableArrayList();

    private int nextId = 1;

    @FXML
    public void initialize() {

        idColumn.setCellValueFactory(
                new PropertyValueFactory<>("id"));

        firstNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("firstName"));

        lastNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("lastName"));

        emailColumn.setCellValueFactory(
                new PropertyValueFactory<>("email"));

        phoneColumn.setCellValueFactory(
                new PropertyValueFactory<>("phone"));

        clientTable.setItems(clients);

        clientTable.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldClient, selectedClient) -> {
                    if (selectedClient != null) {
                        firstNameField.setText(selectedClient.getFirstName());
                        lastNameField.setText(selectedClient.getLastName());
                        emailField.setText(selectedClient.getEmail());
                        phoneField.setText(selectedClient.getPhone());
                    }
                });
    }

    @FXML
    private void addClient() {

        if (!validateFields()) {
            return;
        }

        Client client = new Client(
                nextId++,
                firstNameField.getText().trim(),
                lastNameField.getText().trim(),
                emailField.getText().trim(),
                phoneField.getText().trim()
        );

        clients.add(client);
        clearFields();
    }

    @FXML
    private void updateClient() {

        Client selectedClient =
                clientTable.getSelectionModel().getSelectedItem();

        if (selectedClient == null) {
            showAlert("Please select a client to update.");
            return;
        }

        if (!validateFields()) {
            return;
        }

        selectedClient.setFirstName(firstNameField.getText().trim());
        selectedClient.setLastName(lastNameField.getText().trim());
        selectedClient.setEmail(emailField.getText().trim());
        selectedClient.setPhone(phoneField.getText().trim());

        clientTable.refresh();
        clearFields();
    }

    @FXML
    private void deleteClient() {

        Client selectedClient =
                clientTable.getSelectionModel().getSelectedItem();

        if (selectedClient == null) {
            showAlert("Please select a client to delete.");
            return;
        }

        clients.remove(selectedClient);
        clearFields();
    }

    @FXML
    private void clearFields() {
        firstNameField.clear();
        lastNameField.clear();
        emailField.clear();
        phoneField.clear();
        clientTable.getSelectionModel().clearSelection();
    }

    private boolean validateFields() {

        if (firstNameField.getText().isBlank()
                || lastNameField.getText().isBlank()
                || emailField.getText().isBlank()
                || phoneField.getText().isBlank()) {

            showAlert("Please fill in all fields.");
            return false;
        }

        return true;
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Client Management");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

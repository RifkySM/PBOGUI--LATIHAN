package com.example.pbogui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.util.Optional;

public class HelloController {
    @FXML
    private TextField nimField;
    @FXML
    private TextField namaField;
    @FXML
    private TextField angkatanField;
    @FXML
    private TextField ipkField;
    @FXML
    private Label statusLabel;

    @FXML
    private TableView<Student> studentTable;
    @FXML
    private TableColumn<Student, String> nimColumn;
    @FXML
    private TableColumn<Student, String> namaColumn;
    @FXML
    private TableColumn<Student, String> angkatanColumn;
    @FXML
    private TableColumn<Student, String> ipkColumn;

    private ObservableList<Student> studentList = FXCollections.observableArrayList();
    private static final String DATA_FILE = "mahasiswa_data.txt";

    @FXML
    public void initialize() {
        nimColumn.setCellValueFactory(new PropertyValueFactory<>("nim"));
        namaColumn.setCellValueFactory(new PropertyValueFactory<>("nama"));
        angkatanColumn.setCellValueFactory(new PropertyValueFactory<>("angkatan"));
        ipkColumn.setCellValueFactory(new PropertyValueFactory<>("ipk"));

        studentTable.setItems(studentList);
        loadDataFromFile();
    }

    @FXML
    protected void handleAdd() {
        String nim = nimField.getText().trim();
        String nama = namaField.getText().trim();
        String angkatan = angkatanField.getText().trim();
        String ipk = ipkField.getText().trim();

        if (nim.isEmpty() || nama.isEmpty() || angkatan.isEmpty() || ipk.isEmpty()) {
            statusLabel.setText("Error: Semua field harus diisi!");
            statusLabel.setStyle("-fx-text-fill: #ff4444;");
            return;
        }

        try {
            double ipkValue = Double.parseDouble(ipk);
            if (ipkValue < 0 || ipkValue > 4.0) {
                statusLabel.setText("Error: IPK harus antara 0.0 - 4.0");
                statusLabel.setStyle("-fx-text-fill: #ff4444;");
                return;
            }
        } catch (NumberFormatException e) {
            statusLabel.setText("Error: IPK harus berupa angka!");
            statusLabel.setStyle("-fx-text-fill: #ff4444;");
            return;
        }

        Student student = new Student(nim, nama, angkatan, ipk);
        studentList.add(student);
        saveDataToFile();

        statusLabel.setText("Data berhasil ditambahkan!");
        statusLabel.setStyle("-fx-text-fill: #00ff88;");
        clearFields();
    }

    @FXML
    protected void handleDelete() {
        Student selectedStudent = studentTable.getSelectionModel().getSelectedItem();

        if (selectedStudent == null) {
            statusLabel.setText("Error: Pilih data yang ingin dihapus!");
            statusLabel.setStyle("-fx-text-fill: #ff4444;");
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Konfirmasi Hapus");
        alert.setHeaderText("Hapus Data Mahasiswa");
        alert.setContentText("Yakin ingin menghapus data " + selectedStudent.getNama() + "?");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            studentList.remove(selectedStudent);
            saveDataToFile();
            statusLabel.setText("Data berhasil dihapus!");
            statusLabel.setStyle("-fx-text-fill: #00ff88;");
        }
    }

    @FXML
    protected void handleClear() {
        clearFields();
        statusLabel.setText("Form telah dibersihkan");
        statusLabel.setStyle("-fx-text-fill: #00d4ff;");
    }

    private void clearFields() {
        nimField.clear();
        namaField.clear();
        angkatanField.clear();
        ipkField.clear();
    }

    private void saveDataToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DATA_FILE))) {
            for (Student student : studentList) {
                writer.write(student.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            statusLabel.setText("Error: Gagal menyimpan data!");
            statusLabel.setStyle("-fx-text-fill: #ff4444;");
            e.printStackTrace();
        }
    }

    private void loadDataFromFile() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(DATA_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    Student student = new Student(parts[0], parts[1], parts[2], parts[3]);
                    studentList.add(student);
                }
            }
            statusLabel.setText("Data berhasil dimuat dari file");
            statusLabel.setStyle("-fx-text-fill: #00ff88;");
        } catch (IOException e) {
            statusLabel.setText("Error: Gagal memuat data!");
            statusLabel.setStyle("-fx-text-fill: #ff4444;");
            e.printStackTrace();
        }
    }
}
